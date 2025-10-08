package dz3;

import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.xv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;

/* loaded from: classes4.dex */
public final class a0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ d0 f217568d;

    public a0(d0 d0Var) {
        this.f217568d = d0Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC$setupOptionMenu$1");
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.Improve.ToolBarUIC", "click appbar camera img", null);
        ((gr1.f) ((lq1.x) n0.c(lq1.x.class))).ma(12076, "ClickNewPostTime");
        d0 d0Var = this.f217568d;
        z zVar = new z(d0Var);
        SnsMethodCalculate.markStartTimeMs("access$handleWelcomePage", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        d0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("handleWelcomePage", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        int iJ1 = x8.j1((Integer) j1.u().d().l(68385, null), 0);
        int iJ12 = x8.j1((Integer) j1.u().d().l(68386, null), 0);
        if (d0Var.f217584h || iJ1 >= 3 || iJ12 != 0) {
            zVar.invoke();
            SnsMethodCalculate.markEndTimeMs("handleWelcomePage", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        } else {
            d0Var.f217584h = true;
            xv.a(d0Var.getContext(), new k(zVar));
            SnsMethodCalculate.markEndTimeMs("handleWelcomePage", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        }
        SnsMethodCalculate.markEndTimeMs("access$handleWelcomePage", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC$setupOptionMenu$1");
        return true;
    }
}
