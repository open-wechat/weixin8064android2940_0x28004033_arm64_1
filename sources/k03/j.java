package k03;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes13.dex */
public class j implements t63.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f285406a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.lite.api.g f285407b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f285408c;

    public j(b bVar, Map map, com.tencent.mm.plugin.lite.api.g gVar) {
        this.f285408c = bVar;
        this.f285406a = map;
        this.f285407b = gVar;
    }

    @Override // t63.i
    public void a() {
        this.f285406a.put("error", "take photo error");
        this.f285408c.f285378r = 1;
    }

    @Override // t63.i
    public void b(Bitmap bitmap) {
        Bitmap bitmap2 = bitmap;
        Map map = this.f285406a;
        b bVar = this.f285408c;
        if (bitmap2 != null) {
            if ("front".equals(bVar.f285364d) && !bVar.f285383w) {
                bVar.getClass();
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
                ie0.a.d(obj, aVar.b(), "com/tencent/mm/plugin/lite/media/camera/LiteAppCameraManager", "mirrorBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/lite/media/camera/LiteAppCameraManager", "mirrorBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                bitmap.recycle();
                bitmap2 = bitmapCreateBitmap;
            }
            boolean zC = bVar.c(bitmap2, bVar.f285372l);
            com.tencent.mm.plugin.lite.api.g gVar = this.f285407b;
            if (zC) {
                map.put("tempImagePath", bVar.f285372l);
                gVar.d(map);
                m2.j("MicroMsg.LiteAppCameraManager", "tempImagePath:%s", bVar.f285372l);
            } else {
                map.put("error", "camera save photo fail");
                gVar.d(map);
            }
        } else {
            map.put("error", "camera get photo bitmap is null");
        }
        bVar.f285379s = false;
        bVar.f285378r = 1;
    }
}
