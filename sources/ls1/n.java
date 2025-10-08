package ls1;

import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class n {
    public static Map a(ByteBuffer byteBuffer) throws d {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
        ByteBuffer byteBufferF = e.f(byteBuffer, 8, byteBuffer.capacity() - 24);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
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
            int i18 = byteBufferF.getInt();
            linkedHashMap.put(Integer.valueOf(i18), e.c(byteBufferF, i17 - 4));
            if (i18 == 1896449818) {
                m2.j("MicroMsg.Channel.V2SchemeUtil", "find V2 signature block Id : 1896449818", null);
            }
            byteBufferF.position(iPosition);
        }
        if (!linkedHashMap.isEmpty()) {
            return linkedHashMap;
        }
        throw new d("not have Id-Value Pair in APK Signing Block entry #" + i16);
    }

    public static ByteBuffer b(r6 r6Var) throws IOException {
        RandomAccessFile randomAccessFile = null;
        if (r6Var == null || !r6Var.m() || !r6Var.x()) {
            return null;
        }
        try {
            RandomAccessFile randomAccessFileC = w6.C(r6Var.t(), false);
            Pair pairE = e.e(randomAccessFileC);
            ByteBuffer byteBuffer = (ByteBuffer) pairE.first;
            long jLongValue = ((Long) pairE.second).longValue();
            if (p.c(randomAccessFileC, jLongValue)) {
                throw new d("ZIP64 APK not supported");
            }
            ByteBuffer byteBuffer2 = (ByteBuffer) e.a(randomAccessFileC, e.d(byteBuffer, jLongValue)).first;
            randomAccessFileC.close();
            return byteBuffer2;
        } catch (Throwable th6) {
            if (0 != 0) {
                randomAccessFile.close();
            }
            throw th6;
        }
    }
}
