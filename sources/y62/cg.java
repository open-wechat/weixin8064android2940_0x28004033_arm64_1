package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import wq4.l42;
import wq4.m42;
import wq4.v61;

/* loaded from: classes3.dex */
public final class cg extends d72.b {

    /* renamed from: m */
    public final String f430372m;

    /* renamed from: n */
    public com.tencent.mm.protobuf.g f430373n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430372m = "LiveGamePromoteBulletDataController";
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        qb2.nc ncVar = qb2.nc.f334681a;
        qb2.p9 p9Var = qb2.nc.f334695h;
        l42 l42Var = new l42();
        l42Var.set(0, this.f430373n);
        p9Var.e(43, l42Var, new bg(this, m42.class), true);
    }
}
