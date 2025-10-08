package ls1;

import android.util.Pair;
import io.flutter.embedding.android.KeyboardMap;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes11.dex */
public abstract class e {
    public static Pair a(RandomAccessFile randomAccessFile, long j16) throws d, IOException {
        if (j16 < 32) {
            throw new d("APK too small for APK Signing Block. ZIP Central Directory offset: " + j16);
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferAllocate.order(byteOrder);
        randomAccessFile.seek(j16 - byteBufferAllocate.capacity());
        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
        if (byteBufferAllocate.getLong(8) != 2334950737559900225L || byteBufferAllocate.getLong(16) != 3617552046287187010L) {
            throw new d("No APK Signing Block before ZIP Central Directory");
        }
        long j17 = byteBufferAllocate.getLong(0);
        if (j17 < byteBufferAllocate.capacity() || j17 > 2147483639) {
            throw new d("APK Signing Block size out of range: " + j17);
        }
        int i16 = (int) (8 + j17);
        long j18 = j16 - i16;
        if (j18 < 0) {
            throw new d("APK Signing Block offset out of range: " + j18);
        }
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i16);
        byteBufferAllocate2.order(byteOrder);
        randomAccessFile.seek(j18);
        randomAccessFile.readFully(byteBufferAllocate2.array(), byteBufferAllocate2.arrayOffset(), byteBufferAllocate2.capacity());
        long j19 = byteBufferAllocate2.getLong(0);
        if (j19 == j17) {
            return Pair.create(byteBufferAllocate2, Long.valueOf(j18));
        }
        throw new d("APK Signing Block sizes in header and footer do not match: " + j19 + " vs " + j17);
    }

    public static c b(RandomAccessFile randomAccessFile) throws d, IOException {
        Pair pairE = e(randomAccessFile);
        ByteBuffer byteBuffer = (ByteBuffer) pairE.first;
        long jLongValue = ((Long) pairE.second).longValue();
        if (p.c(randomAccessFile, jLongValue)) {
            throw new d("ZIP64 APK not supported");
        }
        long jD = d(byteBuffer, jLongValue);
        Pair pairA = a(randomAccessFile, jD);
        ByteBuffer byteBuffer2 = (ByteBuffer) pairA.first;
        long jLongValue2 = ((Long) pairA.second).longValue();
        if (byteBuffer2.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
        ByteBuffer byteBufferF = f(byteBuffer2, 8, byteBuffer2.capacity() - 24);
        int i16 = 0;
        while (byteBufferF.hasRemaining()) {
            i16++;
            if (byteBufferF.remaining() < 8) {
                throw new d("Insufficient data to read size of APK Signing Block entry #" + i16);
            }
            long j16 = byteBufferF.getLong();
            if (j16 < 4 || j16 > 2147483647L) {
                throw new d("APK Signing Block entry #" + i16 + " size out of range: " + j16);
            }
            int i17 = (int) j16;
            int iPosition = byteBufferF.position() + i17;
            if (i17 > byteBufferF.remaining()) {
                throw new d("APK Signing Block entry #" + i16 + " size out of range: " + i17 + ", available: " + byteBufferF.remaining());
            }
            if (byteBufferF.getInt() == 1896449818) {
                return new c(c(byteBufferF, i17 - 4), jLongValue2, jD, jLongValue, byteBuffer, null);
            }
            byteBufferF.position(iPosition);
        }
        throw new d("No APK Signature Scheme v2 block in APK Signing Block");
    }

    public static ByteBuffer c(ByteBuffer byteBuffer, int i16) {
        if (i16 < 0) {
            throw new IllegalArgumentException("size: " + i16);
        }
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        int i17 = i16 + iPosition;
        if (i17 < iPosition || i17 > iLimit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i17);
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.order(byteBuffer.order());
            byteBuffer.position(i17);
            return byteBufferSlice;
        } finally {
            byteBuffer.limit(iLimit);
        }
    }

    public static long d(ByteBuffer byteBuffer, long j16) throws d {
        p.a(byteBuffer);
        long j17 = byteBuffer.getInt(byteBuffer.position() + 16) & KeyboardMap.kValueMask;
        if (j17 < j16) {
            p.a(byteBuffer);
            if ((KeyboardMap.kValueMask & byteBuffer.getInt(byteBuffer.position() + 12)) + j17 == j16) {
                return j17;
            }
            throw new d("ZIP Central Directory is not immediately followed by End of Central Directory");
        }
        throw new d("ZIP Central Directory offset out of range: " + j17 + ". ZIP End of Central Directory offset: " + j16);
    }

    public static Pair e(RandomAccessFile randomAccessFile) throws d, IOException {
        Pair pairB;
        if (randomAccessFile.length() < 22) {
            pairB = null;
        } else {
            Pair pairB2 = p.b(randomAccessFile, 0);
            pairB = pairB2 != null ? pairB2 : p.b(randomAccessFile, 65535);
        }
        if (pairB != null) {
            return pairB;
        }
        throw new d("Not an APK file: ZIP End of Central Directory record not found");
    }

    public static ByteBuffer f(ByteBuffer byteBuffer, int i16, int i17) {
        if (i16 < 0) {
            throw new IllegalArgumentException("start: " + i16);
        }
        if (i17 < i16) {
            throw new IllegalArgumentException("end < start: " + i17 + " < " + i16);
        }
        int iCapacity = byteBuffer.capacity();
        if (i17 > byteBuffer.capacity()) {
            throw new IllegalArgumentException("end > capacity: " + i17 + " > " + iCapacity);
        }
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        try {
            byteBuffer.position(0);
            byteBuffer.limit(i17);
            byteBuffer.position(i16);
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.order(byteBuffer.order());
            return byteBufferSlice;
        } finally {
            byteBuffer.position(0);
            byteBuffer.limit(iLimit);
            byteBuffer.position(iPosition);
        }
    }
}
