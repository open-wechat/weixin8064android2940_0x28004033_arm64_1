package y62;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class ll extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public oc2.c f431193m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ll(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) throws JSONException {
        com.tencent.mm.plugin.finder.live.view.kc kcVar;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        qb2.nc ncVar = qb2.nc.f334681a;
        sd2.r rVar = qb2.nc.f334691f;
        if (rVar.f354899c) {
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_FLOAT_WINDOW_GUIDE_SHOWN_BOOLEAN_SYNC;
            if (!r2VarD.o(y2Var, false) && (kcVar = this.f208501e) != null) {
                rg0.j1.u().d().x(y2Var, Boolean.TRUE);
                oc2.c cVar = new oc2.c(B3(), kcVar);
                this.f431193m = cVar;
                cVar.u();
                bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                yc2.p0.Vc((yc2.p0) mVarC, 1, null, null, null, null, 30, null);
            }
        }
        rVar.f354899c = false;
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        oc2.c cVar = this.f431193m;
        if (cVar != null) {
            cVar.a();
        }
        this.f431193m = null;
    }
}
