package y62;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.LinkedList;
import wq4.e52;
import wq4.f52;

/* loaded from: classes3.dex */
public final class js extends d72.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js(LiveRoomControllerStore store) {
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
        e52 e52Var = new e52();
        LinkedList linkedList = new LinkedList();
        if (qb2.nc.f334681a.e() != null) {
            linkedList.add(4);
            linkedList.add(5);
            linkedList.add(6);
        }
        linkedList.add(1);
        linkedList.add(2);
        linkedList.add(3);
        e52Var.set(0, linkedList);
        qb2.nc.f334695h.e(29, e52Var, new is(this, f52.class), false);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        qb2.nc.f334695h.f(29);
    }
}
