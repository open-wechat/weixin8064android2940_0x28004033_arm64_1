package lc5;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.iam_scan.j;
import com.tencent.wechat.aff.iam_scan.k;
import gc5.k0;
import gc5.x;
import java.nio.ByteBuffer;
import oh5.n;

/* loaded from: classes9.dex */
public abstract class h {

    /* renamed from: a */
    public static final boolean f297479a;

    static {
        boolean z16 = ((x) ((n) k0.f237391b).getValue()) == x.f237459d;
        f297479a = z16;
        m2.j("MicroMsg.WxQBarUtil", "WxQBarUtil.init enableCrossPlatform: %s", Boolean.valueOf(z16));
    }

    public static int a(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i16, int i17) {
        if (byteBuffer == null || byteBuffer2 == null) {
            return -1;
        }
        return com.tencent.wechat.aff.iam_scan.c.f202782b.i(byteBuffer2, byteBuffer, i16, i17);
    }

    public static void b(com.tencent.wechat.aff.iam_scan.f fVar, Bitmap bitmap) {
        if (bitmap != null) {
            j jVar = new j();
            jVar.f202871d = bitmap.getWidth();
            jVar.f202872e = bitmap.getHeight();
            fVar.f202819d.add(jVar);
        }
    }

    public static ByteBuffer c(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
        byteBufferAllocateDirect.put(bArr);
        return byteBufferAllocateDirect;
    }

    public static ByteBuffer d(Bitmap bitmap) {
        try {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bitmap.getByteCount());
            bitmap.copyPixelsToBuffer(byteBufferAllocateDirect);
            return byteBufferAllocateDirect;
        } catch (Throwable th6) {
            m2.n("MicroMsg.WxQBarUtil", th6, "buildByteBufferFromBitmap exception", new Object[0]);
            return null;
        }
    }

    public static int e(ByteBuffer byteBuffer, int[] iArr, String str, int i16, int i17, String str2, int i18) {
        if (!f297479a) {
            return -1;
        }
        k kVarA = com.tencent.wechat.aff.iam_scan.c.f202782b.a(str, i16, i17, str2, i18, byteBuffer);
        if (kVarA == null) {
            m2.e("MicroMsg.WxQBarUtil", "encode failed, result null", null);
            return -1;
        }
        m2.j("MicroMsg.WxQBarUtil", "encode result: %d, size: %d, %d", Integer.valueOf(kVarA.f202874d), Integer.valueOf(kVarA.f202875e), Integer.valueOf(kVarA.f202876f));
        if (iArr != null && iArr.length >= 2) {
            iArr[0] = kVarA.f202875e;
            iArr[1] = kVarA.f202876f;
        }
        return kVarA.f202874d;
    }

    public static byte[] f(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        if (byteBuffer.remaining() <= 0) {
            m2.e("MicroMsg.WxQBarUtil", "getDataFromByteBuffer remaining 0", null);
            return null;
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return bArr;
    }
}
