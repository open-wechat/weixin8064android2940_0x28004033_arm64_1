package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import wq4.v61;
import wq4.x42;
import wq4.y42;

/* loaded from: classes3.dex */
public final class s2 extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f431667m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431667m = "FinderLiveRecommendProductController";
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        qb2.nc ncVar = qb2.nc.f334681a;
        qb2.nc.f334695h.f(41);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        if (((zd2.v0) business(zd2.v0.class)).W4()) {
            qb2.p9 p9Var = qb2.nc.f334695h;
            p9Var.f(41);
            p9Var.e(41, new x42(), new r2(this, y42.class), false);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(this.f431667m, "startPolling liveStarted:" + ((zd2.v0) business(zd2.v0.class)).W4(), null);
        }
    }
}
