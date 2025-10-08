package n72;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import ei0.v0;
import java.util.ArrayList;
import qb2.nc;

/* loaded from: classes3.dex */
public final class v extends d72.b {

    /* renamed from: m */
    public boolean f309241m;

    /* renamed from: n */
    public final di5.l f309242n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f309242n = new u(this);
    }

    public static final ViewGroup N3(v vVar) {
        return (ViewGroup) vVar.G3(R.id.rof, R.id.roe);
    }

    public final ViewGroup O3() {
        return (ViewGroup) G3(R.id.rog, R.id.rod);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveEnd() {
        v0 v0Var = nc.f334685c;
        if (v0Var != null) {
            di5.l l16 = this.f309242n;
            kotlin.jvm.internal.o.g(l16, "l");
            ((ArrayList) v0Var.f221502s1).remove(l16);
        }
        ViewGroup viewGroupO3 = O3();
        if (viewGroupO3 == null) {
            return;
        }
        viewGroupO3.setVisibility(8);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        ViewGroup viewGroupO3 = O3();
        if (viewGroupO3 != null) {
            viewGroupO3.setVisibility(8);
        }
        nc ncVar = nc.f334681a;
        v0 v0Var = nc.f334685c;
        if (v0Var != null) {
            di5.l l16 = this.f309242n;
            kotlin.jvm.internal.o.g(l16, "l");
            ((ArrayList) v0Var.f221502s1).add(l16);
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        v0 v0Var = nc.f334685c;
        if (v0Var != null) {
            di5.l l16 = this.f309242n;
            kotlin.jvm.internal.o.g(l16, "l");
            ((ArrayList) v0Var.f221502s1).remove(l16);
        }
    }
}
