package y62;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class dm extends d72.b implements d72.e {

    /* renamed from: m */
    public final String f430471m;

    /* renamed from: n */
    public final androidx.lifecycle.j0 f430472n;

    /* renamed from: o */
    public final oh5.g f430473o;

    /* renamed from: p */
    public kotlinx.coroutines.q2 f430474p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dm(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430471m = "LiveOuterGiftAnimController";
        this.f430472n = new androidx.lifecycle.j0();
        this.f430473o = oh5.h.a(new yl(this));
    }

    public final FrameLayout N3() {
        return (FrameLayout) G3(R.id.q5q, R.id.q5r);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f430472n.observe((com.tencent.mm.plugin.finder.live.view.k0) pluginLayout, new am(this));
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        kotlinx.coroutines.q2 q2Var = this.f430474p;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }
}
