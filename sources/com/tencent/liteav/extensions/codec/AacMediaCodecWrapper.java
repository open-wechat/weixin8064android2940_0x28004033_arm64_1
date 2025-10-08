package com.tencent.liteav.extensions.codec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;

/* loaded from: classes13.dex */
public class AacMediaCodecWrapper {

    /* renamed from: a, reason: collision with root package name */
    MediaFormat f28001a;

    /* renamed from: b, reason: collision with root package name */
    int f28002b = 0;

    /* renamed from: c, reason: collision with root package name */
    private final String f28003c;

    /* renamed from: d, reason: collision with root package name */
    private final int f28004d;

    /* renamed from: e, reason: collision with root package name */
    private MediaCodec f28005e;

    /* renamed from: f, reason: collision with root package name */
    private final MediaCodec.BufferInfo f28006f;

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final int f28007a = 1;

        /* renamed from: b, reason: collision with root package name */
        public static final int f28008b = 2;

        /* renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ int[] f28009c = {1, 2};
    }

    public AacMediaCodecWrapper(int i16) {
        this.f28004d = i16;
        this.f28003c = i16 == a.f28007a ? "HardwareAacEncoder" : "HardwareAacDecoder";
        this.f28006f = new MediaCodec.BufferInfo();
    }

    private ByteBuffer b() {
        try {
            int iDequeueOutputBuffer = this.f28005e.dequeueOutputBuffer(this.f28006f, TimeUnit.MILLISECONDS.toMicros(5L));
            if (iDequeueOutputBuffer == -1) {
                return null;
            }
            if (iDequeueOutputBuffer == -3) {
                Log.i(this.f28003c, "codec output buffers changed.", new Object[0]);
                return null;
            }
            if (iDequeueOutputBuffer == -2) {
                this.f28001a = this.f28005e.getOutputFormat();
                Log.i(this.f28003c, "codec output format changed: " + this.f28001a, new Object[0]);
                return null;
            }
            if (iDequeueOutputBuffer < 0) {
                Log.e(this.f28003c, "unexpected result from dequeueOutputBuffer: ".concat(String.valueOf(iDequeueOutputBuffer)), new Object[0]);
                return null;
            }
            ByteBuffer outputBuffer = LiteavSystemInfo.getSystemOSVersionInt() >= 21 ? this.f28005e.getOutputBuffer(iDequeueOutputBuffer) : this.f28005e.getOutputBuffers()[iDequeueOutputBuffer];
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.f28006f.size);
            byteBufferAllocateDirect.put(outputBuffer);
            this.f28005e.releaseOutputBuffer(iDequeueOutputBuffer, false);
            int i16 = this.f28002b;
            if (i16 > 0) {
                this.f28002b = i16 - 1;
            }
            return byteBufferAllocateDirect;
        } catch (Exception e16) {
            Log.e(this.f28003c, "dequeueOutputBuffer failed. ".concat(String.valueOf(e16)), new Object[0]);
            return null;
        }
    }

    public final boolean a(MediaFormat mediaFormat) {
        if (this.f28005e == null && mediaFormat != null) {
            try {
                boolean z16 = this.f28004d == a.f28007a;
                if (z16) {
                    this.f28005e = MediaCodec.createEncoderByType("audio/mp4a-latm");
                } else {
                    this.f28005e = MediaCodec.createDecoderByType("audio/mp4a-latm");
                }
                this.f28005e.configure(mediaFormat, (Surface) null, (MediaCrypto) null, z16 ? 1 : 0);
                this.f28005e.start();
                return true;
            } catch (IOException e16) {
                Log.e(this.f28003c, "create codec failed. ".concat(String.valueOf(e16)), new Object[0]);
                a();
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0063 -> B:27:0x0059). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.nio.ByteBuffer processFrame(java.nio.ByteBuffer r14) throws android.media.MediaCodec.CryptoException {
        /*
            r13 = this;
            android.media.MediaCodec r0 = r13.f28005e
            r1 = 0
            if (r0 == 0) goto L66
            if (r14 != 0) goto L8
            goto L66
        L8:
            r2 = 0
            java.nio.ByteBuffer[] r0 = r0.getInputBuffers()     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L3d
            int r3 = r0.length     // Catch: java.lang.Exception -> L47
            if (r3 > 0) goto L13
            goto L3d
        L13:
            android.media.MediaCodec r3 = r13.f28005e     // Catch: java.lang.Exception -> L47
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Exception -> L47
            r5 = 5
            long r4 = r4.toMicros(r5)     // Catch: java.lang.Exception -> L47
            int r7 = r3.dequeueInputBuffer(r4)     // Catch: java.lang.Exception -> L47
            if (r7 >= 0) goto L24
            goto L59
        L24:
            int r9 = r14.remaining()     // Catch: java.lang.Exception -> L47
            r0 = r0[r7]     // Catch: java.lang.Exception -> L47
            r0.put(r14)     // Catch: java.lang.Exception -> L47
            android.media.MediaCodec r6 = r13.f28005e     // Catch: java.lang.Exception -> L47
            r8 = 0
            r10 = 0
            r12 = 0
            r6.queueInputBuffer(r7, r8, r9, r10, r12)     // Catch: java.lang.Exception -> L47
            int r14 = r13.f28002b     // Catch: java.lang.Exception -> L47
            int r14 = r14 + 1
            r13.f28002b = r14     // Catch: java.lang.Exception -> L47
            goto L59
        L3d:
            java.lang.String r14 = r13.f28003c     // Catch: java.lang.Exception -> L47
            java.lang.String r0 = "get invalid input buffers."
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> L47
            com.tencent.liteav.base.Log.e(r14, r0, r3)     // Catch: java.lang.Exception -> L47
            goto L59
        L47:
            r14 = move-exception
            java.lang.String r0 = r13.f28003c
            java.lang.String r14 = java.lang.String.valueOf(r14)
            java.lang.String r3 = "feedData failed. "
            java.lang.String r14 = r3.concat(r14)
            java.lang.Object[] r3 = new java.lang.Object[r2]
            com.tencent.liteav.base.Log.e(r0, r14, r3)
        L59:
            r14 = 3
            if (r2 >= r14) goto L66
            java.nio.ByteBuffer r14 = r13.b()
            if (r14 == 0) goto L63
            return r14
        L63:
            int r2 = r2 + 1
            goto L59
        L66:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.extensions.codec.AacMediaCodecWrapper.processFrame(java.nio.ByteBuffer):java.nio.ByteBuffer");
    }

    public final void a() {
        MediaCodec mediaCodec = this.f28005e;
        if (mediaCodec == null) {
            return;
        }
        try {
            mediaCodec.stop();
        } catch (Exception e16) {
            Log.e(this.f28003c, "codec stop failed.".concat(String.valueOf(e16)), new Object[0]);
        }
        try {
            this.f28005e.release();
        } catch (Exception e17) {
            Log.e(this.f28003c, "codec release failed.".concat(String.valueOf(e17)), new Object[0]);
        }
        this.f28005e = null;
        this.f28002b = 0;
    }
}
