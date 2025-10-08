package com.tencent.qqmusic.mediaplayer.upstream;

import android.net.Uri;
import android.os.Looper;
import com.tencent.qqmusic.mediaplayer.AudioFormat;
import com.tencent.qqmusic.mediaplayer.DataRangeTracker;
import com.tencent.qqmusic.mediaplayer.downstream.FileDataSink;
import com.tencent.qqmusic.mediaplayer.downstream.IDataSink;
import com.tencent.qqmusic.mediaplayer.formatdetector.FormatDetector;
import com.tencent.qqmusic.mediaplayer.network.DefaultMediaHTTPService;
import com.tencent.qqmusic.mediaplayer.perf.Collectable;
import com.tencent.qqmusic.mediaplayer.perf.ErrorUploadCollector;
import com.tencent.qqmusic.mediaplayer.perf.PlayerInfoCollector;
import com.tencent.qqmusic.mediaplayer.upstream.Loader;
import com.tencent.qqmusic.mediaplayer.util.Logger;
import java.io.File;
import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes14.dex */
public class CacheDataSource implements IDataSource, Collectable {
    private static final int CHUNK_LOAD_BUFFER_SIZE = 8192;
    private static final int DISCONTINUITY_THRESHOLD = 8192;
    static final long NO_RESET_PENDING = Long.MIN_VALUE;
    private static final int PROFILE_ending = 10;
    private static final int PROFILE_isCached = 8;
    private static final int PROFILE_lock = 5;
    private static final int PROFILE_onBufferEnd = 7;
    private static final int PROFILE_onBufferStarted = 4;
    private static final int PROFILE_onBytesTransferred = 9;
    private static final int PROFILE_onBytesTransferring = 3;
    private static final int PROFILE_onReadContinuity = 1;
    private static final int PROFILE_onReadDiscontinuity = 2;
    private static final int PROFILE_readAt = 6;
    private static final int PROFILE_total = 0;
    private static final int READ_WAIT_TIMEOUT = 30000;
    private static final String TAG = "CacheDataSource";
    private static final String[] profiles = {"total", "onReadContinuity", "onReadDiscontinuity", "onBytesTransferring", "onBufferStarted", "lock", "readAt", "onBufferEnd", "isCached", "onBytesTransferred", "ending"};
    protected final IDataSource cacheSource;
    private final DataRangeTracker cachedDataTracker;
    private long[] costs;
    private long currentLoadStartPosition;
    private Chunk currentLoadingChunk;
    private volatile boolean isToReleaseLock;
    private volatile boolean isWaitingForFirstPiece;
    private Listener listener;
    private boolean loadFinished;
    private final Loader loader;
    private LoaderListener loaderListener;
    private long nextContinuousPosition;
    private boolean opened;
    protected long pendingRestartPositionByte;
    protected long pendingStartPositionByte;
    private TimerTask pendingTask;
    private Timer restartHandler;

    public interface Listener extends TransferListener {
        void onBufferEnded();

        void onBufferStarted(long j16);

        long onStreamingError(IOException iOException);

        void onStreamingFinished();

        void onUpStreamTransfer(long j16, long j17);
    }

    public class LoaderListener implements Loader.Listener {
        private long loadedPosition;

        private LoaderListener() {
            this.loadedPosition = CacheDataSource.NO_RESET_PENDING;
        }

        @Override // com.tencent.qqmusic.mediaplayer.upstream.Loader.Listener
        public synchronized void onLoadCancelled(boolean z16) {
            Logger.i(CacheDataSource.TAG, "[onLoadCancelled] enter. terminated: " + z16);
            if (z16) {
                CacheDataSource.this.cachedDataTracker.abandonLock();
            } else {
                try {
                    if (!CacheDataSource.this.startLoadingIfNeeded()) {
                        CacheDataSource.this.cachedDataTracker.abandonLock();
                    }
                } catch (IllegalStateException e16) {
                    onLoadError(new IOException("failed to start load after cancelling", e16));
                    CacheDataSource.this.cachedDataTracker.abandonLock();
                }
            }
        }

        @Override // com.tencent.qqmusic.mediaplayer.upstream.Loader.Listener
        public void onLoadCompleted() {
            CacheDataSource.this.currentLoadStartPosition = CacheDataSource.NO_RESET_PENDING;
            CacheDataSource.this.currentLoadingChunk = null;
            CacheDataSource.this.loadFinished = true;
            CacheDataSource.this.cachedDataTracker.abandonLock();
            if (CacheDataSource.this.listener != null) {
                CacheDataSource.this.listener.onStreamingFinished();
            }
        }

        @Override // com.tencent.qqmusic.mediaplayer.upstream.Loader.Listener
        public void onLoadError(IOException iOException) {
            Logger.e(CacheDataSource.TAG, "[onLoadError] enter.", iOException);
            long j16 = this.loadedPosition;
            long j17 = j16 == CacheDataSource.NO_RESET_PENDING ? 0L : j16;
            CacheDataSource cacheDataSource = CacheDataSource.this;
            cacheDataSource.pendingRestartPositionByte = j16;
            if (cacheDataSource.listener == null) {
                CacheDataSource.this.currentLoadStartPosition = CacheDataSource.NO_RESET_PENDING;
                CacheDataSource.this.currentLoadingChunk = null;
                CacheDataSource.this.cachedDataTracker.abandonLock();
                return;
            }
            long jOnStreamingError = CacheDataSource.this.listener.onStreamingError(iOException);
            if (jOnStreamingError >= 0) {
                CacheDataSource.this.scheduleRestart(j17, jOnStreamingError);
                CacheDataSource.this.pendingRestartPositionByte = CacheDataSource.NO_RESET_PENDING;
            } else {
                CacheDataSource.this.currentLoadStartPosition = CacheDataSource.NO_RESET_PENDING;
                CacheDataSource.this.currentLoadingChunk = null;
                CacheDataSource.this.cachedDataTracker.abandonLock();
            }
        }

        @Override // com.tencent.qqmusic.mediaplayer.upstream.Loader.Listener
        public void onLoadProgress(long j16, long j17) {
            this.loadedPosition = j17;
            CacheDataSource.this.cachedDataTracker.addRange(j16, j17, CacheDataSource.this.isWaitingForFirstPiece);
            Loader loader = CacheDataSource.this.loader;
            Listener listener = CacheDataSource.this.listener;
            if (listener == null || loader == null) {
                return;
            }
            CacheDataSource.this.cachedDataTracker.setFileTotalSize(loader.getUpstreamSize(), true);
            listener.onUpStreamTransfer(j17, loader.getUpstreamSize());
        }
    }

    public CacheDataSource(final IDataSource iDataSource, IDataSource iDataSource2, final IDataSink iDataSink, final Looper looper) {
        this(iDataSource2, new Loader.Factory() { // from class: com.tencent.qqmusic.mediaplayer.upstream.CacheDataSource.1
            @Override // com.tencent.qqmusic.mediaplayer.upstream.Loader.Factory
            public Loader createLoader(Loader.Listener listener) {
                return new DefaultLoader(looper, new DummyUriLoader(null), listener) { // from class: com.tencent.qqmusic.mediaplayer.upstream.CacheDataSource.1.1
                    @Override // com.tencent.qqmusic.mediaplayer.upstream.DefaultLoader
                    public IDataSink createCacheSink(StreamingRequest streamingRequest) {
                        return iDataSink;
                    }

                    @Override // com.tencent.qqmusic.mediaplayer.upstream.DefaultLoader
                    public IDataSource createUpStream(StreamingRequest streamingRequest) {
                        return iDataSource;
                    }
                };
            }
        });
    }

    private void clearState() {
        this.loadFinished = false;
    }

    private boolean isCached(long j16, int i16) {
        long upstreamSize = this.loader.getUpstreamSize();
        if (upstreamSize > 0 && i16 + j16 > upstreamSize - 1 && (i16 = (int) ((upstreamSize - j16) - 1)) < 0) {
            j16 += i16;
            i16 = 0;
        }
        return this.cachedDataTracker.isCached(j16, i16);
    }

    private void onReadContinuity(long j16) {
    }

    private void onReadDiscontinuity(long j16, boolean z16) {
        long jMax;
        long j17 = this.currentLoadStartPosition;
        if (j16 == j17) {
            return;
        }
        long j18 = j16 - j17;
        if (j18 < 0 || j18 >= 8192) {
            synchronized (this.cachedDataTracker) {
                jMax = Math.max(j16, this.cachedDataTracker.findStart(j16));
            }
            long j19 = this.currentLoadStartPosition;
            if (j19 == jMax) {
                return;
            }
            long j26 = jMax - j19;
            if ((j26 < 0 || j26 >= 8192) && jMax != getSize()) {
                Chunk chunk = this.currentLoadingChunk;
                if (z16 && chunk != null && chunk.contains(jMax)) {
                    return;
                }
                restartLoading(jMax);
            }
        }
    }

    private void reportProfiling() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void restartLoading(long j16) {
        Logger.i(TAG, "[restartLoading] from: " + j16);
        this.pendingStartPositionByte = j16;
        this.loadFinished = false;
        if (this.loader.isLoading()) {
            this.cachedDataTracker.block();
            this.loader.cancelLoading();
        } else {
            clearState();
            startLoadingIfNeeded();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void scheduleRestart(final long j16, long j17) {
        Logger.i(TAG, String.format("[scheduleRestart] position: %d, delay: %d", Long.valueOf(j16), Long.valueOf(j17)));
        if (this.restartHandler == null) {
            this.restartHandler = new Timer("CacheDataSource.Restart");
        }
        TimerTask timerTask = this.pendingTask;
        if (timerTask != null) {
            timerTask.cancel();
            this.restartHandler.purge();
        }
        TimerTask timerTask2 = new TimerTask() { // from class: com.tencent.qqmusic.mediaplayer.upstream.CacheDataSource.3
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                Logger.i(CacheDataSource.TAG, "[scheduleRestart] restart loading from position: " + j16);
                CacheDataSource.this.restartLoading(j16);
            }
        };
        this.pendingTask = timerTask2;
        this.restartHandler.schedule(timerTask2, j17);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean startLoadingIfNeeded() {
        Chunk chunk;
        if (this.loadFinished) {
            return false;
        }
        long j16 = this.pendingStartPositionByte;
        this.pendingStartPositionByte = NO_RESET_PENDING;
        if (this.opened) {
            if (j16 == NO_RESET_PENDING) {
                throw new IllegalStateException("pendingStartPositionByte must be set!");
            }
            Logger.i(TAG, "[startLoadingIfNeeded] restart a pending load: " + j16);
            chunk = new Chunk(8192, j16, -1L);
        } else if (j16 == NO_RESET_PENDING) {
            Logger.i(TAG, "[startLoadingIfNeeded] start a fresh load");
            chunk = new Chunk(8192, 0L, -1L);
        } else {
            Logger.i(TAG, "[startLoadingIfNeeded] start a pending load: " + j16);
            chunk = new Chunk(8192, j16, -1L);
        }
        this.currentLoadingChunk = chunk;
        this.currentLoadStartPosition = chunk.start;
        this.cachedDataTracker.unblock();
        this.loader.startLoading(chunk);
        return true;
    }

    @Override // com.tencent.qqmusic.mediaplayer.perf.Collectable
    public void accept(ErrorUploadCollector errorUploadCollector) {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Logger.i(TAG, "[close] enter.");
        if (!this.opened) {
            Logger.i(TAG, "[close] not opened. return");
            return;
        }
        this.cachedDataTracker.abandonLock();
        try {
            this.loader.shutdown();
        } catch (InterruptedException unused) {
        }
        this.cacheSource.close();
        Listener listener = this.listener;
        if (listener != null) {
            listener.onTransferEnd();
        }
        reportProfiling();
        this.opened = false;
        Logger.i(TAG, "[close] exit");
    }

    public synchronized boolean continueLoadIfNeeded() {
        if (!this.opened) {
            Logger.w(TAG, "[continueLoadIfNeeded] not opened!");
            return false;
        }
        long j16 = this.pendingRestartPositionByte;
        if (j16 == NO_RESET_PENDING) {
            return false;
        }
        if (this.loadFinished) {
            return false;
        }
        this.pendingRestartPositionByte = NO_RESET_PENDING;
        scheduleRestart(j16, 0L);
        Logger.i(TAG, "[continueLoadIfNeeded] schedule restart from: " + j16);
        return true;
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public AudioFormat.AudioType getAudioType() {
        return FormatDetector.getAudioFormat((IDataSource) this, false);
    }

    public long getBufferTimeout(long j16, int i16) {
        return 30000L;
    }

    public Loader getLoader() {
        return this.loader;
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public long getSize() {
        Loader loader = this.loader;
        if (loader != null) {
            return loader.getUpstreamSize();
        }
        return 0L;
    }

    public void initDataSourceSize(long j16, long j17) {
        LoaderListener loaderListener = this.loaderListener;
        if (loaderListener != null) {
            loaderListener.onLoadProgress(j16, j17);
        }
    }

    public boolean isCacheFileComplete() {
        long continuousStart = this.cachedDataTracker.getContinuousStart();
        long continuousEnd = this.cachedDataTracker.getContinuousEnd();
        return continuousEnd != -1 && continuousEnd == this.loader.getUpstreamSize() - 1 && continuousStart == 0;
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public void open() {
        Logger.i(TAG, "[open] enter.");
        if (this.opened) {
            return;
        }
        this.nextContinuousPosition = 0L;
        this.pendingRestartPositionByte = NO_RESET_PENDING;
        this.cacheSource.open();
        this.loader.prepare();
        startLoadingIfNeeded();
        Listener listener = this.listener;
        if (listener != null) {
            listener.onTransferStart();
        }
        this.opened = true;
        Logger.i(TAG, "[open] opened = true;");
        Logger.i(TAG, "[open] exit");
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public int readAt(long j16, byte[] bArr, int i16, int i17) throws Throwable {
        String str;
        try {
        } catch (Throwable th6) {
            th = th6;
            str = "[readAt] error occurred: ";
        }
        try {
            if (!this.opened) {
                Logger.e(TAG, "[readAt] not opened!");
                this.cachedDataTracker.abandonLock();
                throw new IOException("[readAt] not opened!");
            }
            if (j16 < 0) {
                Logger.e(TAG, "[readAt] invalid position: " + j16);
                throw new IOException("invalid position: " + j16);
            }
            boolean zIsCached = isCached(j16, i17);
            if (j16 == this.nextContinuousPosition) {
                onReadContinuity(j16);
            } else {
                onReadDiscontinuity(j16, zIsCached);
            }
            Listener listener = this.listener;
            if (listener != null) {
                listener.onBytesTransferring(j16, i17);
            }
            int at5 = zIsCached ? this.cacheSource.readAt(j16, bArr, i16, i17) : -1;
            if (at5 < 0) {
                if (this.loader.isLoading()) {
                    str = "[readAt] error occurred: ";
                    Logger.w(TAG, "[readAt] load has started, lock util data has been downloaded : " + j16 + ", size: " + i17 + ", read: " + at5);
                    Listener listener2 = this.listener;
                    if (listener2 != null) {
                        listener2.onBufferStarted(j16);
                    }
                    try {
                        this.cachedDataTracker.lock(j16, i17, getBufferTimeout(j16, i17), new DataRangeTracker.LockJudgerCallback() { // from class: com.tencent.qqmusic.mediaplayer.upstream.CacheDataSource.2
                            @Override // com.tencent.qqmusic.mediaplayer.DataRangeTracker.LockJudgerCallback
                            public boolean isToAbandonLock() {
                                return CacheDataSource.this.isToReleaseLock;
                            }
                        });
                        Listener listener3 = this.listener;
                        if (listener3 != null) {
                            listener3.onBufferEnded();
                        }
                        at5 = this.cacheSource.readAt(j16, bArr, i16, i17);
                    } catch (InterruptedException e16) {
                        throw new IOException("interrupted!", e16);
                    }
                } else {
                    at5 = this.cacheSource.readAt(j16, bArr, i16, i17);
                    Logger.e(TAG, "[readAt] load not started: " + j16 + ", size: " + i17 + ", read: " + at5);
                }
            }
            int i18 = at5;
            if (i18 > 0) {
                this.nextContinuousPosition = i18 + j16;
            } else if (i18 < 0) {
                Logger.e(TAG, "[readAt]: read error! read < 0\uff0c read = " + i18);
                z = true;
            } else {
                z = i17 != 0;
                Logger.e(TAG, "[readAt]: read error! read = 0, hasError = " + z);
            }
            Listener listener4 = this.listener;
            if (listener4 != null) {
                if (z) {
                    listener4.onBytesTransferError(j16, i17, i18);
                } else {
                    listener4.onBytesTransferred(j16, i18);
                }
            }
            return i18;
        } catch (Throwable th7) {
            th = th7;
            Logger.e(TAG, str + j16, th);
            throw th;
        }
    }

    public void releaseLock() {
        Logger.i(TAG, "[releaseLock]");
        this.isToReleaseLock = true;
    }

    public void setFileTotalSize(long j16) {
        this.cachedDataTracker.setFileTotalSize(j16, false);
    }

    public void setListener(Listener listener) {
        this.listener = listener;
    }

    public boolean waitForFirstPiece(int i16, long j16) {
        this.isWaitingForFirstPiece = true;
        boolean zLock = this.cachedDataTracker.lock(0L, i16, j16, null);
        this.isWaitingForFirstPiece = false;
        return zLock;
    }

    public CacheDataSource(IDataSource iDataSource, Loader.Factory factory) {
        this.currentLoadStartPosition = NO_RESET_PENDING;
        this.loaderListener = null;
        this.isWaitingForFirstPiece = false;
        this.costs = new long[profiles.length];
        this.isToReleaseLock = false;
        this.cacheSource = iDataSource;
        this.cachedDataTracker = new DataRangeTracker();
        this.opened = false;
        this.loadFinished = false;
        LoaderListener loaderListener = new LoaderListener();
        this.loaderListener = loaderListener;
        this.loader = factory.createLoader(loaderListener);
    }

    @Override // com.tencent.qqmusic.mediaplayer.perf.Collectable
    public void accept(PlayerInfoCollector playerInfoCollector) {
        int i16 = 1;
        long j16 = 0;
        for (int i17 = 1; i17 < profiles.length; i17++) {
            j16 += this.costs[i17];
        }
        long[] jArr = this.costs;
        double length = (jArr[0] - j16) / jArr.length;
        int length2 = jArr.length;
        long[] jArr2 = new long[length2];
        System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
        for (int i18 = 1; i18 < length2; i18++) {
            jArr2[i18] = Math.max(jArr2[i18] - ((long) length), 0L);
        }
        while (true) {
            String[] strArr = profiles;
            if (i16 >= strArr.length) {
                return;
            }
            playerInfoCollector.putLong("CacheDataSource." + strArr[i16], jArr2[i16] / 1000000);
            i16++;
        }
    }

    /* loaded from: classes13.dex */
    public static class Factory {
        private static Loader.Factory createDefaultLoaderFactory(final File file, final UriLoader uriLoader) {
            return new Loader.Factory() { // from class: com.tencent.qqmusic.mediaplayer.upstream.CacheDataSource.Factory.2
                @Override // com.tencent.qqmusic.mediaplayer.upstream.Loader.Factory
                public Loader createLoader(Loader.Listener listener) {
                    return new DefaultLoader(Looper.getMainLooper(), uriLoader, listener) { // from class: com.tencent.qqmusic.mediaplayer.upstream.CacheDataSource.Factory.2.1
                        @Override // com.tencent.qqmusic.mediaplayer.upstream.DefaultLoader
                        public IDataSink createCacheSink(StreamingRequest streamingRequest) {
                            return new FileDataSink(file.getAbsolutePath());
                        }

                        @Override // com.tencent.qqmusic.mediaplayer.upstream.DefaultLoader
                        public IDataSource createUpStream(StreamingRequest streamingRequest) {
                            return new HttpDataSource(streamingRequest.uri, streamingRequest.headers, new DefaultMediaHTTPService());
                        }
                    };
                }
            };
        }

        public static CacheDataSource createFromLoader(File file, Loader.Factory factory) {
            return new CacheDataSource(new FileDataSource(file.getAbsolutePath()), factory);
        }

        public static CacheDataSource createFromUri(File file, Uri uri) {
            return createFromUriLoader(file, new DummyUriLoader(uri));
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0019 A[Catch: IOException -> 0x0017, TryCatch #0 {IOException -> 0x0017, blocks: (B:4:0x0007, B:6:0x000d, B:10:0x001d, B:9:0x0019), top: B:15:0x0007 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static com.tencent.qqmusic.mediaplayer.upstream.CacheDataSource createFromUriLoader(com.tencent.qqmusic.mediaplayer.upstream.UriLoader r3, java.lang.String r4) throws com.tencent.qqmusic.mediaplayer.upstream.DataSourceException {
            /*
                java.lang.String r0 = "tmp"
                java.lang.String r1 = "mediaHttpCommonPlayer"
                if (r4 == 0) goto L19
                boolean r2 = r4.isEmpty()     // Catch: java.io.IOException -> L17
                if (r2 != 0) goto L19
                java.io.File r2 = new java.io.File     // Catch: java.io.IOException -> L17
                r2.<init>(r4)     // Catch: java.io.IOException -> L17
                java.io.File r4 = java.io.File.createTempFile(r1, r0, r2)     // Catch: java.io.IOException -> L17
                goto L1d
            L17:
                r3 = move-exception
                goto L33
            L19:
                java.io.File r4 = java.io.File.createTempFile(r1, r0)     // Catch: java.io.IOException -> L17
            L1d:
                ensureFile(r4)     // Catch: java.io.IOException -> L17
                com.tencent.qqmusic.mediaplayer.upstream.Loader$Factory r3 = createDefaultLoaderFactory(r4, r3)
                com.tencent.qqmusic.mediaplayer.upstream.CacheDataSource r0 = new com.tencent.qqmusic.mediaplayer.upstream.CacheDataSource
                com.tencent.qqmusic.mediaplayer.upstream.CacheDataSource$Factory$1 r1 = new com.tencent.qqmusic.mediaplayer.upstream.CacheDataSource$Factory$1
                java.lang.String r2 = r4.getAbsolutePath()
                r1.<init>(r2)
                r0.<init>(r1, r3)
                return r0
            L33:
                com.tencent.qqmusic.mediaplayer.upstream.DataSourceException r4 = new com.tencent.qqmusic.mediaplayer.upstream.DataSourceException
                r0 = -8
                java.lang.String r1 = "failed to ensure buffer file!"
                r4.<init>(r0, r1, r3)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.qqmusic.mediaplayer.upstream.CacheDataSource.Factory.createFromUriLoader(com.tencent.qqmusic.mediaplayer.upstream.UriLoader, java.lang.String):com.tencent.qqmusic.mediaplayer.upstream.CacheDataSource");
        }

        private static void ensureFile(File file) throws IOException {
            file.delete();
            if (!file.createNewFile()) {
                throw new IOException("failed to create file!");
            }
        }

        public static CacheDataSource createFromUriLoader(File file, UriLoader uriLoader) {
            return new CacheDataSource(new FileDataSource(file.getAbsolutePath()), createDefaultLoaderFactory(file, uriLoader));
        }
    }
}
