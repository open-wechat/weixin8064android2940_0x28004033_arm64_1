package y62;

import android.text.TextUtils;
import android.view.MenuItem;
import wq4.wf1;

/* loaded from: classes9.dex */
public final class qq implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qb2.h f431566d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ er f431567e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f431568f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f431569g;

    public qq(qb2.h hVar, er erVar, boolean z16, kotlin.jvm.internal.h0 h0Var) {
        this.f431566d = hVar;
        this.f431567e = erVar;
        this.f431568f = z16;
        this.f431569g = h0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String string;
        int itemId = menuItem.getItemId();
        String str = er.V;
        if (itemId != 0) {
            if (menuItem.getItemId() == er.Z) {
                dd2.e eVar = (dd2.e) ((oh5.n) ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).f63107y).getValue();
                synchronized (eVar) {
                    eVar.f210249f.clear();
                    eVar.rawQuery("delete * from " + eVar.getTableName(), new String[0]);
                }
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "click dislike banner menu", null);
        wf1 wf1Var = this.f431566d.f334419h;
        if (wf1Var == null || (string = wf1Var.getString(0)) == null) {
            string = "";
        }
        er erVar = this.f431567e;
        qb2.h hVar = this.f431566d;
        erVar.getClass();
        if (TextUtils.isEmpty(string)) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.LivePromoteBannerController", "dislikeId is empty", null);
        } else {
            String strE = ((zd2.v0) erVar.business(zd2.v0.class)).f444185n;
            if (md2.k4.f304092a.A1()) {
                strE = np2.c.e(erVar.B3());
            }
            new g32.q1(((zd2.x0) erVar.business(zd2.x0.class)).f444313m, ((zd2.x0) erVar.business(zd2.x0.class)).f444317q.getLong(0), com.tencent.mm.protobuf.g.b(((zd2.x0) erVar.business(zd2.x0.class)).f444314n), strE, ((zd2.x0) erVar.business(zd2.x0.class)).f444321u, string).j().K(kp.f431128a);
            ah0.v.V(new np(erVar, string, hVar));
        }
        er erVar2 = this.f431567e;
        erVar2.g4(erVar2.X3(string, 3));
        if (this.f431568f) {
            er erVar3 = this.f431567e;
            erVar3.g4(erVar3.X3(string, 5));
        } else {
            er erVar4 = this.f431567e;
            erVar4.g4(erVar4.X3(string, 4));
        }
        com.tencent.mm.plugin.finder.live.view.kc kcVar = this.f431567e.f208501e;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
        if (k0Var != null) {
            aj0.c.e(k0Var, aj0.b.f3822u4, null, 2, null);
        }
        ((com.tencent.mm.ui.widget.dialog.i1) this.f431569g.f292782d).t();
    }
}
