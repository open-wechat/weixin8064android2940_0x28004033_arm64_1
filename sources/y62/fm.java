package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import wq4.dj1;
import wq4.v61;
import wq4.xp2;

/* loaded from: classes3.dex */
public final class fm extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public final String f430653m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fm(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430653m = "LiveOuterGiftPollingController";
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        qb2.nc ncVar = qb2.nc.f334681a;
        qb2.nc.f334695h.f(27);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        qb2.p9 p9Var = qb2.nc.f334695h;
        p9Var.f(27);
        p9Var.e(27, new xp2(), new em(this, dj1.class), true);
    }
}
