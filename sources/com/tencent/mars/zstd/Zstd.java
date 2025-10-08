package com.tencent.mars.zstd;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes10.dex */
public class Zstd {
    public static native long compress(byte[] bArr, byte[] bArr2, int i16);

    public static byte[] compress(byte[] bArr) {
        return compress(bArr, 3);
    }

    public static native long compressBound(long j16);

    public static native long compressByteArray(byte[] bArr, int i16, int i17, byte[] bArr2, int i18, int i19, int i26);

    public static native long compressDirectByteBuffer(ByteBuffer byteBuffer, int i16, int i17, ByteBuffer byteBuffer2, int i18, int i19, int i26);

    public static native long compressDirectByteBufferFastDict(ByteBuffer byteBuffer, int i16, int i17, ByteBuffer byteBuffer2, int i18, int i19, ZstdDictCompress zstdDictCompress);

    public static native long compressDirectByteBufferUsingDict(ByteBuffer byteBuffer, int i16, int i17, ByteBuffer byteBuffer2, int i18, int i19, byte[] bArr, int i26);

    public static native long compressFastDict(byte[] bArr, int i16, byte[] bArr2, int i17, int i18, ZstdDictCompress zstdDictCompress);

    public static native long compressUsingDict(byte[] bArr, int i16, byte[] bArr2, int i17, int i18, byte[] bArr3, int i19);

    @Deprecated
    public static long compressUsingDict(byte[] bArr, byte[] bArr2, byte[] bArr3, int i16) {
        return compressUsingDict(bArr, 0, bArr2, 0, bArr2.length, bArr3, i16);
    }

    public static native long decompress(byte[] bArr, byte[] bArr2);

    public static byte[] decompress(byte[] bArr, int i16) {
        byte[] bArr2 = new byte[i16];
        long jDecompress = decompress(bArr2, bArr);
        if (isError(jDecompress)) {
            throw new RuntimeException(getErrorName(jDecompress));
        }
        return jDecompress != ((long) i16) ? Arrays.copyOfRange(bArr2, 0, (int) jDecompress) : bArr2;
    }

    public static native long decompressByteArray(byte[] bArr, int i16, int i17, byte[] bArr2, int i18, int i19);

    public static native long decompressDirectByteBuffer(ByteBuffer byteBuffer, int i16, int i17, ByteBuffer byteBuffer2, int i18, int i19);

    public static native long decompressDirectByteBufferFastDict(ByteBuffer byteBuffer, int i16, int i17, ByteBuffer byteBuffer2, int i18, int i19, ZstdDictDecompress zstdDictDecompress);

    public static native long decompressDirectByteBufferUsingDict(ByteBuffer byteBuffer, int i16, int i17, ByteBuffer byteBuffer2, int i18, int i19, byte[] bArr);

    public static native long decompressFastDict(byte[] bArr, int i16, byte[] bArr2, int i17, int i18, ZstdDictDecompress zstdDictDecompress);

    public static native long decompressUsingDict(byte[] bArr, int i16, byte[] bArr2, int i17, int i18, byte[] bArr3);

    @Deprecated
    public static long decompressUsingDict(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return decompressUsingDict(bArr, 0, bArr2, 0, bArr2.length, bArr3);
    }

    public static native long decompressedDirectByteBufferSize(ByteBuffer byteBuffer, int i16, int i17);

    public static long decompressedSize(ByteBuffer byteBuffer) {
        return decompressedDirectByteBufferSize(byteBuffer, byteBuffer.position(), byteBuffer.limit() - byteBuffer.position());
    }

    public static native long decompressedSize(byte[] bArr);

    public static native String getErrorName(long j16);

    public static native boolean isError(long j16);

    public static long trainFromBuffer(byte[][] bArr, byte[] bArr2) {
        return trainFromBuffer(bArr, bArr2, false);
    }

    public static native long trainFromBuffer(byte[][] bArr, byte[] bArr2, boolean z16);

    public static long trainFromBufferDirect(ByteBuffer byteBuffer, int[] iArr, ByteBuffer byteBuffer2) {
        return trainFromBufferDirect(byteBuffer, iArr, byteBuffer2, false);
    }

    public static native long trainFromBufferDirect(ByteBuffer byteBuffer, int[] iArr, ByteBuffer byteBuffer2, boolean z16);

    public static byte[] compress(byte[] bArr, int i16) {
        long jCompressBound = compressBound(bArr.length);
        if (jCompressBound > 2147483647L) {
            throw new RuntimeException("Max output size is greater than MAX_INT");
        }
        byte[] bArr2 = new byte[(int) jCompressBound];
        long jCompress = compress(bArr2, bArr, i16);
        if (isError(jCompress)) {
            throw new RuntimeException(getErrorName(jCompress));
        }
        return Arrays.copyOfRange(bArr2, 0, (int) jCompress);
    }

    public static byte[] compressUsingDict(byte[] bArr, byte[] bArr2, int i16) {
        long jCompressBound = compressBound(bArr.length);
        if (jCompressBound > 2147483647L) {
            throw new RuntimeException("Max output size is greater than MAX_INT");
        }
        byte[] bArr3 = new byte[(int) jCompressBound];
        long jCompressUsingDict = compressUsingDict(bArr3, 0, bArr, 0, bArr.length, bArr2, i16);
        if (isError(jCompressUsingDict)) {
            throw new RuntimeException(getErrorName(jCompressUsingDict));
        }
        return Arrays.copyOfRange(bArr3, 0, (int) jCompressUsingDict);
    }

    public static int decompress(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        if (byteBuffer2.isDirect()) {
            if (byteBuffer.isDirect()) {
                long jDecompressDirectByteBuffer = decompressDirectByteBuffer(byteBuffer, byteBuffer.position(), byteBuffer.limit() - byteBuffer.position(), byteBuffer2, byteBuffer2.position(), byteBuffer2.limit() - byteBuffer2.position());
                if (!isError(jDecompressDirectByteBuffer)) {
                    byteBuffer2.position(byteBuffer2.limit());
                    int i16 = (int) jDecompressDirectByteBuffer;
                    byteBuffer.position(byteBuffer.position() + i16);
                    return i16;
                }
                throw new RuntimeException(getErrorName(jDecompressDirectByteBuffer));
            }
            throw new IllegalArgumentException("dstBuf must be a direct buffer");
        }
        throw new IllegalArgumentException("srcBuf must be a direct buffer");
    }

    public static int compress(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i16) {
        if (byteBuffer2.isDirect()) {
            if (byteBuffer.isDirect()) {
                long jCompressDirectByteBuffer = compressDirectByteBuffer(byteBuffer, byteBuffer.position(), byteBuffer.limit() - byteBuffer.position(), byteBuffer2, byteBuffer2.position(), byteBuffer2.limit() - byteBuffer2.position(), i16);
                if (!isError(jCompressDirectByteBuffer)) {
                    byteBuffer2.position(byteBuffer2.limit());
                    int i17 = (int) jCompressDirectByteBuffer;
                    byteBuffer.position(byteBuffer.position() + i17);
                    return i17;
                }
                throw new RuntimeException(getErrorName(jCompressDirectByteBuffer));
            }
            throw new IllegalArgumentException("dstBuf must be a direct buffer");
        }
        throw new IllegalArgumentException("srcBuf must be a direct buffer");
    }

    public static ByteBuffer decompress(ByteBuffer byteBuffer, int i16) {
        if (byteBuffer.isDirect()) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i16);
            long jDecompressDirectByteBuffer = decompressDirectByteBuffer(byteBufferAllocateDirect, 0, i16, byteBuffer, byteBuffer.position(), byteBuffer.limit());
            if (!isError(jDecompressDirectByteBuffer)) {
                byteBuffer.position(byteBuffer.limit());
                return byteBufferAllocateDirect;
            }
            throw new RuntimeException(getErrorName(jDecompressDirectByteBuffer));
        }
        throw new IllegalArgumentException("srcBuf must be a direct buffer");
    }

    public static ByteBuffer compress(ByteBuffer byteBuffer, int i16) {
        if (byteBuffer.isDirect()) {
            long jCompressBound = compressBound(byteBuffer.limit() - byteBuffer.position());
            if (jCompressBound <= 2147483647L) {
                int i17 = (int) jCompressBound;
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i17);
                long jCompressDirectByteBuffer = compressDirectByteBuffer(byteBufferAllocateDirect, 0, i17, byteBuffer, byteBuffer.position(), byteBuffer.limit() - byteBuffer.position(), i16);
                if (!isError(jCompressDirectByteBuffer)) {
                    byteBuffer.position(byteBuffer.limit());
                    byteBufferAllocateDirect.limit((int) jCompressDirectByteBuffer);
                    return byteBufferAllocateDirect;
                }
                throw new RuntimeException(getErrorName(jCompressDirectByteBuffer));
            }
            throw new RuntimeException("Max output size is greater than MAX_INT");
        }
        throw new IllegalArgumentException("srcBuf must be a direct buffer");
    }

    public static byte[] decompress(byte[] bArr, ZstdDictDecompress zstdDictDecompress, int i16) {
        byte[] bArr2 = new byte[i16];
        long jDecompressFastDict = decompressFastDict(bArr2, 0, bArr, 0, bArr.length, zstdDictDecompress);
        if (isError(jDecompressFastDict)) {
            throw new RuntimeException(getErrorName(jDecompressFastDict));
        }
        return jDecompressFastDict != ((long) i16) ? Arrays.copyOfRange(bArr2, 0, (int) jDecompressFastDict) : bArr2;
    }

    public static long decompress(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return decompressUsingDict(bArr, 0, bArr2, 0, bArr2.length, bArr3);
    }

    public static byte[] decompress(byte[] bArr, byte[] bArr2, int i16) {
        byte[] bArr3 = new byte[i16];
        long jDecompressUsingDict = decompressUsingDict(bArr3, 0, bArr, 0, bArr.length, bArr2);
        if (isError(jDecompressUsingDict)) {
            throw new RuntimeException(getErrorName(jDecompressUsingDict));
        }
        return jDecompressUsingDict != ((long) i16) ? Arrays.copyOfRange(bArr3, 0, (int) jDecompressUsingDict) : bArr3;
    }

    public static byte[] compress(byte[] bArr, ZstdDictCompress zstdDictCompress) {
        long jCompressBound = compressBound(bArr.length);
        if (jCompressBound <= 2147483647L) {
            byte[] bArr2 = new byte[(int) jCompressBound];
            long jCompressFastDict = compressFastDict(bArr2, 0, bArr, 0, bArr.length, zstdDictCompress);
            if (!isError(jCompressFastDict)) {
                return Arrays.copyOfRange(bArr2, 0, (int) jCompressFastDict);
            }
            throw new RuntimeException(getErrorName(jCompressFastDict));
        }
        throw new RuntimeException("Max output size is greater than MAX_INT");
    }

    public static int decompress(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, byte[] bArr) {
        if (byteBuffer2.isDirect()) {
            if (byteBuffer.isDirect()) {
                long jDecompressDirectByteBufferUsingDict = decompressDirectByteBufferUsingDict(byteBuffer, byteBuffer.position(), byteBuffer.limit() - byteBuffer.position(), byteBuffer2, byteBuffer2.position(), byteBuffer2.limit() - byteBuffer2.position(), bArr);
                if (!isError(jDecompressDirectByteBufferUsingDict)) {
                    byteBuffer2.position(byteBuffer2.limit());
                    int i16 = (int) jDecompressDirectByteBufferUsingDict;
                    byteBuffer.position(byteBuffer.position() + i16);
                    return i16;
                }
                throw new RuntimeException(getErrorName(jDecompressDirectByteBufferUsingDict));
            }
            throw new IllegalArgumentException("dstBuff must be a direct buffer");
        }
        throw new IllegalArgumentException("srcBuff must be a direct buffer");
    }

    public static long compress(byte[] bArr, byte[] bArr2, byte[] bArr3, int i16) {
        return compressUsingDict(bArr, 0, bArr2, 0, bArr2.length, bArr3, i16);
    }

    public static int compress(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, byte[] bArr, int i16) {
        if (byteBuffer2.isDirect()) {
            if (byteBuffer.isDirect()) {
                long jCompressDirectByteBufferUsingDict = compressDirectByteBufferUsingDict(byteBuffer, byteBuffer.position(), byteBuffer.limit() - byteBuffer.position(), byteBuffer2, byteBuffer2.position(), byteBuffer2.limit() - byteBuffer2.position(), bArr, i16);
                if (!isError(jCompressDirectByteBufferUsingDict)) {
                    byteBuffer2.position(byteBuffer2.limit());
                    int i17 = (int) jCompressDirectByteBufferUsingDict;
                    byteBuffer.limit(i17);
                    return i17;
                }
                throw new RuntimeException(getErrorName(jCompressDirectByteBufferUsingDict));
            }
            throw new IllegalArgumentException("dstBuf must be a direct buffer");
        }
        throw new IllegalArgumentException("srcBuf must be a direct buffer");
    }

    public static ByteBuffer decompress(ByteBuffer byteBuffer, byte[] bArr, int i16) {
        if (byteBuffer.isDirect()) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i16);
            long jDecompressDirectByteBufferUsingDict = decompressDirectByteBufferUsingDict(byteBufferAllocateDirect, 0, i16, byteBuffer, byteBuffer.position(), byteBuffer.limit(), bArr);
            if (!isError(jDecompressDirectByteBufferUsingDict)) {
                byteBuffer.position(byteBuffer.limit());
                return byteBufferAllocateDirect;
            }
            throw new RuntimeException(getErrorName(jDecompressDirectByteBufferUsingDict));
        }
        throw new IllegalArgumentException("srcBuff must be a direct buffer");
    }

    public static ByteBuffer compress(ByteBuffer byteBuffer, byte[] bArr, int i16) {
        if (byteBuffer.isDirect()) {
            long jCompressBound = compressBound(byteBuffer.limit() - byteBuffer.position());
            if (jCompressBound <= 2147483647L) {
                int i17 = (int) jCompressBound;
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i17);
                long jCompressDirectByteBufferUsingDict = compressDirectByteBufferUsingDict(byteBufferAllocateDirect, 0, i17, byteBuffer, byteBuffer.position(), byteBuffer.limit() - byteBuffer.position(), bArr, i16);
                if (!isError(jCompressDirectByteBufferUsingDict)) {
                    byteBuffer.position(byteBuffer.limit());
                    byteBufferAllocateDirect.limit((int) jCompressDirectByteBufferUsingDict);
                    return byteBufferAllocateDirect;
                }
                throw new RuntimeException(getErrorName(jCompressDirectByteBufferUsingDict));
            }
            throw new RuntimeException("Max output size is greater than MAX_INT");
        }
        throw new IllegalArgumentException("srcBuf must be a direct buffer");
    }

    public static int decompress(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ZstdDictDecompress zstdDictDecompress) {
        if (byteBuffer2.isDirect()) {
            if (byteBuffer.isDirect()) {
                long jDecompressDirectByteBufferFastDict = decompressDirectByteBufferFastDict(byteBuffer, byteBuffer.position(), byteBuffer.limit() - byteBuffer.position(), byteBuffer2, byteBuffer2.position(), byteBuffer2.limit() - byteBuffer2.position(), zstdDictDecompress);
                if (!isError(jDecompressDirectByteBufferFastDict)) {
                    byteBuffer2.position(byteBuffer2.limit());
                    int i16 = (int) jDecompressDirectByteBufferFastDict;
                    byteBuffer.position(byteBuffer.position() + i16);
                    return i16;
                }
                throw new RuntimeException(getErrorName(jDecompressDirectByteBufferFastDict));
            }
            throw new IllegalArgumentException("dstBuff must be a direct buffer");
        }
        throw new IllegalArgumentException("srcBuff must be a direct buffer");
    }

    public static int compress(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ZstdDictCompress zstdDictCompress) {
        if (byteBuffer2.isDirect()) {
            if (byteBuffer.isDirect()) {
                long jCompressDirectByteBufferFastDict = compressDirectByteBufferFastDict(byteBuffer, byteBuffer.position(), byteBuffer.limit() - byteBuffer.position(), byteBuffer2, byteBuffer2.position(), byteBuffer2.limit() - byteBuffer2.position(), zstdDictCompress);
                if (!isError(jCompressDirectByteBufferFastDict)) {
                    byteBuffer2.position(byteBuffer2.limit());
                    int i16 = (int) jCompressDirectByteBufferFastDict;
                    byteBuffer.limit(i16);
                    return i16;
                }
                throw new RuntimeException(getErrorName(jCompressDirectByteBufferFastDict));
            }
            throw new IllegalArgumentException("dstBuf must be a direct buffer");
        }
        throw new IllegalArgumentException("srcBuf must be a direct buffer");
    }

    public static ByteBuffer decompress(ByteBuffer byteBuffer, ZstdDictDecompress zstdDictDecompress, int i16) {
        if (byteBuffer.isDirect()) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i16);
            long jDecompressDirectByteBufferFastDict = decompressDirectByteBufferFastDict(byteBufferAllocateDirect, 0, i16, byteBuffer, byteBuffer.position(), byteBuffer.limit(), zstdDictDecompress);
            if (!isError(jDecompressDirectByteBufferFastDict)) {
                byteBuffer.position(byteBuffer.limit());
                return byteBufferAllocateDirect;
            }
            throw new RuntimeException(getErrorName(jDecompressDirectByteBufferFastDict));
        }
        throw new IllegalArgumentException("srcBuff must be a direct buffer");
    }

    public static ByteBuffer compress(ByteBuffer byteBuffer, ZstdDictCompress zstdDictCompress) {
        if (byteBuffer.isDirect()) {
            long jCompressBound = compressBound(byteBuffer.limit() - byteBuffer.position());
            if (jCompressBound <= 2147483647L) {
                int i16 = (int) jCompressBound;
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i16);
                long jCompressDirectByteBufferFastDict = compressDirectByteBufferFastDict(byteBufferAllocateDirect, 0, i16, byteBuffer, byteBuffer.position(), byteBuffer.limit() - byteBuffer.position(), zstdDictCompress);
                if (!isError(jCompressDirectByteBufferFastDict)) {
                    byteBuffer.position(byteBuffer.limit());
                    byteBufferAllocateDirect.limit((int) jCompressDirectByteBufferFastDict);
                    return byteBufferAllocateDirect;
                }
                throw new RuntimeException(getErrorName(jCompressDirectByteBufferFastDict));
            }
            throw new RuntimeException("Max output size is greater than MAX_INT");
        }
        throw new IllegalArgumentException("srcBuf must be a direct buffer");
    }
}
