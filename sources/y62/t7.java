package y62;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import wq4.jo1;

/* loaded from: classes.dex */
public final class t7 extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public final o82.d f431764m;

    /* renamed from: n, reason: collision with root package name */
    public jo1 f431765n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        o82.d dVar = new o82.d(null, 1, null);
        dVar.f317312d = new s7(this);
        this.f431764m = dVar;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f431765n = null;
    }
}
