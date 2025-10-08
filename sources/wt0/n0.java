package wt0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class n0 implements r {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // wt0.r
    public Bitmap c(Bitmap bitmap) {
        Bitmap bitmapCreateBitmap;
        if (bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            return bitmap;
        }
        y3.i iVar = new y3.i(a3.f181964e, bitmap);
        iVar.b(true);
        if (iVar instanceof BitmapDrawable) {
            bitmapCreateBitmap = ((BitmapDrawable) iVar).getBitmap();
        } else {
            int intrinsicWidth = iVar.getIntrinsicWidth();
            int intrinsicHeight = iVar.getIntrinsicHeight();
            if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                bitmapCreateBitmap = null;
            } else {
                try {
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(config);
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(intrinsicHeight));
                    arrayList.add(Integer.valueOf(intrinsicWidth));
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/modelappbrand/image/RoundedBitmapTransformation", "drawableToBitmap", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                    bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                    ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/modelappbrand/image/RoundedBitmapTransformation", "drawableToBitmap", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    iVar.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                    iVar.draw(canvas);
                } catch (OutOfMemoryError unused) {
                }
            }
        }
        if (bitmapCreateBitmap != bitmap) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    @Override // wt0.i0
    public String key() {
        return "RoundedBitmap";
    }
}
