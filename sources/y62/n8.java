package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import wq4.f02;
import wq4.v61;

/* loaded from: classes3.dex */
public final class n8 extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f431322m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431322m = "Finder.JoinLivePreloadController";
    }

    public final void N3(long j16, long j17, di5.a aVar) {
        if (ah0.v.z(j16, j17)) {
            aVar.invoke();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f431322m, "checkPreload skip " + j17, null);
    }

    public final void O3() {
        qb2.dd ddVarC3;
        x52.nl nlVar = x52.nl.f420402a;
        if (((Boolean) ((q32.a) ((oh5.n) x52.nl.f420432d5).getValue()).p()).booleanValue() || (ddVarC3 = C3()) == null) {
            return;
        }
        qb2.dd.f(ddVarC3, ((zd2.x0) business(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) business(zd2.x0.class)).f444313m, ((zd2.x0) business(zd2.x0.class)).f444321u, 2, null, 16, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        f02 f02Var;
        f02 f02Var2;
        StringBuilder sb6 = new StringBuilder("preloadFlag:");
        oh5.f0 f0Var = null;
        sb6.append((v61Var == null || (f02Var2 = (f02) v61Var.getCustom(57)) == null) ? null : Long.valueOf(f02Var2.getLong(0)));
        com.tencent.mm.sdk.platformtools.m2.j(this.f431322m, sb6.toString(), null);
        if (v61Var != null && (f02Var = (f02) v61Var.getCustom(57)) != null) {
            long j16 = f02Var.getLong(0);
            N3(j16, 1L, new l8(this));
            N3(j16, 4L, new m8(this));
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            O3();
        }
    }
}
