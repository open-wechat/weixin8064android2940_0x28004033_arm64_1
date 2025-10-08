package ii4;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public abstract class b {
    public static final float a() {
        return Math.max(Math.min(is4.a.q(a3.f181960a), 1.4f), 1.0f);
    }

    public static final void b(View view, float f16) {
        o.g(view, "<this>");
        float fA = a();
        float f17 = view.getResources().getDisplayMetrics().density;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = (int) (f16 * f17 * fA);
        view.setLayoutParams(layoutParams);
    }

    public static final void c(View view, float f16) {
        o.g(view, "<this>");
        float fA = a();
        float f17 = view.getResources().getDisplayMetrics().density;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = (int) (f16 * f17 * fA);
        view.setLayoutParams(layoutParams);
    }
}
