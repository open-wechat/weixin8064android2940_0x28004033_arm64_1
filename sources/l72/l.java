package l72;

import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import s00.x0;

/* loaded from: classes3.dex */
public final class l extends d72.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(LiveRoomControllerStore store) {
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
        ((v4) ((x0) n0.c(x0.class))).le();
    }
}
