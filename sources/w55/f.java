package w55;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final float f389073a;

    /* renamed from: b, reason: collision with root package name */
    public final float f389074b;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f389075c;

    public f(float f16, float f17, Rect rect, int i16, kotlin.jvm.internal.i iVar) {
        f16 = (i16 & 1) != 0 ? 1.0f : f16;
        f17 = (i16 & 2) != 0 ? 1.0f : f17;
        rect = (i16 & 4) != 0 ? null : rect;
        this.f389073a = f16;
        this.f389074b = f17;
        this.f389075c = rect;
    }

    public final Bitmap a(Bitmap bitmap) {
        Bitmap bitmap2 = bitmap;
        Rect rect = this.f389075c;
        if (rect != null && bitmap2 != null && (bitmap.getWidth() != rect.width() || bitmap.getHeight() != rect.height())) {
            int iWidth = rect.width();
            int iHeight = rect.height();
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iHeight));
            arrayList.add(Integer.valueOf(iWidth));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/utils/FinalBitmapGenerateInterceptor", "onInterceptOutputRect", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/utils/FinalBitmapGenerateInterceptor", "onInterceptOutputRect", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            new Canvas(bitmapCreateBitmap).drawBitmap(bitmap2, (bitmapCreateBitmap.getWidth() - bitmap.getWidth()) / 2, (bitmapCreateBitmap.getHeight() - bitmap.getHeight()) / 2, (Paint) null);
            m2.j("MicroMsg.FinalBitmapGenerateInterceptor", "onInterceptGenerateBitmap: outputRect w:[" + rect.width() + ",h:" + rect.height() + "], newResult [w:" + bitmapCreateBitmap.getWidth() + ",h:" + bitmapCreateBitmap.getHeight() + "], src [w:" + bitmap.getWidth() + ",h:" + bitmap.getHeight() + ']', null);
            bitmap.recycle();
            bitmap2 = bitmapCreateBitmap;
        }
        float f16 = this.f389073a;
        boolean z16 = f16 == 1.0f;
        float f17 = this.f389074b;
        if (z16) {
            if (f17 == 1.0f) {
                return bitmap2;
            }
        }
        Matrix matrix = new Matrix();
        matrix.postScale(f16, f17);
        if (bitmap2 == null) {
            return bitmap2;
        }
        int width = bitmap2.getWidth();
        int height = bitmap2.getHeight();
        je0.a aVar = new je0.a();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        aVar.c(Boolean.TRUE);
        aVar.c(matrix);
        aVar.c(Integer.valueOf(height));
        aVar.c(Integer.valueOf(width));
        aVar.c(0);
        aVar.c(0);
        aVar.c(bitmap2);
        Object obj2 = new Object();
        ie0.a.d(obj2, aVar.b(), "com/tencent/mm/utils/FinalBitmapGenerateInterceptor", "onInterceptScale", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
        ie0.a.e(obj2, bitmapCreateBitmap2, "com/tencent/mm/utils/FinalBitmapGenerateInterceptor", "onInterceptScale", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        m2.j("MicroMsg.FinalBitmapGenerateInterceptor", "onInterceptGenerateBitmap: finalScaleX=" + f16 + ", finalScaleY=" + f17 + ", newResult=[w:" + bitmapCreateBitmap2.getWidth() + ",h:" + bitmapCreateBitmap2.getHeight() + "], src=[w:" + bitmap2.getWidth() + ",h:" + bitmap2.getHeight() + ']', null);
        bitmap2.recycle();
        return bitmapCreateBitmap2;
    }
}
