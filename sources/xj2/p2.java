package xj2;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import kotlinx.coroutines.q2;

/* loaded from: classes3.dex */
public final class p2 extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f424214m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f424215n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f424214m = "TransitionReplayController";
        this.f424215n = oh5.h.a(new o2(this));
    }

    public final void N3() {
        dk2.j jVar = (dk2.j) business(dk2.j.class);
        n2 replayListener = (n2) ((oh5.n) this.f424215n).getValue();
        jVar.getClass();
        kotlin.jvm.internal.o.g(replayListener, "replayListener");
        q2 q2Var = jVar.E;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        jVar.E = kotlinx.coroutines.l.d(jVar.f443727d.f363005i, null, null, new dk2.h(jVar, 30000, 5000L, replayListener, null), 3, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f424214m, "onReplayActivate", null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        com.tencent.mm.sdk.platformtools.m2.j(this.f424214m, "onReplayDeactivate", null);
    }
}
