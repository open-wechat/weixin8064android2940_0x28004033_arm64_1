package p41;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView;

/* loaded from: classes8.dex */
public class n implements t63.i {

    /* renamed from: a */
    public final /* synthetic */ boolean f324166a;

    /* renamed from: b */
    public final /* synthetic */ s f324167b;

    public n(s sVar, boolean z16) {
        this.f324167b = sVar;
        this.f324166a = z16;
    }

    @Override // t63.i
    public void a() {
        AppBrandCameraView.a(this.f324167b.f324187a, -1, null, "take picture error");
    }

    @Override // t63.i
    public void b(Bitmap bitmap) {
        Bitmap bitmap2 = bitmap;
        s sVar = this.f324167b;
        if (bitmap2 == null) {
            AppBrandCameraView.a(sVar.f324187a, -1, null, "bitmap is null");
            return;
        }
        if ("front".equals(sVar.f324187a.f75656m) && !this.f324166a) {
            sVar.getClass();
            Matrix matrix = new Matrix();
            matrix.postScale(-1.0f, 1.0f);
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            je0.a aVar = new je0.a();
            ThreadLocal threadLocal = je0.c.f279565a;
            aVar.c(Boolean.TRUE);
            aVar.c(matrix);
            aVar.c(Integer.valueOf(height));
            aVar.c(Integer.valueOf(width));
            aVar.c(0);
            aVar.c(0);
            aVar.c(bitmap2);
            Object obj = new Object();
            ie0.a.d(obj, aVar.b(), "com/tencent/mm/plugin/appbrand/jsapi/camera/AppBrandCameraView$NormalCameraMode", "mirrorBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/appbrand/jsapi/camera/AppBrandCameraView$NormalCameraMode", "mirrorBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            bitmap.recycle();
            bitmap2 = bitmapCreateBitmap;
        }
        if (!sVar.f(bitmap2, sVar.f324187a.I)) {
            AppBrandCameraView.a(sVar.f324187a, -1, null, "save fail");
        } else {
            AppBrandCameraView appBrandCameraView = sVar.f324187a;
            AppBrandCameraView.a(appBrandCameraView, 0, sVar.g(appBrandCameraView.f75651e, appBrandCameraView.I), "");
        }
    }
}
