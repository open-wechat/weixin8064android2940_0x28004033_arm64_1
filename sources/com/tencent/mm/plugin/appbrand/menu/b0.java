package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ad.ui.AppBrandAdUI;
import com.tencent.mm.plugin.appbrand.da;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import tw4.g4;

/* loaded from: classes6.dex */
public final class b0 extends ba1.a {
    public b0() {
        super(27);
    }

    @Override // ba1.a
    public void a(Context context, p5 p5Var, g4 g4Var, String str) {
        h7 pageView = (h7) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        Map map = g11.j.f235055a;
        if (context instanceof AppBrandAdUI) {
            return;
        }
        boolean zB = vt0.h.f385975a.b(null, str);
        int i16 = this.f13712a;
        if (zB) {
            if (g4Var != null) {
                g4Var.g(i16, context.getString(R.string.nj), R.raw.icons_outlined_refresh);
            }
        } else if (g4Var != null) {
            g4Var.g(i16, context.getString(R.string.pq), R.raw.icons_outlined_refresh);
        }
    }

    @Override // ba1.a
    public void c(Context context, p5 p5Var, String str, t0 t0Var) {
        h7 pageView = (h7) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        com.tencent.mm.plugin.appbrand.report.s0.e(pageView.getAppId(), pageView.e1(), 40, "", x8.i1(), 1, 0);
        if (pageView.T1().L1()) {
            int i16 = nf5.d.f310969a;
            if (of5.s.f319413b.h()) {
                com.tencent.mm.plugin.appbrand.app.l0.b((AppBrandUI) context, context.getString(R.string.meg));
                return;
            }
        }
        a0 a0Var = new a0(pageView);
        da daVar = pageView.T1().f79177y2;
        k6 k6VarT1 = pageView.T1();
        kotlin.jvm.internal.o.f(k6VarT1, "getRuntime(...)");
        if (daVar.a(k6VarT1, false, a0Var)) {
            return;
        }
        a0Var.run();
    }
}
