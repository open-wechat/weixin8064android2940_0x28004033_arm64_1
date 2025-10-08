package we2;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.setting.ui.setting.SettingManageFindMoreDetailUI;
import com.tencent.mm.plugin.setting.ui.setting.o4;
import com.tencent.mm.plugin.setting.ui.setting.p4;
import com.tencent.mm.plugin.setting.ui.setting.q4;
import h90.h1;
import nt0.b2;
import rg0.j1;
import wq4.al2;

/* loaded from: classes9.dex */
public final class v implements com.tencent.mm.ui.widget.snackbar.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f391433a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f391434b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ al2 f391435c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f391436d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f391437e;

    public v(boolean z16, BaseFinderFeed baseFinderFeed, al2 al2Var, boolean z17, Activity activity) {
        this.f391433a = z16;
        this.f391434b = baseFinderFeed;
        this.f391435c = al2Var;
        this.f391436d = z17;
        this.f391437e = activity;
    }

    @Override // com.tencent.mm.ui.widget.snackbar.g
    public final void a() throws Resources.NotFoundException {
        if (this.f391433a) {
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[6];
            lVarArr[0] = new oh5.l("view_id", "open_topstory_bar");
            BaseFinderFeed baseFinderFeed = this.f391434b;
            lVarArr[1] = new oh5.l("feed_id", ah0.v.t(baseFinderFeed.getItemId()));
            al2 al2Var = this.f391435c;
            lVarArr[2] = new oh5.l("finder_context_id", al2Var != null ? al2Var.getString(1) : null);
            lVarArr[3] = new oh5.l("finder_tab_context_id", al2Var != null ? al2Var.getString(2) : null);
            lVarArr[4] = new oh5.l("comment_scene", al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null);
            String sessionBuffer = baseFinderFeed.getFeedObject().getFeedObject().getSessionBuffer();
            if (sessionBuffer == null) {
                sessionBuffer = "";
            }
            lVarArr[5] = new oh5.l("session_buffer", sessionBuffer);
            ((kq1.a) vVar).Qb("view_clk", null, ph5.c1.j(lVarArr), 1, true);
            boolean z16 = this.f391436d;
            Activity ui6 = this.f391437e;
            if (z16) {
                ui6.finish();
                xa0.g0 g0Var = (xa0.g0) bv4.n0.c(xa0.g0.class);
                Bundle bundle = new Bundle();
                bundle.putString("feed_id", ah0.v.t(baseFinderFeed.getItemId()));
                ((wa0.h0) g0Var).Ba(ui6, 123, bundle);
                return;
            }
            i90.x0 x0Var = (i90.x0) bv4.n0.c(i90.x0.class);
            u uVar = new u(ui6, baseFinderFeed);
            ((h1) x0Var).getClass();
            kotlin.jvm.internal.o.g(ui6, "ui");
            q4 q4Var = SettingManageFindMoreDetailUI.f150833x;
            boolean zX = b2.X();
            boolean z17 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("ExtFunctionSwitchEntry", 0) == 1;
            if (zX && z17) {
                yp3.k0.i(ui6, 67108864L, new o4(true), new p4(true, uVar), 2);
            } else {
                q4Var.a(true);
                uVar.invoke(Boolean.TRUE);
            }
        }
    }
}
