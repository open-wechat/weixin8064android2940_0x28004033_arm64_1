package r54;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class f implements ViewTreeObserver.OnDrawListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f342516a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f342517b;

    public f(ImageView imageView, k kVar) {
        this.f342516a = imageView;
        this.f342517b = kVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public void onDraw() {
        Bitmap bitmap;
        StringBuilder sb6 = new StringBuilder("handleThirdThumb: layoutThirdThumb addOnDrawListener ");
        ImageView imageView = this.f342516a;
        sb6.append(imageView.getDrawable());
        m2.j("MicroMsg.TextStatus.BaseMiniStatusLoadLogic", sb6.toString(), null);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            k kVar = this.f342517b;
            kVar.getClass();
            if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                kotlin.jvm.internal.o.f(bitmap, "getBitmap(...)");
            } else {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                ArrayList arrayList = new ArrayList();
                arrayList.add(config);
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(intrinsicHeight));
                arrayList.add(Integer.valueOf(intrinsicWidth));
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/logic/BaseMiniStatusLoadLogic", "drawableToBitmap", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/textstatus/logic/BaseMiniStatusLoadLogic", "drawableToBitmap", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawable.draw(canvas);
                bitmap = bitmapCreateBitmap;
            }
            qa0.t tVar = (qa0.t) bv4.n0.c(qa0.t.class);
            StringBuilder sb7 = new StringBuilder();
            sb7.append(kVar.f342539g);
            sb7.append('_');
            b64.f fVar = kVar.H;
            kotlin.jvm.internal.o.d(fVar);
            sb7.append(fVar.field_StatusID);
            ((s74.m0) tVar).Na(sb7.toString(), null, bitmap, new e(kVar));
        }
    }
}
