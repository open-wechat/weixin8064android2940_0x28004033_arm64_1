package qb2;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class ja implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String f334516d;

    public ja(String str) {
        this.f334516d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        i72.u1 u1Var;
        h4 h4Var;
        nc ncVar = nc.f334681a;
        zd2.d4 d4Var = (zd2.d4) ncVar.i(zd2.d4.class);
        if (com.tencent.mm.sdk.platformtools.x8.D0(this.f334516d, (d4Var == null || (h4Var = d4Var.Y) == null) ? null : h4Var.f334434a)) {
            LiveRoomControllerStore liveRoomControllerStore = nc.F;
            if (liveRoomControllerStore != null && (u1Var = (i72.u1) liveRoomControllerStore.controller(i72.u1.class)) != null) {
                u1Var.Y3();
                ((zd2.p2) u1Var.business(zd2.p2.class)).R3();
            }
            xi0.g gVar = xi0.k.f423962a;
            if (gVar != null) {
                gVar.onBattleDismiss();
            }
            zd2.d4 d4Var2 = (zd2.d4) ncVar.i(zd2.d4.class);
            if (d4Var2 == null) {
                return;
            }
            d4Var2.Y = null;
        }
    }
}
