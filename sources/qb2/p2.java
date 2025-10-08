package qb2;

import wq4.hk1;
import wq4.ok1;
import wq4.v61;
import wq4.wl1;

/* loaded from: classes3.dex */
public final class p2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e4 f334766a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v61 f334767b;

    public p2(e4 e4Var, v61 v61Var) {
        this.f334766a = e4Var;
        this.f334767b = v61Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.plugin.finder.live.plugin.s3 s3Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            ok1 ok1Var = (ok1) ((wl1) fVar.f66523d).getCustom(1);
            e4 e4Var = this.f334766a;
            ((zd2.v0) e4Var.l(zd2.v0.class)).S5 = (hk1) ((wl1) fVar.f66523d).getCustom(2);
            ((zd2.v0) e4Var.l(zd2.v0.class)).W5(ok1Var);
            zd2.v0 v0Var = (zd2.v0) e4Var.l(zd2.v0.class);
            hk1 hk1Var = (hk1) ((wl1) fVar.f66523d).getCustom(2);
            v0Var.X5 = hk1Var != null ? hk1Var.getString(4) : null;
            hk1 hk1Var2 = (hk1) ((wl1) fVar.f66523d).getCustom(2);
            tb2.e eVar = e4Var.f334291b;
            if (hk1Var2 != null) {
                zd2.v0 v0Var2 = (zd2.v0) eVar.a(zd2.v0.class);
                StringBuilder sb6 = new StringBuilder("joinLive 3dInfo, uid: ");
                wq4.ua uaVar = (wq4.ua) hk1Var2.getCustom(6);
                sb6.append(uaVar != null ? uaVar.getString(0) : null);
                sb6.append(", content: ");
                wq4.ua uaVar2 = (wq4.ua) hk1Var2.getCustom(6);
                sb6.append(uaVar2 != null ? uaVar2.getString(1) : null);
                sb6.append(", is3DDirecting: ");
                sb6.append(hk1Var2.getBoolean(7));
                sb6.append(", is3DDirector: ");
                sb6.append(hk1Var2.getBoolean(8));
                com.tencent.mm.sdk.platformtools.m2.j(v0Var2.f444143f, sb6.toString(), null);
                ((zd2.v0) v0Var2.business(zd2.v0.class)).O2 = hk1Var2.getBoolean(7);
                ((zd2.v0) v0Var2.business(zd2.v0.class)).P2 = hk1Var2.getBoolean(8);
                ((zd2.v0) v0Var2.business(zd2.v0.class)).Q2 = (wq4.ua) hk1Var2.getCustom(6);
            }
            ((zd2.v0) eVar.a(zd2.v0.class)).L3(this.f334767b.getInteger(47));
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
            if (k0Var != null && (s3Var = (com.tencent.mm.plugin.finder.live.plugin.s3) k0Var.getPlugin(com.tencent.mm.plugin.finder.live.plugin.s3.class)) != null) {
                s3Var.D1();
            }
            StringBuilder sb7 = new StringBuilder("doCgiToRefresh gameTeamInfo status:");
            sb7.append(ok1Var != null ? Integer.valueOf(ok1Var.getInteger(0)) : null);
            sb7.append(", in_teaming_up:");
            sb7.append(ok1Var != null ? Integer.valueOf(ok1Var.getInteger(5)) : null);
            sb7.append(", toast: ");
            hk1 hk1Var3 = (hk1) ((wl1) fVar.f66523d).getCustom(2);
            sb7.append(hk1Var3 != null ? hk1Var3.getString(4) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", sb7.toString(), null);
        }
        return oh5.f0.f319900a;
    }
}
