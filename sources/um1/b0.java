package um1;

import android.graphics.Point;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.a3;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes4.dex */
public abstract class b0 {
    public static final Point a(View anchor) {
        kotlin.jvm.internal.o.g(anchor, "anchor");
        int[] iArr = new int[2];
        anchor.getLocationOnScreen(iArr);
        int width = iArr[0] + (anchor.getWidth() / 2);
        int i16 = iArr[1];
        int height = anchor.getHeight() + i16;
        int i17 = i16 >= 0 ? i16 : 0;
        if (height > a3.f181960a.getResources().getDisplayMetrics().heightPixels) {
            height = a3.f181960a.getResources().getDisplayMetrics().heightPixels;
        }
        return new Point(width, (i17 + height) / 2);
    }

    public static final void b(ImageView imageView, String url, float f16, boolean z16, int i16, int i17, int i18) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(imageView, "imageView");
        kotlin.jvm.internal.o.g(url, "url");
        ij0.f fVar = new ij0.f();
        String strM = gm1.q.m(url);
        kotlin.jvm.internal.o.f(strM, "getPictureStoragePath(...)");
        fVar.f270469c = strM;
        fVar.f270468b = true;
        fVar.f270477k = z16;
        fVar.f270471e = i17;
        fVar.f270472f = i18;
        fVar.f270467a = true;
        ij0.i iVarA = fVar.a();
        fj0.e eVar = fj0.e.f229621a;
        fj0.e.f229622b.c(url, imageView, iVarA);
    }

    public static /* synthetic */ void c(ImageView imageView, String str, float f16, boolean z16, int i16, int i17, int i18, int i19, Object obj) throws NoSuchAlgorithmException {
        if ((i19 & 4) != 0) {
            f16 = 0.0f;
        }
        float f17 = f16;
        boolean z17 = (i19 & 8) != 0 ? false : z16;
        if ((i19 & 16) != 0) {
            i16 = -1;
        }
        b(imageView, str, f17, z17, i16, (i19 & 32) != 0 ? 0 : i17, (i19 & 64) != 0 ? 0 : i18);
    }
}
