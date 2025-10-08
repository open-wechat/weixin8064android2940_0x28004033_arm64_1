package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes3.dex */
public final class r5 extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f431597m;

    /* renamed from: n, reason: collision with root package name */
    public final ConcurrentLinkedQueue f431598n;

    /* renamed from: o, reason: collision with root package name */
    public kotlinx.coroutines.q2 f431599o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431597m = "Finder.GiftEffectPlayQueueController";
        this.f431598n = new ConcurrentLinkedQueue();
    }

    public final void N3(String tag, List list) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(list, "list");
        this.f431598n.addAll(list);
        StringBuilder sb6 = new StringBuilder("[checkStartJob-");
        sb6.append(tag);
        sb6.append("] displayGiftJob: isCancelled=");
        kotlinx.coroutines.q2 q2Var = this.f431599o;
        sb6.append(q2Var != null ? Boolean.valueOf(((kotlinx.coroutines.b3) q2Var).P()) : null);
        sb6.append(", isCompleted=");
        kotlinx.coroutines.q2 q2Var2 = this.f431599o;
        sb6.append(q2Var2 != null ? Boolean.valueOf(((kotlinx.coroutines.b3) q2Var2).Q()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f431597m, sb6.toString(), null);
        kotlinx.coroutines.q2 q2Var3 = this.f431599o;
        if ((q2Var3 == null || ((kotlinx.coroutines.b3) q2Var3).P()) ? false : true) {
            kotlinx.coroutines.q2 q2Var4 = this.f431599o;
            if ((q2Var4 == null || ((kotlinx.coroutines.b3) q2Var4).Q()) ? false : true) {
                return;
            }
        }
        this.f431599o = ld2.u.d(this, kotlinx.coroutines.p1.f293216c, null, new q5(this, null), 2, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLivePause() {
        this.f431598n.clear();
        kotlinx.coroutines.q2 q2Var = this.f431599o;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f431599o = null;
    }
}
