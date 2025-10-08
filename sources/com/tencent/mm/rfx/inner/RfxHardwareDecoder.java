package com.tencent.mm.rfx.inner;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes13.dex */
public class RfxHardwareDecoder {
    private static final int DECODER_THREAD_MAX_COUNT = 10;
    private static final int END_OF_STREAM = -3;
    private static final int ERROR = -2;
    private static final int INIT_DECODER_TIMEOUT_MS = 2000;
    private static final int SUCCESS = 0;
    private static final int TIMEOUT_US = 1000;
    private static final int TRY_AGAIN_LATER = -1;
    private static final AtomicInteger decoderThreadCount = new AtomicInteger();
    private MediaCodec decoder;
    private RfxVideoSurface videoSurface = null;
    private boolean disableFlush = true;
    private MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
    private int lastOutputBufferIndex = -1;
    private boolean released = false;

    private static RfxHardwareDecoder Create(RfxVideoSurface rfxVideoSurface, MediaFormat mediaFormat) {
        if (rfxVideoSurface != null) {
            AtomicInteger atomicInteger = decoderThreadCount;
            if (atomicInteger.get() < 10) {
                rfxVideoSurface.retain();
                atomicInteger.getAndIncrement();
                HandlerThread handlerThread = new HandlerThread("rfxpag_RfxHardwareDecoder_init_decoder");
                handlerThread.start();
                j jVar = new j(handlerThread.getLooper());
                boolean z16 = true;
                MediaCodec[] mediaCodecArr = {null};
                c cVar = new c(mediaFormat, rfxVideoSurface, mediaCodecArr);
                if (Looper.myLooper() == jVar.getLooper()) {
                    cVar.run();
                } else {
                    h hVar = new h(cVar);
                    if (!jVar.post(hVar)) {
                        z16 = false;
                        break;
                    }
                    synchronized (hVar) {
                        long jUptimeMillis = SystemClock.uptimeMillis() + 2000;
                        while (!hVar.f181765e) {
                            long jUptimeMillis2 = jUptimeMillis - SystemClock.uptimeMillis();
                            if (jUptimeMillis2 <= 0) {
                                hVar.f181766f = true;
                                z16 = false;
                                break;
                            }
                            try {
                                hVar.wait(jUptimeMillis2);
                            } catch (InterruptedException unused) {
                            }
                        }
                    }
                }
                handlerThread.quitSafely();
                if (!z16) {
                    return null;
                }
                RfxHardwareDecoder rfxHardwareDecoder = new RfxHardwareDecoder();
                rfxHardwareDecoder.videoSurface = rfxVideoSurface;
                rfxHardwareDecoder.decoder = mediaCodecArr[0];
                return rfxHardwareDecoder;
            }
        }
        return null;
    }

    private static boolean ForceSoftwareDecoder() {
        return false;
    }

    private int dequeueInputBuffer() {
        try {
            return this.decoder.dequeueInputBuffer(1000L);
        } catch (Error | Exception unused) {
            return -1;
        }
    }

    private int dequeueOutputBuffer() {
        try {
            return this.decoder.dequeueOutputBuffer(this.bufferInfo, 1000L);
        } catch (Exception unused) {
            return -1;
        }
    }

    private ByteBuffer getInputBuffer(int i16) {
        try {
            return this.decoder.getInputBuffer(i16);
        } catch (Error | Exception unused) {
            return null;
        }
    }

    private int onDecodeFrame() {
        releaseOutputBuffer();
        try {
            int iDequeueOutputBuffer = dequeueOutputBuffer();
            if ((this.bufferInfo.flags & 4) == 0) {
                if (iDequeueOutputBuffer >= 0) {
                    this.lastOutputBufferIndex = iDequeueOutputBuffer;
                }
                return this.lastOutputBufferIndex != -1 ? 0 : -1;
            }
            if (iDequeueOutputBuffer < 0) {
                return -3;
            }
            this.lastOutputBufferIndex = iDequeueOutputBuffer;
            return -3;
        } catch (Exception unused) {
            return -2;
        }
    }

    private int onEndOfStream() {
        int iDequeueInputBuffer = dequeueInputBuffer();
        if (iDequeueInputBuffer >= 0) {
            return queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
        }
        return -1;
    }

    private void onFlush() {
        if (this.disableFlush) {
            return;
        }
        try {
            this.decoder.flush();
            this.bufferInfo = new MediaCodec.BufferInfo();
            this.lastOutputBufferIndex = -1;
        } catch (Exception unused) {
        }
    }

    private void onRelease() {
        if (this.released) {
            return;
        }
        this.released = true;
        releaseOutputBuffer();
        releaseDecoder();
    }

    private boolean onRenderFrame() {
        int i16 = this.lastOutputBufferIndex;
        if (i16 == -1) {
            return false;
        }
        int iReleaseOutputBuffer = releaseOutputBuffer(i16, true);
        this.lastOutputBufferIndex = -1;
        return iReleaseOutputBuffer == 0;
    }

    private int onSendBytes(ByteBuffer byteBuffer, long j16) {
        int iDequeueInputBuffer = dequeueInputBuffer();
        if (iDequeueInputBuffer < 0) {
            return -1;
        }
        ByteBuffer inputBuffer = getInputBuffer(iDequeueInputBuffer);
        if (inputBuffer == null) {
            return -2;
        }
        inputBuffer.clear();
        byteBuffer.position(0);
        inputBuffer.put(byteBuffer);
        return queueInputBuffer(iDequeueInputBuffer, 0, byteBuffer.limit(), j16, 0);
    }

    private long presentationTime() {
        return this.bufferInfo.presentationTimeUs;
    }

    private int queueInputBuffer(int i16, int i17, int i18, long j16, int i19) throws MediaCodec.CryptoException {
        try {
            this.decoder.queueInputBuffer(i16, i17, i18, j16, i19);
            this.disableFlush = false;
            return 0;
        } catch (Error | Exception unused) {
            return -2;
        }
    }

    private void releaseAsync(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        decoderThreadCount.getAndIncrement();
        HandlerThread handlerThread = new HandlerThread("rfxpag_RfxHardwareDecoder_release_decoder");
        handlerThread.start();
        new Handler(handlerThread.getLooper()).post(new f(this, runnable, handlerThread));
    }

    private void releaseDecoder() {
        if (this.decoder == null) {
            return;
        }
        releaseAsync(new d(this));
    }

    private void releaseOutputBuffer() {
        int i16 = this.lastOutputBufferIndex;
        if (i16 != -1) {
            releaseOutputBuffer(i16, false);
            this.lastOutputBufferIndex = -1;
        }
    }

    private int releaseOutputBuffer(int i16, boolean z16) {
        try {
            this.decoder.releaseOutputBuffer(i16, z16);
            return 0;
        } catch (Error | Exception unused) {
            return -2;
        }
    }
}
