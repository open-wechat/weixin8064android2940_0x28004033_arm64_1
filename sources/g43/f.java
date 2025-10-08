package g43;

import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.x8;
import rj.k;

/* loaded from: classes3.dex */
public abstract class f {
    public static void a(ImageView imageView, String str, int i16) {
        if (imageView == null) {
            return;
        }
        String str2 = null;
        imageView.setImageBitmap(null);
        if (x8.K0(str)) {
            if (i16 != 0) {
                imageView.setImageResource(i16);
                return;
            }
            return;
        }
        wu0.f fVar = new wu0.f();
        if (!x8.K0(str)) {
            str2 = String.format("%s/%s", vj0.b.D() + "wallet/mall", k.g(str.getBytes()));
        }
        fVar.f417286g = str2;
        fVar.f417281b = true;
        fVar.f417298s = true;
        fVar.f417299t = false;
        if (i16 != 0) {
            fVar.f417294o = i16;
        }
        vu0.a.b().h(str, imageView, fVar.a());
    }
}
