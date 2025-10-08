package com.tencent.qqmusic.mediaplayer.codec;

import com.tencent.qqmusic.mediaplayer.AudioInformation;
import com.tencent.qqmusic.mediaplayer.NativeLibs;
import com.tencent.qqmusic.mediaplayer.upstream.FileDataSource;
import com.tencent.qqmusic.mediaplayer.upstream.IDataSource;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes11.dex */
public class NativeDecoder extends BaseDecoder {
    private static final String TAG = "NativeDecoder";
    private final ReadWriteLock mReadWriteLock = new ReentrantReadWriteLock();
    private long mNativePointer = 0;

    private native int nativeDecode(long j16, byte[] bArr, int i16, int i17);

    private native AudioInformation nativeGetAudioInformation(long j16);

    private native long nativeGetBytePositionOfTime(long j16, long j17);

    private native long nativeGetCurrentPosition(long j16);

    private native int nativeGetDetailErrorCode(long j16);

    private native String nativeGetDetailErrorDescription(long j16);

    private native long nativeGetDuration(long j16);

    private native long nativeGetMinBufferSize(long j16);

    private native long[] nativeInit(long j16);

    private native long[] nativeInit(IDataSource iDataSource);

    private native int nativeRelease(long j16);

    private native long nativeSeekTo(long j16, long j17);

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public int decodeData(int i16, byte[] bArr) {
        this.mReadWriteLock.readLock().lock();
        try {
            return nativeDecode(this.mNativePointer, bArr, 0, i16);
        } finally {
            this.mReadWriteLock.readLock().unlock();
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public AudioInformation getAudioInformation() {
        this.mReadWriteLock.readLock().lock();
        try {
            return nativeGetAudioInformation(this.mNativePointer);
        } finally {
            this.mReadWriteLock.readLock().unlock();
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public long getBytePositionOfTime(long j16) {
        this.mReadWriteLock.readLock().lock();
        try {
            return nativeGetBytePositionOfTime(this.mNativePointer, j16);
        } finally {
            this.mReadWriteLock.readLock().unlock();
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public long getCurrentTime() {
        this.mReadWriteLock.readLock().lock();
        try {
            return nativeGetCurrentPosition(this.mNativePointer);
        } finally {
            this.mReadWriteLock.readLock().unlock();
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public long getDuration() {
        this.mReadWriteLock.readLock().lock();
        try {
            return nativeGetDuration(this.mNativePointer);
        } finally {
            this.mReadWriteLock.readLock().unlock();
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public int getErrorCodeMask() {
        return -1;
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public long getMinBufferSize() {
        this.mReadWriteLock.readLock().lock();
        try {
            return nativeGetMinBufferSize(this.mNativePointer);
        } finally {
            this.mReadWriteLock.readLock().unlock();
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public List<NativeLibs> getNativeLibs() {
        return Arrays.asList(NativeLibs.audioCommon, NativeLibs.formatDetector, NativeLibs.codecFactory, NativeLibs.decoderJni, NativeLibs.cppShared, NativeLibs.stlportShared, NativeLibs.xlog, NativeLibs.xFFmpeg);
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public int init(IDataSource iDataSource) {
        long j16;
        this.mReadWriteLock.writeLock().lock();
        try {
            long[] jArrNativeInit = nativeInit(iDataSource);
            if (jArrNativeInit == null || jArrNativeInit.length < 2) {
                j16 = -1;
            } else {
                this.mNativePointer = jArrNativeInit[0];
                j16 = jArrNativeInit[1];
            }
            int i16 = (int) j16;
            return i16;
        } finally {
            this.mReadWriteLock.writeLock().unlock();
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public int release() {
        this.mReadWriteLock.writeLock().lock();
        try {
            int iNativeRelease = nativeRelease(this.mNativePointer);
            this.mNativePointer = 0L;
            return iNativeRelease;
        } finally {
            this.mReadWriteLock.writeLock().unlock();
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public int seekTo(int i16) {
        this.mReadWriteLock.readLock().lock();
        try {
            return (int) nativeSeekTo(this.mNativePointer, i16);
        } finally {
            this.mReadWriteLock.readLock().unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x002d  */
    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int init(com.tencent.qqmusic.mediaplayer.upstream.INativeDataSource r3) {
        /*
            r2 = this;
            java.util.concurrent.locks.ReadWriteLock r0 = r2.mReadWriteLock
            java.util.concurrent.locks.Lock r0 = r0.writeLock()
            r0.lock()
            if (r3 == 0) goto L2d
            long r0 = r3.getNativeInstance()     // Catch: java.lang.Throwable -> L22
            long[] r3 = r2.nativeInit(r0)     // Catch: java.lang.Throwable -> L22
            if (r3 == 0) goto L2d
            int r0 = r3.length     // Catch: java.lang.Throwable -> L22
            r1 = 2
            if (r0 < r1) goto L2d
            r0 = 0
            r0 = r3[r0]     // Catch: java.lang.Throwable -> L22
            r2.mNativePointer = r0     // Catch: java.lang.Throwable -> L22
            r0 = 1
            r0 = r3[r0]     // Catch: java.lang.Throwable -> L22
            goto L2f
        L22:
            r3 = move-exception
            java.util.concurrent.locks.ReadWriteLock r0 = r2.mReadWriteLock
            java.util.concurrent.locks.Lock r0 = r0.writeLock()
            r0.unlock()
            throw r3
        L2d:
            r0 = -1
        L2f:
            int r3 = (int) r0
            java.util.concurrent.locks.ReadWriteLock r0 = r2.mReadWriteLock
            java.util.concurrent.locks.Lock r0 = r0.writeLock()
            r0.unlock()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qqmusic.mediaplayer.codec.NativeDecoder.init(com.tencent.qqmusic.mediaplayer.upstream.INativeDataSource):int");
    }

    @Override // com.tencent.qqmusic.mediaplayer.codec.BaseDecoder
    public int init(String str, boolean z16) {
        return init(new FileDataSource(str));
    }
}
