package v61;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import ph5.x0;

/* loaded from: classes6.dex */
public final class u {

    /* renamed from: a */
    public static final u f379284a = new u();

    public final ByteBuffer a(Bitmap bitmap, boolean z16) {
        kotlin.jvm.internal.o.g(bitmap, "<this>");
        int byteCount = bitmap.getByteCount() / 4;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
        byteBufferAllocate.position(0);
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        byteBufferAllocate.position(0);
        int i16 = byteCount * 3;
        byte[] bArr = new byte[i16];
        x0 it = ji5.p.l(0, byteCount).iterator();
        while (((ji5.j) it).f280347f) {
            int iB = it.b();
            int i17 = iB * 3;
            int i18 = iB * 4;
            bArr[i17] = byteBufferAllocate.get(i18 + 0);
            bArr[i17 + 1] = byteBufferAllocate.get(i18 + 1);
            bArr[i17 + 2] = byteBufferAllocate.get(i18 + 2);
        }
        if (!z16) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.order(ByteOrder.nativeOrder());
            byteBufferWrap.position(0);
            return byteBufferWrap;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i16);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        byteBufferAllocateDirect.position(0);
        byteBufferAllocateDirect.put(bArr);
        byteBufferAllocateDirect.position(0);
        return byteBufferAllocateDirect;
    }
}
