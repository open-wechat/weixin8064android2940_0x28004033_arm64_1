package sm1;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes4.dex */
public abstract class e {
    public static final Drawable a(int i16) {
        Context context = a3.f181960a;
        ColorDrawable colorDrawable = new ColorDrawable(i16);
        ColorDrawable colorDrawable2 = new ColorDrawable(is4.a.d(context, R.color.UN_BW_0_Alpha_0_1));
        int i17 = i16 & 16777215;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{(-16777216) | i17, i17 | 436207616});
        gradientDrawable.setGradientType(0);
        return new LayerDrawable(new Drawable[]{colorDrawable, gradientDrawable, colorDrawable2});
    }

    public static final void b(ImageView imageView, String str, int i16, int i17) throws NoSuchAlgorithmException {
        if (str == null || imageView == null) {
            return;
        }
        c cVar = new c(str, imageView);
        ij0.f fVar = new ij0.f();
        String strM = gm1.q.m(str);
        kotlin.jvm.internal.o.f(strM, "getPictureStoragePath(...)");
        fVar.f270469c = strM;
        fVar.f270468b = true;
        fVar.f270477k = false;
        fVar.f270471e = i16;
        fVar.f270472f = i17;
        fVar.f270467a = true;
        fj0.e.f229622b.g(str, imageView, fVar.a(), cVar);
    }
}
