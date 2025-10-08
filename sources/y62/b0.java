package y62;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class b0 extends d72.b implements d72.e {

    /* renamed from: m */
    public androidx.lifecycle.k0 f430268m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        a0 a0Var = new a0(this);
        androidx.lifecycle.j0 j0VarK4 = ((zd2.v0) business(zd2.v0.class)).K4();
        if (j0VarK4 != null) {
            j0VarK4.observeForever(a0Var);
        }
        this.f430268m = a0Var;
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        androidx.lifecycle.j0 j0VarK4;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        androidx.lifecycle.k0 k0Var = this.f430268m;
        if (k0Var != null && (j0VarK4 = ((zd2.v0) business(zd2.v0.class)).K4()) != null) {
            j0VarK4.removeObserver(k0Var);
        }
        this.f430268m = null;
    }
}
