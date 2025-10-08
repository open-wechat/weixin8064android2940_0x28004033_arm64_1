package kc1;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.f0;
import com.tencent.mm.plugin.appbrand.menu.t0;
import com.tencent.mm.plugin.appbrand.page.p5;
import tw4.g4;

/* loaded from: classes6.dex */
public final class y extends ba1.a {
    public y() {
        super(38);
    }

    @Override // ba1.a
    public void a(Context context, p5 pageView, g4 menu, String str) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        kotlin.jvm.internal.o.g(menu, "menu");
        f0 f0VarT = pageView.getRuntime().T(a.class, true);
        kotlin.jvm.internal.o.d(f0VarT);
        if (x.f288367a[((a) f0VarT).f288334d.ordinal()] == 1) {
            menu.g(38, context.getString(R.string.m4l), R.raw.app_brand_change_language);
        }
    }

    @Override // ba1.a
    public void c(Context context, p5 pageView, String str, t0 t0Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        b bVar = f.f288339b;
        if (bVar != null) {
            ((g) bVar).a(context, 1);
        }
    }
}
