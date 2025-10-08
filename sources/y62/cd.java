package y62;

import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class cd implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ di5.l f430363d;

    /* renamed from: e */
    public final /* synthetic */ LiveRoomControllerStore f430364e;

    /* renamed from: f */
    public final /* synthetic */ xd f430365f;

    /* renamed from: g */
    public final /* synthetic */ View f430366g;

    /* renamed from: h */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.vf f430367h;

    /* renamed from: i */
    public final /* synthetic */ View f430368i;

    /* renamed from: m */
    public final /* synthetic */ qb2.fd f430369m;

    public cd(di5.l lVar, LiveRoomControllerStore liveRoomControllerStore, xd xdVar, View view, com.tencent.mm.plugin.finder.live.plugin.vf vfVar, View view2, qb2.fd fdVar) {
        this.f430363d = lVar;
        this.f430364e = liveRoomControllerStore;
        this.f430365f = xdVar;
        this.f430366g = view;
        this.f430367h = vfVar;
        this.f430368i = view2;
        this.f430369m = fdVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 165 || menuItem.getItemId() == 166) {
            this.f430363d.invoke(Integer.valueOf(menuItem.getItemId()));
        } else {
            com.tencent.mm.plugin.finder.view.op opVar = com.tencent.mm.plugin.finder.view.op.f124776a;
            tb2.e liveRoomData = this.f430364e.getLiveRoomData();
            com.tencent.mm.plugin.finder.live.view.kc kcVar = this.f430365f.f208501e;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
            opVar.c(2, liveRoomData, k0Var != null ? k0Var.getViewScope() : null, this.f430366g, this.f430367h, this.f430368i, menuItem, i16, this.f430369m);
        }
        com.tencent.mm.plugin.finder.view.nb.f124668a.a();
    }
}
