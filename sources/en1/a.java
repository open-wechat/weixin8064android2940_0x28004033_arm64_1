package en1;

import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageReader;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class a implements ImageReader.OnImageAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f222183d;

    public a(b bVar) {
        this.f222183d = bVar;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        Image imageAcquireLatestImage = imageReader.acquireLatestImage();
        if (imageAcquireLatestImage != null) {
            Image.Plane[] planes = imageAcquireLatestImage.getPlanes();
            o.d(planes);
            if (!(planes.length == 0)) {
                ByteBuffer buffer = planes[0].getBuffer();
                int pixelStride = planes[0].getPixelStride();
                int rowStride = planes[0].getRowStride();
                b bVar = this.f222183d;
                int i16 = rowStride - (bVar.f222184a * pixelStride);
                synchronized (bVar.f222189f) {
                    try {
                        if (bVar.f222190g == null) {
                            m2.j("MicroMsg.ScreenCastImageReader", "image reader render ", null);
                            int i17 = bVar.f222184a + (i16 / pixelStride);
                            int i18 = bVar.f222185b;
                            Bitmap.Config config = Bitmap.Config.ARGB_8888;
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(config);
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList.add(Integer.valueOf(i18));
                            arrayList.add(Integer.valueOf(i17));
                            Object obj = new Object();
                            Collections.reverse(arrayList);
                            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/cast/render/ScreenCastImageReader$initScreenCastImageReader$1", "onImageAvailable", "(Landroid/media/ImageReader;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/cast/render/ScreenCastImageReader$initScreenCastImageReader$1", "onImageAvailable", "(Landroid/media/ImageReader;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                            bVar.f222190g = bitmapCreateBitmap;
                        }
                        Bitmap bitmap = bVar.f222190g;
                        if (bitmap != null) {
                            bitmap.copyPixelsFromBuffer(buffer);
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            }
            imageAcquireLatestImage.close();
        }
    }
}
