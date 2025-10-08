package ko1;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.compatible.util.Exif;

/* loaded from: classes3.dex */
public final class a4 implements xu0.h {
    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        int orientationInDegree = Exif.fromFile(str).getOrientationInDegree();
        kotlin.jvm.internal.o.d(bVar);
        Bitmap bitmap = bVar.f439715d;
        if (orientationInDegree <= 0) {
            kotlin.jvm.internal.o.d(bitmap);
            return bitmap;
        }
        Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmap, orientationInDegree);
        kotlin.jvm.internal.o.f(bitmapS0, "rotate(...)");
        return bitmapS0;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}
