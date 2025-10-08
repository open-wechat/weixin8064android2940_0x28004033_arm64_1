package l61;

import com.tencent.mm.plugin.appbrand.jsapi.n0;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.u2;

/* loaded from: classes8.dex */
public abstract class a extends n0 {
    public final void x(u2 u2Var) {
        p5 currentPageView = u2Var.getCurrentPageView();
        v(currentPageView, currentPageView.getComponentId());
        m();
        v(currentPageView.c1(), currentPageView.getComponentId());
        m();
    }
}
