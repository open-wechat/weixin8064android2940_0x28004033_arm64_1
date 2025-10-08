package y62;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.HashSet;
import wq4.g21;
import wq4.ng1;

/* loaded from: classes3.dex */
public final class e2 extends d72.b implements h72.c {

    /* renamed from: m */
    public final androidx.lifecycle.j0 f430508m;

    /* renamed from: n */
    public final HashSet f430509n;

    /* renamed from: o */
    public com.tencent.mm.plugin.finder.live.widget.ic f430510o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430508m = new androidx.lifecycle.j0();
        this.f430509n = new HashSet();
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveMsg(g21 g21Var) {
        ng1 ng1Var;
        super.onLiveMsg(g21Var);
        if (g21Var == null || (ng1Var = (ng1) g21Var.getCustom(44)) == null || ng1Var.getInteger(0) != 5) {
            return;
        }
        this.f430508m.postValue(ng1Var);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        this.f430508m.observe((com.tencent.mm.plugin.finder.live.view.k0) pluginLayout, new a2(this));
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        com.tencent.mm.plugin.finder.live.widget.ic icVar = this.f430510o;
        if (icVar != null) {
            icVar.f112073c.dismiss();
            kotlinx.coroutines.q2 q2Var = icVar.f112077g;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
        }
        this.f430510o = null;
        this.f208505i = null;
    }
}
