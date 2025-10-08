package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class kl extends d72.b implements h72.c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kl(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        ld2.u.d(this, null, null, new jl(this, null), 3, null);
    }
}
