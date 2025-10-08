package y62;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes.dex */
public final class sn extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.widget.cr f431722m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sn(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    @Override // d72.e
    public void L1(boolean z16, int i16) {
        com.tencent.mm.plugin.finder.live.widget.cr crVar;
        com.tencent.mm.plugin.finder.live.widget.cr crVar2 = this.f431722m;
        boolean z17 = false;
        if (crVar2 != null && crVar2.C()) {
            z17 = true;
        }
        if (!z17 || (crVar = this.f431722m) == null) {
            return;
        }
        crVar.Q(i16);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        com.tencent.mm.plugin.finder.live.widget.cr crVar = new com.tencent.mm.plugin.finder.live.widget.cr(B3(), getStore().getLiveRoomData());
        this.f431722m = crVar;
        crVar.f111480t1 = new rn(this);
    }
}
