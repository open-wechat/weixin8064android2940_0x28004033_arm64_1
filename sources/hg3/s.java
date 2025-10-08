package hg3;

import android.content.Context;
import bv4.n0;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.plugin.profile.ui.widget.BizProfileServiceInfoDrawer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gf5.h50;
import gf5.x5;
import wq4.yk;

/* loaded from: classes9.dex */
public final class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ yk f261495d;

    /* renamed from: e */
    public final /* synthetic */ u f261496e;

    /* renamed from: f */
    public final /* synthetic */ int f261497f;

    /* renamed from: g */
    public final /* synthetic */ int f261498g;

    public s(yk ykVar, u uVar, int i16, int i17) {
        this.f261495d = ykVar;
        this.f261496e = uVar;
        this.f261497f = i16;
        this.f261498g = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppBarLayout appBarLayout;
        yk ykVar = this.f261495d;
        int i16 = ykVar.f415285e;
        int i17 = this.f261497f;
        u uVar = this.f261496e;
        if (i16 == 1) {
            com.tencent.mm.plugin.profile.ui.tab.v vVar = uVar.f261510n;
            if (vVar != null) {
                vVar.d(new oh5.l(Integer.valueOf(i17), Integer.valueOf(this.f261498g)));
            }
            fg3.d.b(uVar.f261504e, String.valueOf(ykVar.f415284d), ykVar.f415287g, "menu_click", 0, 0, 126, ykVar.f415286f, fg3.d.a(i17, -1), "");
            return;
        }
        if (i16 == 2) {
            eg3.a.b(ykVar, uVar.f261503d, uVar.f261504e, 59);
            fg3.d.b(uVar.f261504e, String.valueOf(ykVar.f415284d), ykVar.f415287g, "menu_click", 0, 0, 126, ykVar.f415286f, fg3.d.a(i17, -1), ykVar.f415291n);
            return;
        }
        if (i16 == 5) {
            eg3.a.c(ykVar, uVar.f261503d, uVar.f261504e);
            fg3.d.b(uVar.f261504e, String.valueOf(ykVar.f415284d), ykVar.f415287g, "menu_click", 0, 0, 126, ykVar.f415286f, fg3.d.a(i17, -1), ykVar.f415288h);
            return;
        }
        if (i16 == 6) {
            eg3.a.a(ykVar, uVar.f261503d, uVar.f261504e);
            fg3.d.b(uVar.f261504e, String.valueOf(ykVar.f415284d), ykVar.f415287g, "menu_click", 0, 0, 126, ykVar.f415286f, fg3.d.a(i17, -1), ykVar.f415288h);
            return;
        }
        if (i16 != 7) {
            if (i16 != 9) {
                return;
            }
            pg3.f fVar = uVar.f261509m;
            if (fVar != null) {
                BizProfileServiceInfoDrawer bizProfileServiceInfoDrawerH = fVar.h();
                if (bizProfileServiceInfoDrawerH.q()) {
                    bizProfileServiceInfoDrawerH.n(true);
                }
            }
            com.tencent.mm.plugin.profile.ui.tab.v vVar2 = uVar.f261510n;
            if (vVar2 != null && (appBarLayout = vVar2.F) != null) {
                appBarLayout.d(false, true, true);
            }
            fg3.d.b(uVar.f261504e, String.valueOf(ykVar.f415284d), ykVar.f415287g, "menu_click", 0, 0, 126, ykVar.f415286f, fg3.d.a(i17, -1), ykVar.f415288h);
            return;
        }
        Context context = uVar.f261503d;
        String str = uVar.f261504e;
        h50 h50Var = ykVar.f415293p;
        if (h50Var == null || h50Var.b() == null) {
            m2.j("MicroMsg.NewBizInfoUtil", "jumpToEcs param null", null);
        } else {
            m2.j("MicroMsg.NewBizInfoUtil", "jumpToEcs", null);
            x5 x5VarB = ykVar.f415293p.b();
            if (x5VarB.d() != null) {
                if (x5VarB.d().f244894g == 0) {
                    x5VarB.d().e(1102);
                }
                if (x8.K0(x5VarB.d().c())) {
                    String str2 = ykVar.f415287g;
                    x5VarB.d().f(String.format("%s:%s:%s:%s", str, Integer.valueOf(x8.K0(str2) ? 0 : str2.length() - str2.replace("_", "").length()), ykVar.f415286f, x5VarB.d().getPath()));
                }
            }
            ((hy.e) ((np.m) n0.c(np.m.class))).aa(new np.a(context), ykVar.f415293p.b(), null);
        }
        fg3.d.b(uVar.f261504e, String.valueOf(ykVar.f415284d), ykVar.f415287g, "menu_click", 0, 0, 126, ykVar.f415286f, fg3.d.a(i17, -1), "");
    }
}
