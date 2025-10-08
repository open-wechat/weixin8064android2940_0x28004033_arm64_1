package mw3;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x;
import java.io.IOException;
import je0.c;
import kk3.h;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a */
    public static final a f307398a = new a();

    public static String a(a aVar, Bitmap bitmap, String str, int i16, Object obj) throws IOException {
        SnsMethodCalculate.markStartTimeMs("saveCoverBitmap$default", "com.tencent.mm.plugin.sns.cover.edit.util.SnsCoverCropUtil");
        String strD = (i16 & 2) != 0 ? null : str;
        aVar.getClass();
        SnsMethodCalculate.markStartTimeMs("saveCoverBitmap", "com.tencent.mm.plugin.sns.cover.edit.util.SnsCoverCropUtil");
        o.g(bitmap, "bitmap");
        if (strD == null) {
            strD = h.d(h.f290933a, "sns_cover", null, 2, null);
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > height) {
            je0.a aVar2 = new je0.a();
            ThreadLocal threadLocal = c.f279565a;
            aVar2.c(Boolean.FALSE);
            aVar2.c(null);
            aVar2.c(Integer.valueOf(height));
            aVar2.c(Integer.valueOf(height));
            aVar2.c(0);
            aVar2.c(Integer.valueOf((width - height) / 2));
            aVar2.c(bitmap);
            Object obj2 = new Object();
            ie0.a.d(obj2, aVar2.b(), "com/tencent/mm/plugin/sns/cover/edit/util/SnsCoverCropUtil", "saveCoverBitmap", "(Landroid/graphics/Bitmap;Ljava/lang/String;)Ljava/lang/String;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar2.a(0), ((Integer) aVar2.a(1)).intValue(), ((Integer) aVar2.a(2)).intValue(), ((Integer) aVar2.a(3)).intValue(), ((Integer) aVar2.a(4)).intValue(), (Matrix) aVar2.a(5), ((Boolean) aVar2.a(6)).booleanValue());
            ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/sns/cover/edit/util/SnsCoverCropUtil", "saveCoverBitmap", "(Landroid/graphics/Bitmap;Ljava/lang/String;)Ljava/lang/String;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            o.f(bitmapCreateBitmap, "createBitmap(...)");
            x.z0(bitmapCreateBitmap, 100, Bitmap.CompressFormat.JPEG, strD, true);
        } else if (height > width) {
            je0.a aVar3 = new je0.a();
            ThreadLocal threadLocal2 = c.f279565a;
            aVar3.c(Boolean.FALSE);
            aVar3.c(null);
            aVar3.c(Integer.valueOf(width));
            aVar3.c(Integer.valueOf(width));
            aVar3.c(Integer.valueOf((height - width) / 2));
            aVar3.c(0);
            aVar3.c(bitmap);
            Object obj3 = new Object();
            ie0.a.d(obj3, aVar3.b(), "com/tencent/mm/plugin/sns/cover/edit/util/SnsCoverCropUtil", "saveCoverBitmap", "(Landroid/graphics/Bitmap;Ljava/lang/String;)Ljava/lang/String;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap((Bitmap) aVar3.a(0), ((Integer) aVar3.a(1)).intValue(), ((Integer) aVar3.a(2)).intValue(), ((Integer) aVar3.a(3)).intValue(), ((Integer) aVar3.a(4)).intValue(), (Matrix) aVar3.a(5), ((Boolean) aVar3.a(6)).booleanValue());
            ie0.a.e(obj3, bitmapCreateBitmap2, "com/tencent/mm/plugin/sns/cover/edit/util/SnsCoverCropUtil", "saveCoverBitmap", "(Landroid/graphics/Bitmap;Ljava/lang/String;)Ljava/lang/String;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            o.f(bitmapCreateBitmap2, "createBitmap(...)");
            x.z0(bitmapCreateBitmap2, 100, Bitmap.CompressFormat.JPEG, strD, true);
        } else {
            x.z0(bitmap, 100, Bitmap.CompressFormat.JPEG, strD, true);
        }
        SnsMethodCalculate.markEndTimeMs("saveCoverBitmap", "com.tencent.mm.plugin.sns.cover.edit.util.SnsCoverCropUtil");
        SnsMethodCalculate.markEndTimeMs("saveCoverBitmap$default", "com.tencent.mm.plugin.sns.cover.edit.util.SnsCoverCropUtil");
        return strD;
    }
}
