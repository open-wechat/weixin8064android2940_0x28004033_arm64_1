package bl4;

import android.graphics.Bitmap;
import android.graphics.Point;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.util.Iterator;
import ph5.x0;

/* loaded from: classes4.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public cl4.b f16971a;

    public final oh5.l a(Bitmap bitmap) {
        try {
            System.currentTimeMillis();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
            bitmap.copyPixelsToBuffer(byteBufferAllocate);
            byte[] bArrArray = byteBufferAllocate.array();
            int length = bArrArray.length / 4;
            int i16 = length * 3;
            byte[] bArr = new byte[i16];
            Iterator it = ji5.p.l(0, length).iterator();
            while (it.hasNext()) {
                int iB = ((x0) it).b();
                int i17 = iB * 3;
                int i18 = iB * 4;
                bArr[i17] = bArrArray[i18];
                bArr[i17 + 1] = bArrArray[i18 + 1];
                bArr[i17 + 2] = bArrArray[i18 + 2];
            }
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i16);
            byteBufferAllocateDirect.put(bArr);
            System.currentTimeMillis();
            return new oh5.l(byteBufferAllocateDirect, new Point(bitmap.getWidth(), bitmap.getHeight()));
        } catch (Throwable th6) {
            m2.n("MicroMsg.ScanCodeOcrInstance", th6, "getImageBufferDataByBitmap exception", new Object[0]);
            return null;
        }
    }
}
