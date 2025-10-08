package com.tencent.tav.decoder;

import com.tencent.cso.CsoLoader;
import com.tencent.tav.ResourceLoadUtil;
import ie0.a;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public class AudioMixer {
    public static final int OUTPUT_CHANNEL_COUNT = 1;
    public static final int OUTPUT_SAMPLE_RATE = 44100;
    private static final int SIGNED_SHORT_LIMIT = 32768;
    private static final String TAG = "AudioMixer";
    private static final int UNSIGNED_SHORT_MAX = 65535;
    private byte _hellAccFlag_;
    private ByteBuffer cachedByteBuffer;
    private ByteBuffer cachedMergedBuffer;
    private short[] cachedMergedBytes;
    private int destAudioChannelCount;
    private int destAudioSampleRate;
    private ByteBuffer emptyAudioBuffer;
    private long nativeContext;
    private int pcmEncoding;
    private short[] resampleBuffer;
    private short[] sampleBuffer;
    private float sampleFactor;
    private boolean singleChannel;
    private int srcNumChannels;
    private int srcSampleRate;

    static {
        if (ResourceLoadUtil.isLoaded()) {
            return;
        }
        try {
            System.out.println("loadlibrary : tav start");
            ArrayList arrayList = new ArrayList();
            arrayList.add("tav");
            Object obj = new Object();
            Collections.reverse(arrayList);
            a.d(obj, arrayList.toArray(), "com/tencent/tav/decoder/AudioMixer", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            CsoLoader.e((String) arrayList.get(0));
            a.f(obj, "com/tencent/tav/decoder/AudioMixer", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            ResourceLoadUtil.setLoaded(true);
            System.out.println("loadlibrary : tav end");
        } catch (Throwable unused) {
        }
    }

    public AudioMixer() {
        this(44100, 1);
    }

    private short[] downRemix(short[] sArr) {
        ShortBuffer shortBufferWrap = ShortBuffer.wrap(sArr);
        ShortBuffer shortBufferAllocate = ShortBuffer.allocate(sArr.length);
        downRemix(shortBufferWrap, shortBufferAllocate);
        return shortBufferAllocate.array();
    }

    private short[] getCachedSampleBuffer(int i16) {
        short[] sArr = this.sampleBuffer;
        if (sArr != null && sArr.length >= i16) {
            return sArr;
        }
        short[] sArr2 = new short[i16];
        this.sampleBuffer = sArr2;
        return sArr2;
    }

    private int getResampleLength(int i16) {
        int i17 = (int) (i16 * this.sampleFactor);
        return i17 % 2 == 1 ? i17 - 1 : i17;
    }

    private native void nativeRelease(long j16);

    private native long nativeSetup(int i16, int i17);

    private native void readShortFromStream(long j16, short[] sArr);

    private short[] resample(short[] sArr, int i16) {
        float f16 = this.sampleFactor;
        if (f16 == 1.0f) {
            return sArr;
        }
        if (Float.compare(f16, 0.5f) == 0) {
            return downRemix(sArr);
        }
        int resampleLength = getResampleLength(i16);
        short[] sArr2 = this.resampleBuffer;
        if (sArr2 == null || sArr2.length < resampleLength) {
            sArr2 = new short[resampleLength];
            this.resampleBuffer = sArr2;
        }
        float f17 = 1.0f / this.sampleFactor;
        int i17 = 0;
        if (this.singleChannel) {
            while (i17 < resampleLength) {
                short s16 = sArr[(int) (i17 * f17)];
                sArr2[i17 + 1] = s16;
                sArr2[i17] = s16;
                i17 += 2;
            }
        } else {
            while (i17 < resampleLength) {
                int i18 = ((int) (i17 * 0.5d * f17)) * 2;
                sArr2[i17] = sArr[i18];
                sArr2[i17 + 1] = sArr[i18 + 1];
                i17 += 2;
            }
        }
        return sArr2;
    }

    private native int writeShortToStream(long j16, short[] sArr, int i16, float f16, float f17, float f18);

    public void finalize() {
        release();
    }

    public int getDestAudioChannelCount() {
        return this.destAudioChannelCount;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0066 A[PHI: r6
  0x0066: PHI (r6v3 int) = (r6v1 int), (r6v2 int) binds: [B:17:0x0064, B:20:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.nio.ByteBuffer mergeSamples(java.nio.ShortBuffer r8, java.nio.ShortBuffer r9) {
        /*
            r7 = this;
            java.nio.ByteBuffer r0 = r7.cachedMergedBuffer
            if (r0 == 0) goto L17
            int r0 = r0.capacity()
            int r1 = r8.limit()
            int r1 = r1 * 2
            if (r0 >= r1) goto L11
            goto L17
        L11:
            java.nio.ByteBuffer r0 = r7.cachedMergedBuffer
            r0.clear()
            goto L2a
        L17:
            int r0 = r8.limit()
            int r0 = r0 * 2
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
            r7.cachedMergedBuffer = r0
            java.nio.ByteOrder r1 = r8.order()
            r0.order(r1)
        L2a:
            short[] r0 = r7.cachedMergedBytes
            if (r0 == 0) goto L37
            int r0 = r0.length
            int r1 = r8.limit()
            int r1 = r1 * 2
            if (r0 >= r1) goto L41
        L37:
            int r0 = r8.limit()
            int r0 = r0 * 2
            short[] r0 = new short[r0]
            r7.cachedMergedBytes = r0
        L41:
            java.nio.ByteBuffer r0 = r7.cachedMergedBuffer
            java.nio.ShortBuffer r0 = r0.asShortBuffer()
            short[] r1 = r7.cachedMergedBytes
            int r2 = r8.limit()
            int r3 = r9.limit()
            int r2 = java.lang.Math.min(r2, r3)
            r3 = 0
            r4 = r3
        L57:
            if (r4 >= r2) goto L73
            short r5 = r8.get(r4)
            short r6 = r9.get(r4)
            int r5 = r5 + r6
            r6 = -32768(0xffffffffffff8000, float:NaN)
            if (r5 >= r6) goto L68
        L66:
            r5 = r6
            goto L6d
        L68:
            r6 = 32767(0x7fff, float:4.5916E-41)
            if (r5 <= r6) goto L6d
            goto L66
        L6d:
            short r5 = (short) r5
            r1[r4] = r5
            int r4 = r4 + 1
            goto L57
        L73:
            r0.put(r1, r3, r2)
            int r9 = r8.limit()
            if (r2 >= r9) goto L82
            r8.position(r2)
            r0.put(r8)
        L82:
            java.nio.ByteBuffer r9 = r7.cachedMergedBuffer
            r9.position(r3)
            java.nio.ByteBuffer r9 = r7.cachedMergedBuffer
            int r8 = r8.limit()
            int r8 = r8 * 2
            r9.limit(r8)
            java.nio.ByteBuffer r8 = r7.cachedMergedBuffer
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tav.decoder.AudioMixer.mergeSamples(java.nio.ShortBuffer, java.nio.ShortBuffer):java.nio.ByteBuffer");
    }

    public ByteBuffer processBytes(ByteBuffer byteBuffer, float f16, float f17, float f18) {
        int iLimit;
        short[] cachedSampleBuffer;
        ByteBuffer byteBufferAllocate;
        if (f16 == 1.0f && f17 == 1.0f && f18 == 1.0f && this.sampleFactor == 1.0f) {
            return byteBuffer;
        }
        int i16 = this.pcmEncoding;
        if (i16 == 2) {
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            iLimit = shortBufferAsShortBuffer.limit();
            cachedSampleBuffer = getCachedSampleBuffer(iLimit);
            shortBufferAsShortBuffer.get(cachedSampleBuffer, 0, iLimit);
        } else {
            if (i16 != 3) {
                return byteBuffer;
            }
            iLimit = byteBuffer.limit();
            byteBuffer.get(new byte[iLimit], 0, iLimit);
            cachedSampleBuffer = getCachedSampleBuffer(iLimit);
            for (int i17 = 0; i17 < iLimit; i17++) {
                cachedSampleBuffer[i17] = r2[i17];
            }
        }
        short[] sArrResample = resample(cachedSampleBuffer, iLimit);
        int resampleLength = getResampleLength(iLimit);
        if (f17 == 0.0f) {
            resampleLength = (int) (resampleLength / f16);
        } else if (f16 != 1.0f || f17 != 1.0f || f18 != 1.0f) {
            resampleLength = writeShortToStream(this.nativeContext, sArrResample, resampleLength / this.destAudioChannelCount, f16, f17, f18) * this.destAudioChannelCount;
            sArrResample = getCachedSampleBuffer(resampleLength);
            readShortFromStream(this.nativeContext, sArrResample);
        }
        if (f17 == 0.0f) {
            ByteBuffer byteBuffer2 = this.emptyAudioBuffer;
            if (byteBuffer2 == null || byteBuffer2.limit() < resampleLength * 2) {
                int i18 = resampleLength * 2;
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i18);
                this.emptyAudioBuffer = byteBufferAllocate2;
                byteBufferAllocate2.order(byteBuffer.order());
                this.emptyAudioBuffer.put(new byte[i18]);
            }
            byteBufferAllocate = this.emptyAudioBuffer;
        } else {
            ByteBuffer byteBuffer3 = this.cachedByteBuffer;
            if (byteBuffer3 == null || byteBuffer3.capacity() < resampleLength * 2) {
                byteBufferAllocate = ByteBuffer.allocate(resampleLength * 2);
                this.cachedByteBuffer = byteBufferAllocate;
                byteBufferAllocate.order(byteBuffer.order());
            } else {
                byteBufferAllocate = this.cachedByteBuffer;
                byteBufferAllocate.clear();
            }
            byteBufferAllocate.asShortBuffer().put(sArrResample, 0, resampleLength);
        }
        byteBufferAllocate.position(0);
        byteBufferAllocate.limit(resampleLength * 2);
        return byteBufferAllocate;
    }

    public final void release() {
        nativeRelease(this.nativeContext);
        this.nativeContext = 0L;
    }

    public void setAudioInfo(int i16, int i17, int i18) {
        this.srcSampleRate = i16;
        this.srcNumChannels = i17;
        this.sampleFactor = (this.destAudioSampleRate * this.destAudioChannelCount) / ((i16 * i17) * 1.0f);
        this.singleChannel = i17 == 1;
        this.pcmEncoding = i18;
    }

    public AudioMixer(int i16, int i17) {
        this.srcSampleRate = 44100;
        this.srcNumChannels = 1;
        this.destAudioSampleRate = i16;
        this.destAudioChannelCount = i17;
        this.nativeContext = nativeSetup(i16, i17);
        this.sampleFactor = 1.0f;
        this.singleChannel = i17 == 1;
        this.pcmEncoding = 2;
    }

    public void downRemix(ShortBuffer shortBuffer, ShortBuffer shortBuffer2) {
        int iMin = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
        for (int i16 = 0; i16 < iMin; i16++) {
            int i17 = ((shortBuffer.get() + Short.MIN_VALUE) + (shortBuffer.get() + Short.MIN_VALUE)) / 2;
            if (i17 >= 65536) {
                i17 = -1;
            }
            shortBuffer2.put((short) (i17 - 32768));
        }
    }
}
