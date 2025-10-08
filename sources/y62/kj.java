package y62;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.transition.AutoTransition;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import wq4.a42;
import wq4.b42;
import wq4.c42;
import wq4.v61;
import wq4.z32;

/* loaded from: classes9.dex */
public final class kj extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f431118m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f431119n;

    /* renamed from: o, reason: collision with root package name */
    public int f431120o;

    /* renamed from: p, reason: collision with root package name */
    public kotlinx.coroutines.q2 f431121p;

    /* renamed from: q, reason: collision with root package name */
    public final String f431122q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431118m = "Finder.LiveHeatController";
        this.f431122q = "finder_live_heat_tips.pag";
    }

    public static final void N3(kj kjVar) {
        ViewGroup viewGroup;
        Object obj = kjVar.f208501e;
        View view = obj instanceof View ? (View) obj : null;
        if (view == null || (viewGroup = (ViewGroup) view.findViewById(R.id.f41999i92)) == null) {
            return;
        }
        AutoTransition autoTransition = new AutoTransition();
        autoTransition.Z(300L);
        n5.g1.a(viewGroup, autoTransition);
    }

    public static final ViewGroup O3(kj kjVar) {
        ViewGroup viewGroup;
        Object obj = kjVar.f208501e;
        if ((obj instanceof View ? (View) obj : null) == null) {
            return null;
        }
        View viewP3 = kjVar.P3();
        if (viewP3 instanceof ViewStub) {
            View viewInflate = ((ViewStub) viewP3).inflate();
            if (!(viewInflate instanceof ViewGroup)) {
                return null;
            }
            viewGroup = (ViewGroup) viewInflate;
        } else {
            if (!(viewP3 instanceof ViewGroup)) {
                return null;
            }
            viewGroup = (ViewGroup) viewP3;
        }
        return viewGroup;
    }

    public final View P3() {
        View viewFindViewById;
        Object obj = this.f208501e;
        View view = obj instanceof View ? (View) obj : null;
        if (view == null) {
            return null;
        }
        if (md2.k4.f304092a.z1(view)) {
            ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.f42050ig1);
            if (viewGroup == null) {
                return null;
            }
            viewFindViewById = viewGroup.findViewById(R.id.i_o);
        } else {
            ViewGroup viewGroup2 = (ViewGroup) view.findViewById(R.id.f42002i95);
            if (viewGroup2 == null) {
                return null;
            }
            viewFindViewById = viewGroup2.findViewById(R.id.i_o);
        }
        return viewFindViewById;
    }

    public final void Q3() {
        boolean z16 = this.f431119n;
        String str = this.f431118m;
        if (z16 || !((zd2.v0) business(zd2.v0.class)).W4()) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "startPolling isPolling:" + this.f431119n + ", liveStarted:" + ((zd2.v0) business(zd2.v0.class)).W4(), null);
            return;
        }
        this.f431119n = true;
        com.tencent.mm.sdk.platformtools.m2.j(str, "startPolling", null);
        if (md2.k4.f304092a.A1()) {
            b42 b42Var = new b42();
            b42Var.set(0, nt0.w1.s());
            b42Var.set(1, Long.valueOf(((zd2.x0) business(zd2.x0.class)).f444313m));
            b42Var.set(2, np2.c.e(B3()));
            com.tencent.mm.sdk.platformtools.m2.j(str, "startPolling anchor, username:" + b42Var.getString(0) + ", object_id:" + ah0.v.t(b42Var.getLong(1)) + ", finder_username:" + b42Var.getString(2), null);
            qb2.nc ncVar = qb2.nc.f334681a;
            qb2.nc.f334695h.e(22, b42Var, new wi(this, c42.class), false);
            return;
        }
        z32 z32Var = new z32();
        z32Var.set(0, nt0.w1.s());
        z32Var.set(1, Long.valueOf(((zd2.x0) business(zd2.x0.class)).f444313m));
        z32Var.set(2, ((zd2.v0) business(zd2.v0.class)).f444185n);
        com.tencent.mm.sdk.platformtools.m2.j(str, "startPolling visitor, username:" + z32Var.getString(0) + ", object_id:" + ah0.v.t(z32Var.getLong(1)) + ", finder_username:" + z32Var.getString(2), null);
        qb2.nc ncVar2 = qb2.nc.f334681a;
        qb2.nc.f334695h.e(21, z32Var, new xi(this, a42.class), false);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        Q3();
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        Q3();
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        com.tencent.mm.sdk.platformtools.m2.j(this.f431118m, "stopPolling", null);
        this.f431119n = false;
        qb2.p9 p9Var = qb2.nc.f334695h;
        p9Var.f(22);
        p9Var.f(21);
        this.f431120o = 0;
        this.f431121p = null;
    }
}
