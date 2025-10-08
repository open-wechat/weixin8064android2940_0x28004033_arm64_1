package org.libpag;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.HandlerThread;
import android.os.SystemClock;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.libpag.d;

/* loaded from: classes13.dex */
class HardwareDecoder {

    /* renamed from: f, reason: collision with root package name */
    private static final AtomicInteger f321570f = new AtomicInteger();

    /* renamed from: b, reason: collision with root package name */
    private MediaCodec f321572b;

    /* renamed from: a, reason: collision with root package name */
    private VideoSurface f321571a = null;

    /* renamed from: c, reason: collision with root package name */
    private boolean f321573c = true;

    /* renamed from: d, reason: collision with root package name */
    private MediaCodec.BufferInfo f321574d = new MediaCodec.BufferInfo();

    /* renamed from: e, reason: collision with root package name */
    private int f321575e = -1;

    public class a implements d.b {

        /* renamed from: a, reason: collision with root package name */
        private MediaCodec f321576a;

        /* renamed from: b, reason: collision with root package name */
        private long f321577b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ MediaFormat f321578c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ VideoSurface f321579d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ MediaCodec[] f321580e;

        public a(MediaFormat mediaFormat, VideoSurface videoSurface, MediaCodec[] mediaCodecArr) {
            this.f321578c = mediaFormat;
            this.f321579d = videoSurface;
            this.f321580e = mediaCodecArr;
        }

        @Override // org.libpag.d.b
        public void a(boolean z16) {
            if (z16 && this.f321576a != null) {
                long jUptimeMillis = SystemClock.uptimeMillis() - this.f321577b;
                try {
                    this.f321576a.stop();
                } catch (Exception unused) {
                }
                try {
                    this.f321576a.release();
                } catch (Exception unused2) {
                }
                this.f321576a = null;
                this.f321579d.a();
                new RuntimeException("init decoder timeout. cost: " + jUptimeMillis + "ms");
            }
            if (!z16) {
                this.f321580e[0] = this.f321576a;
            }
            HardwareDecoder.f321570f.getAndDecrement();
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            this.f321577b = SystemClock.uptimeMillis();
            try {
                MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(this.f321578c.getString("mime"));
                this.f321576a = mediaCodecCreateDecoderByType;
                mediaCodecCreateDecoderByType.configure(this.f321578c, this.f321579d.getInputSurface(), (MediaCrypto) null, 0);
                this.f321576a.start();
            } catch (Exception unused) {
                MediaCodec mediaCodec = this.f321576a;
                if (mediaCodec != null) {
                    mediaCodec.release();
                    this.f321576a = null;
                    this.f321579d.a();
                }
            }
        }
    }

    private static HardwareDecoder Create(MediaFormat mediaFormat) {
        VideoSurface videoSurfaceA;
        AtomicInteger atomicInteger = f321570f;
        if (atomicInteger.get() >= 10 || (videoSurfaceA = VideoSurface.a(mediaFormat.getInteger("width"), mediaFormat.getInteger("height"))) == null) {
            return null;
        }
        atomicInteger.getAndIncrement();
        HandlerThread handlerThread = new HandlerThread("libpag_GPUDecoder_init_decoder");
        try {
            handlerThread.start();
            MediaCodec[] mediaCodecArr = {null};
            boolean zA = new d(handlerThread.getLooper()).a(new a(mediaFormat, videoSurfaceA, mediaCodecArr), 2000L);
            handlerThread.quitSafely();
            if (!zA) {
                return null;
            }
            HardwareDecoder hardwareDecoder = new HardwareDecoder();
            hardwareDecoder.f321571a = videoSurfaceA;
            hardwareDecoder.f321572b = mediaCodecArr[0];
            return hardwareDecoder;
        } catch (Error | Exception unused) {
            f321570f.getAndDecrement();
            return null;
        }
    }

    private int dequeueInputBuffer() {
        try {
            return this.f321572b.dequeueInputBuffer(1000L);
        } catch (Error | Exception unused) {
            return -1;
        }
    }

    private int dequeueOutputBuffer() {
        try {
            return this.f321572b.dequeueOutputBuffer(this.f321574d, 1000L);
        } catch (Exception unused) {
            return -1;
        }
    }

    private ByteBuffer getInputBuffer(int i16) {
        try {
            return this.f321572b.getInputBuffer(i16);
        } catch (Error | Exception unused) {
            return null;
        }
    }

    private VideoSurface getVideoSurface() {
        return this.f321571a;
    }

    private int onDecodeFrame() {
        releaseOutputBuffer();
        try {
            int iDequeueOutputBuffer = dequeueOutputBuffer();
            if ((this.f321574d.flags & 4) == 0) {
                if (iDequeueOutputBuffer >= 0) {
                    this.f321575e = iDequeueOutputBuffer;
                }
                return this.f321575e != -1 ? 0 : -1;
            }
            if (iDequeueOutputBuffer < 0) {
                return -3;
            }
            this.f321575e = iDequeueOutputBuffer;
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
        if (this.f321573c) {
            return;
        }
        try {
            this.f321572b.flush();
            this.f321574d = new MediaCodec.BufferInfo();
            this.f321575e = -1;
        } catch (Exception unused) {
        }
    }

    private void onRelease() {
        if (this.f321572b == null) {
            return;
        }
        releaseOutputBuffer();
        try {
            this.f321572b.stop();
        } catch (Exception unused) {
        }
        try {
            this.f321572b.release();
        } catch (Exception unused2) {
        }
        this.f321572b = null;
        this.f321571a.a();
    }

    private boolean onRenderFrame() {
        int i16 = this.f321575e;
        if (i16 == -1) {
            return false;
        }
        int iReleaseOutputBuffer = releaseOutputBuffer(i16, true);
        this.f321575e = -1;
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
        return this.f321574d.presentationTimeUs;
    }

    private int queueInputBuffer(int i16, int i17, int i18, long j16, int i19) throws MediaCodec.CryptoException {
        try {
            this.f321572b.queueInputBuffer(i16, i17, i18, j16, i19);
            this.f321573c = false;
            return 0;
        } catch (Error | Exception unused) {
            return -2;
        }
    }

    private void releaseOutputBuffer() {
        int i16 = this.f321575e;
        if (i16 != -1) {
            releaseOutputBuffer(i16, false);
            this.f321575e = -1;
        }
    }

    private int releaseOutputBuffer(int i16, boolean z16) {
        try {
            this.f321572b.releaseOutputBuffer(i16, z16);
            return 0;
        } catch (Error | Exception unused) {
            return -2;
        }
    }
}
