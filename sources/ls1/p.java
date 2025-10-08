package ls1;

import android.util.Pair;
import io.flutter.embedding.android.KeyboardMap;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes11.dex */
public abstract class p {
    public static void a(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    public static Pair b(RandomAccessFile randomAccessFile, int i16) throws IOException {
        int i17;
        if (i16 < 0 || i16 > 65535) {
            throw new IllegalArgumentException("maxCommentSize: " + i16);
        }
        long length = randomAccessFile.length();
        if (length < 22) {
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(((int) Math.min(i16, length - 22)) + 22);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        long jCapacity = length - byteBufferAllocate.capacity();
        randomAccessFile.seek(jCapacity);
        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
        a(byteBufferAllocate);
        int iCapacity = byteBufferAllocate.capacity();
        if (iCapacity < 22) {
            i17 = -1;
        } else {
            int i18 = iCapacity - 22;
            int iMin = Math.min(i18, 65535);
            for (int i19 = 0; i19 < iMin; i19++) {
                i17 = i18 - i19;
                if (byteBufferAllocate.getInt(i17) == 101010256 && (byteBufferAllocate.getShort(i17 + 20) & 65535) == i19) {
                    break;
                }
            }
            i17 = -1;
        }
        if (i17 == -1) {
            return null;
        }
        byteBufferAllocate.position(i17);
        ByteBuffer byteBufferSlice = byteBufferAllocate.slice();
        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
        return Pair.create(byteBufferSlice, Long.valueOf(jCapacity + i17));
    }

    public static final boolean c(RandomAccessFile randomAccessFile, long j16) throws IOException {
        long j17 = j16 - 20;
        if (j17 < 0) {
            return false;
        }
        randomAccessFile.seek(j17);
        return randomAccessFile.readInt() == 1347094023;
    }

    public static void d(ByteBuffer byteBuffer, long j16) {
        a(byteBuffer);
        int iPosition = byteBuffer.position() + 16;
        if (j16 >= 0 && j16 <= KeyboardMap.kValueMask) {
            byteBuffer.putInt(byteBuffer.position() + iPosition, (int) j16);
        } else {
            throw new IllegalArgumentException("uint32 value of out range: " + j16);
        }
    }
}
