package rc2;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.h3;
import md2.k4;
import qb2.nc;
import wq4.qx1;
import wq4.v61;

/* loaded from: classes3.dex */
public final class d2 extends d72.b implements d72.e {

    /* renamed from: m */
    public final String f344170m;

    /* renamed from: n */
    public final kotlinx.coroutines.flow.i2 f344171n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f344170m = "FinderLivePromotePollingController";
        this.f344171n = h3.a(Boolean.FALSE);
    }

    public final String N3() {
        return ah0.v.t(((zd2.x0) business(zd2.x0.class)).f444317q.getLong(0));
    }

    public final void O3(qx1 qx1Var, Boolean bool) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f344170m, "[startPollingPromoteInfo] enter, live = ".concat(N3()), null);
        k4 k4Var = k4.f304092a;
        nc.f334695h.f(10);
        ld2.u.d(this, null, null, new b2(this, qx1Var, bool, null), 3, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        StringBuilder sb6 = new StringBuilder("[onLiveStart] resp is null = ");
        sb6.append(v61Var == null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f344170m, sb6.toString(), null);
        ((g3) this.f344171n).i(Boolean.valueOf(v61Var != null));
    }
}
