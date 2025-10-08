package com.tencent.qqmusic.mediaplayer.upstream;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.qqmusic.mediaplayer.downstream.IDataSink;
import com.tencent.qqmusic.mediaplayer.upstream.Loader;
import com.tencent.qqmusic.mediaplayer.upstream.UriLoader;
import com.tencent.qqmusic.mediaplayer.util.Logger;
import java.io.IOException;
import java.lang.Thread;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public abstract class DefaultLoader extends Thread implements Loader {
    private static final int MSG_LOAD_CANCELLED = 5;
    private static final int MSG_LOAD_COMPLETED = 3;
    private static final int MSG_LOAD_ERROR = 4;
    private static final int MSG_LOAD_PROGRESS = 2;
    private static final int MSG_LOAD_STARTED = 1;
    private static final int SIZE_UNSET = -1;
    private static final String TAG = "DefaultLoader";
    private IDataSink cacheSink;
    private final Handler eventHandler;
    private volatile boolean shutdown;
    private IDataSource upstream;
    private final UriLoader uriLoader;
    private final Chunk END_OF_QUEUE = new Chunk(0, 0, 0);
    private volatile boolean isLoading = false;
    private volatile boolean cancelled = false;
    private long upstreamSize = -1;
    private final BlockingQueue<Chunk> chunks = new LinkedBlockingQueue(1);

    public DefaultLoader(Looper looper, UriLoader uriLoader, final Loader.Listener listener) {
        this.uriLoader = uriLoader;
        this.eventHandler = new Handler(looper, new Handler.Callback() { // from class: com.tencent.qqmusic.mediaplayer.upstream.DefaultLoader.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                Loader.Listener listener2 = listener;
                if (listener2 == null) {
                    return false;
                }
                if (message.what == 2) {
                    listener2.onLoadProgress(message.arg1, message.arg2);
                    return true;
                }
                DefaultLoader.this.isLoading = false;
                Logger.i(DefaultLoader.TAG, "[handleMessage] loading = false");
                int i16 = message.what;
                if (i16 == 3) {
                    listener.onLoadCompleted();
                    return true;
                }
                if (i16 == 4) {
                    listener.onLoadError((IOException) message.obj);
                    return true;
                }
                if (i16 != 5) {
                    return false;
                }
                listener.onLoadCancelled(DefaultLoader.this.shutdown);
                return true;
            }
        });
    }

    private boolean loadChunk(Chunk chunk) throws IOException {
        if (this.upstream == null || this.cacheSink == null) {
            throw new IllegalStateException("loader must be prepared first!");
        }
        long j16 = chunk.start;
        long j17 = chunk.size;
        Logger.d(TAG, "[loadChunk] enter. startPosition: " + j16 + ", chunkSize: " + j17);
        int iMin = chunk.bufferSize;
        byte[] bArr = new byte[iMin];
        boolean z16 = j17 == -1;
        if (!z16) {
            iMin = (int) Math.min(iMin, j17);
        }
        long j18 = 0;
        boolean z17 = false;
        while (true) {
            long j19 = j16 + j18;
            try {
                int at5 = this.upstream.readAt(j19, bArr, 0, iMin);
                if (at5 == -1) {
                    Logger.i(TAG, "[loadChunk] read EOF.");
                    break;
                }
                if (at5 == 0) {
                    Logger.d(TAG, "[loadChunk] read none.");
                    break;
                }
                if (at5 < 0) {
                    throw new IOException(new SourceReadException("read error: " + at5, ""));
                }
                try {
                    j18 += at5;
                    this.eventHandler.removeMessages(2);
                    this.eventHandler.obtainMessage(2, (int) j16, (int) ((j19 + this.cacheSink.write(j19, bArr, 0, at5)) - 1)).sendToTarget();
                    z17 = this.cancelled || this.shutdown;
                    if (z17 || (!z16 && j18 >= j17)) {
                        break;
                    }
                } catch (IOException e16) {
                    throw new IOException(new SinkWriteException(e16));
                }
            } catch (IOException e17) {
                throw new IOException(new SourceReadException(e17, ""));
            }
        }
        Logger.d(TAG, "[loadChunk] exit. startPosition: " + j16 + ", loadedBytes: " + j18 + ", this.cancelled: " + this.cancelled + ", shutdown: " + this.shutdown);
        return !z17;
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.Loader
    public void cancelLoading() {
        Logger.i(TAG, "[cancelLoading] cancel");
        this.uriLoader.cancelLoading();
        this.cancelled = true;
    }

    public abstract IDataSink createCacheSink(StreamingRequest streamingRequest);

    public abstract IDataSource createUpStream(StreamingRequest streamingRequest);

    @Override // com.tencent.qqmusic.mediaplayer.upstream.Loader
    public long getUpstreamSize() {
        return this.upstreamSize;
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.Loader
    public boolean isLoading() {
        if (this.uriLoader.isLoading()) {
            return true;
        }
        return this.isLoading && !this.shutdown;
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.Loader
    public void prepare() throws IOException {
        IDataSource iDataSource = this.upstream;
        if (iDataSource != null) {
            iDataSource.close();
        }
        IDataSink iDataSink = this.cacheSink;
        if (iDataSink != null) {
            iDataSink.close();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws InterruptedException, IOException {
        while (true) {
            if (this.shutdown) {
                break;
            }
            try {
                Chunk chunkTake = this.chunks.take();
                if (this.END_OF_QUEUE == chunkTake) {
                    Logger.i(TAG, "[run] end of queue!");
                    break;
                }
                try {
                    if (loadChunk(chunkTake)) {
                        this.eventHandler.obtainMessage(3).sendToTarget();
                    } else {
                        this.eventHandler.obtainMessage(5).sendToTarget();
                    }
                } catch (IOException e16) {
                    Logger.e(TAG, "[run] got error!", e16);
                    this.eventHandler.obtainMessage(4, e16).sendToTarget();
                }
            } catch (InterruptedException unused) {
                Logger.w(TAG, "[run] interrupted when taking chunk");
            }
        }
        Logger.i(TAG, "[run] exit. this.cancelled: " + this.cancelled + ", shutdown: " + this.shutdown);
        try {
            IDataSource iDataSource = this.upstream;
            if (iDataSource != null) {
                iDataSource.close();
            }
        } catch (IOException unused2) {
            Logger.w(TAG, "[shutdown] failed to close upstream");
        }
        try {
            IDataSink iDataSink = this.cacheSink;
            if (iDataSink != null) {
                iDataSink.close();
            }
        } catch (IOException unused3) {
            Logger.w(TAG, "[shutdown] failed to close cacheSink");
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.Loader
    public void shutdown() {
        Logger.i(TAG, "[shutdown] enter");
        this.shutdown = true;
        this.chunks.offer(this.END_OF_QUEUE);
        cancelLoading();
        Logger.i(TAG, "[shutdown] exit");
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.Loader
    public void startLoading(Chunk chunk) {
        Logger.i(TAG, "[startLoading] chunk: " + chunk);
        this.chunks.clear();
        if (!this.chunks.offer(chunk)) {
            throw new IllegalStateException("exceeds maximum of queue!");
        }
        this.isLoading = true;
        Logger.i(TAG, "[handleMessage] loading = true");
        this.cancelled = false;
        if (getState() == Thread.State.NEW) {
            this.uriLoader.startLoading(0, TimeUnit.MILLISECONDS, new UriLoader.Callback() { // from class: com.tencent.qqmusic.mediaplayer.upstream.DefaultLoader.2
                @Override // com.tencent.qqmusic.mediaplayer.upstream.UriLoader.Callback
                public void onCancelled() {
                    DefaultLoader.this.eventHandler.obtainMessage(5).sendToTarget();
                }

                @Override // com.tencent.qqmusic.mediaplayer.upstream.UriLoader.Callback
                public void onFailed(Throwable th6) {
                    DefaultLoader.this.eventHandler.obtainMessage(4, new IOException("failed to load uri", th6)).sendToTarget();
                }

                @Override // com.tencent.qqmusic.mediaplayer.upstream.UriLoader.Callback
                public void onSucceed(StreamingRequest streamingRequest) {
                    Logger.i(DefaultLoader.TAG, "[startLoading] uriLoader.startLoading onSucceed");
                    IDataSource iDataSourceCreateUpStream = DefaultLoader.this.createUpStream(streamingRequest);
                    try {
                        iDataSourceCreateUpStream.open();
                        DefaultLoader.this.upstreamSize = iDataSourceCreateUpStream.getSize();
                    } catch (IOException e16) {
                        DefaultLoader.this.eventHandler.obtainMessage(4, e16).sendToTarget();
                    }
                    IDataSink iDataSinkCreateCacheSink = DefaultLoader.this.createCacheSink(streamingRequest);
                    try {
                        iDataSinkCreateCacheSink.open();
                    } catch (IOException e17) {
                        DefaultLoader.this.eventHandler.obtainMessage(4, e17).sendToTarget();
                    }
                    DefaultLoader.this.cacheSink = iDataSinkCreateCacheSink;
                    DefaultLoader.this.upstream = iDataSourceCreateUpStream;
                    DefaultLoader.this.start();
                }
            });
        }
    }
}
