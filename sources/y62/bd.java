package y62;

import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class bd implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ di5.l f430290d;

    /* renamed from: e */
    public final /* synthetic */ qb2.fd f430291e;

    /* renamed from: f */
    public final /* synthetic */ LiveRoomControllerStore f430292f;

    /* renamed from: g */
    public final /* synthetic */ xd f430293g;

    /* renamed from: h */
    public final /* synthetic */ View f430294h;

    /* renamed from: i */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.vf f430295i;

    /* renamed from: m */
    public final /* synthetic */ View f430296m;

    public bd(di5.l lVar, qb2.fd fdVar, LiveRoomControllerStore liveRoomControllerStore, xd xdVar, View view, com.tencent.mm.plugin.finder.live.plugin.vf vfVar, View view2) {
        this.f430290d = lVar;
        this.f430291e = fdVar;
        this.f430292f = liveRoomControllerStore;
        this.f430293g = xdVar;
        this.f430294h = view;
        this.f430295i = vfVar;
        this.f430296m = view2;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        qb2.fd fdVar = this.f430291e;
        di5.l lVar = this.f430290d;
        if (itemId == 165) {
            lVar.invoke(Integer.valueOf(menuItem.getItemId()));
            int iA = zd2.b2.G.a(fdVar.o());
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.i4 i4Var = yc2.i4.f434035z1;
            lf0.g gVar = new lf0.g();
            gVar.o("type", 2);
            gVar.o("barrage_type", iA);
            pp2.qa.L6(qaVar, i4Var, gVar.toString(), null, 4, null);
        } else if (itemId != 166) {
            com.tencent.mm.plugin.finder.view.op opVar = com.tencent.mm.plugin.finder.view.op.f124776a;
            tb2.e liveRoomData = this.f430292f.getLiveRoomData();
            com.tencent.mm.plugin.finder.live.view.kc kcVar = this.f430293g.f208501e;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
            opVar.b(2, liveRoomData, k0Var != null ? k0Var.getViewScope() : null, this.f430294h, this.f430295i, this.f430296m, menuItem, i16, this.f430291e);
        } else {
            lVar.invoke(Integer.valueOf(menuItem.getItemId()));
            int iA2 = zd2.b2.G.a(fdVar.o());
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            pp2.qa qaVar2 = (pp2.qa) mVarC2;
            yc2.i4 i4Var2 = yc2.i4.f434035z1;
            lf0.g gVar2 = new lf0.g();
            gVar2.o("type", 8);
            gVar2.o("barrage_type", iA2);
            pp2.qa.L6(qaVar2, i4Var2, gVar2.toString(), null, 4, null);
        }
        com.tencent.mm.plugin.finder.view.nb.f124668a.a();
    }
}
