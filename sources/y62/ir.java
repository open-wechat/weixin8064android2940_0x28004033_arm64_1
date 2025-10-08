package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import wq4.b52;
import wq4.cq2;

/* loaded from: classes9.dex */
public final class ir extends d72.b {

    /* renamed from: m */
    public final String f430925m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ir(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430925m = "LiveRedDotController";
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        qb2.nc.f334695h.e(19, new cq2(), new hr(this, b52.class), false);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        qb2.nc.f334695h.f(19);
    }
}
