package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes.dex */
public final class u4 extends d72.b {

    /* renamed from: n, reason: collision with root package name */
    public static final f4 f431880n = new f4(null);

    /* renamed from: m, reason: collision with root package name */
    public n4 f431881m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
    }
}
