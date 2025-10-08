package y62;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import wq4.qb0;
import wq4.v61;
import wq4.w61;

/* loaded from: classes3.dex */
public final class le extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public int f431181m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f431182n;

    /* renamed from: o, reason: collision with root package name */
    public kotlinx.coroutines.q2 f431183o;

    /* renamed from: p, reason: collision with root package name */
    public kotlinx.coroutines.q2 f431184p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public le(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431181m = 30;
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveDoubleClickLikeGuideController", "onCleared", null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLivePause() {
        super.onLivePause();
        kotlinx.coroutines.q2 q2Var = this.f431183o;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlinx.coroutines.q2 q2Var2 = this.f431184p;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        ah0.v.V(new he(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        String str;
        w61 w61Var;
        super.onLiveStart(v61Var);
        kotlinx.coroutines.q2 q2Var = this.f431183o;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlinx.coroutines.q2 q2Var2 = this.f431184p;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        if (A3() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.LiveDoubleClickLikeGuideController", "hostActivity is null", null);
            return;
        }
        x52.nl nlVar = x52.nl.f420402a;
        qb0 qb0Var = (v61Var == null || (w61Var = (w61) v61Var.getCustom(85)) == null) ? null : (qb0) w61Var.getCustom(22);
        this.f431182n = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_DOUBLE_CLICK_GUIDE_SHOWN_BOOLEAN_SYNC, false);
        boolean zE5 = ((zd2.v0) business(zd2.v0.class)).e5();
        boolean zB3 = ((zd2.x6) business(zd2.x6.class)).B3();
        StringBuilder sb6 = new StringBuilder("onLiveStart usedSwipeFun=");
        sb6.append(this.f431182n);
        sb6.append("  isMultiStream=");
        sb6.append(zB3);
        sb6.append(" isVrLive=");
        sb6.append(zE5);
        sb6.append(' ');
        if (qb0Var != null) {
            str = "time_interval_of_guidance_after_join_live_s=" + qb0Var.getInteger(0);
        } else {
            str = null;
        }
        sb6.append(str);
        sb6.append('}');
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveDoubleClickLikeGuideController", sb6.toString(), null);
        if (this.f431182n || zE5 || zB3) {
            return;
        }
        this.f431181m = qb0Var != null ? qb0Var.getInteger(0) : this.f431181m;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveDoubleClickLikeGuideController", "tryToStartGuideTimer", null);
        kotlinx.coroutines.q2 q2Var3 = this.f431183o;
        if (q2Var3 != null) {
            kotlinx.coroutines.o2.a(q2Var3, null, 1, null);
        }
        this.f431183o = ld2.u.p(this, null, null, new ke(this, null), 3, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveDoubleClickLikeGuideController", "onViewMount", null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        kotlinx.coroutines.q2 q2Var = this.f431183o;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlinx.coroutines.q2 q2Var2 = this.f431184p;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        ah0.v.V(new he(this));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveDoubleClickLikeGuideController", "onViewUnmount", null);
    }
}
