package f74;

import android.graphics.Bitmap;
import gf5.mc0;
import gf5.oc0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import urgen.ur_0025.UR_87ED;

/* loaded from: classes9.dex */
public final class r3 {

    /* renamed from: a, reason: collision with root package name */
    public static final r3 f226935a = new r3();

    /* renamed from: b, reason: collision with root package name */
    public static final b94.d5 f226936b;

    static {
        bv4.n0.c(y20.i.class);
        int i16 = b94.f5.f13461d;
        b94.d5 d5Var = (b94.d5) UR_87ED.UR_1332();
        kotlin.jvm.internal.o.d(d5Var);
        f226936b = d5Var;
    }

    public static final Bitmap a(r3 r3Var, byte[] bArr, oc0 oc0Var) {
        r3Var.getClass();
        int length = bArr.length;
        int i16 = oc0Var.f243008d;
        int i17 = oc0Var.f243009e;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i16));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/ting/TingBlurImage", "byteArray2Bitmap", "([BLcom/tencent/wechat/aff/proto/TingRGBAImageInfo;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/ting/TingBlurImage", "byteArray2Bitmap", "([BLcom/tencent/wechat/aff/proto/TingRGBAImageInfo;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
        bitmapCreateBitmap.getWidth();
        bitmapCreateBitmap.getHeight();
        Bitmap.Config config2 = bitmapCreateBitmap.getConfig();
        kotlin.jvm.internal.o.d(config2);
        config2.name();
        bitmapCreateBitmap.isPremultiplied();
        return bitmapCreateBitmap;
    }

    public static final int b(r3 r3Var, mc0 mc0Var) {
        r3Var.getClass();
        return ((((int) ((mc0Var.f242303g * 255.0f) + 0.5f)) & 255) << 24) | ((((int) ((mc0Var.f242300d * 255.0f) + 0.5f)) & 255) << 16) | ((((int) ((mc0Var.f242301e * 255.0f) + 0.5f)) & 255) << 8) | (((int) ((mc0Var.f242302f * 255.0f) + 0.5f)) & 255);
    }

    public final oh5.l c(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TingBlurImage", "bitmap2ByteArray in bitmap is null", null);
            return null;
        }
        Bitmap.Config config = bitmap.getConfig();
        if (config != Bitmap.Config.ARGB_8888) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TingBlurImage", "bitmap2ByteArray bitmap config invalid: %s", config);
            return null;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(byteBufferAllocateDirect);
        byte[] bArrArray = byteBufferAllocateDirect.array();
        int iArrayOffset = byteBufferAllocateDirect.arrayOffset();
        if (iArrayOffset > 0) {
            kotlin.jvm.internal.o.d(bArrArray);
            bArrArray = ph5.z.j0(bArrArray, ji5.p.l(iArrayOffset, bArrArray.length));
        }
        oc0 oc0Var = new oc0();
        oc0Var.f243008d = bitmap.getWidth();
        boolean[] zArr = oc0Var.f243011g;
        zArr[1] = true;
        oc0Var.f243009e = bitmap.getHeight();
        zArr[2] = true;
        oc0Var.f243010f = 4;
        zArr[3] = true;
        return new oh5.l(bArrArray, oc0Var);
    }
}
