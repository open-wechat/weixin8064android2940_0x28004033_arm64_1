package y62;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class ft extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public View f430669m;

    /* renamed from: n, reason: collision with root package name */
    public long f430670n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ft(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f430669m = null;
    }
}
