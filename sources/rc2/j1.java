package rc2;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.DiffMutableLiveData;
import md2.k4;
import qb2.nc;
import qb2.p9;
import wq4.jx1;
import wq4.t42;
import wq4.u42;
import wq4.v61;
import x52.nl;

/* loaded from: classes3.dex */
public final class j1 extends d72.b implements d72.e {

    /* renamed from: m */
    public final String f344223m;

    /* renamed from: n */
    public com.tencent.mm.protobuf.g f344224n;

    /* renamed from: o */
    public final Integer[] f344225o;

    /* renamed from: p */
    public jx1 f344226p;

    /* renamed from: q */
    public final DiffMutableLiveData f344227q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f344223m = "FinderLivePromoteFixedEntranceController";
        this.f344225o = new Integer[]{4, 15, 18};
        DiffMutableLiveData diffMutableLiveData = new DiffMutableLiveData(null, 1, null);
        diffMutableLiveData.f105768e = new g1(this);
        this.f344227q = diffMutableLiveData;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        nc ncVar = nc.f334681a;
        nc.f334695h.f(25);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        p9 p9Var = nc.f334695h;
        p9Var.f(25);
        boolean zBooleanValue = ((Boolean) nl.f420512n5.p()).booleanValue();
        String str = this.f344223m;
        com.tencent.mm.sdk.platformtools.m2.j(str, "[startPolling] canAnchorShowEntrance=" + zBooleanValue, null);
        if (k4.f304092a.C1(getStore().getLiveRoomData()) && !zBooleanValue) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[startPolling] anchor return", null);
            return;
        }
        t42 t42Var = new t42();
        t42Var.set(0, this.f344224n);
        p9Var.e(25, t42Var, new i1(this, u42.class), true);
    }
}
