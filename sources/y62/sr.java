package y62;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.ld0;
import com.tencent.mm.ui.MMActivity;
import java.util.List;
import wq4.g21;
import wq4.v61;

/* loaded from: classes.dex */
public final class sr extends d72.b implements d72.e {

    /* renamed from: o, reason: collision with root package name */
    public static final List f431729o = ph5.c0.i(1, 2, 4, 8, 16, 256);

    /* renamed from: p, reason: collision with root package name */
    public static final List f431730p = ph5.c0.i(2, 4);

    /* renamed from: q, reason: collision with root package name */
    public static final List f431731q = ph5.c0.i(1, 8);

    /* renamed from: m, reason: collision with root package name */
    public final String f431732m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f431733n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431732m = "Finder.JoinLivePreloadController";
    }

    public final void N3(boolean z16) {
        ld0 ld0Var;
        zn znVar;
        Context context;
        Context context2;
        Context context3;
        k72.f fVar;
        Intent intent;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        Context context4 = k0Var != null ? k0Var.getContext() : null;
        MMActivity mMActivity = context4 instanceof MMActivity ? (MMActivity) context4 : null;
        int intExtra = (mMActivity == null || (intent = mMActivity.getIntent()) == null) ? 0 : intent.getIntExtra("FunctionGuideAction", 0);
        if (intExtra == 0) {
            return;
        }
        String str = this.f431732m;
        com.tencent.mm.sdk.platformtools.m2.j(str, "actionType " + intExtra, null);
        if (((zd2.v0) business(zd2.v0.class)).Q && !f431730p.contains(Integer.valueOf(intExtra))) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "isAssistant: " + ((zd2.v0) business(zd2.v0.class)).Q, null);
            return;
        }
        md2.k4 k4Var = md2.k4.f304092a;
        if (k4Var.A1() && !f431729o.contains(Integer.valueOf(intExtra))) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "error actionType: " + intExtra, null);
            return;
        }
        if (((zd2.v0) business(zd2.v0.class)).P4() && !f431731q.contains(Integer.valueOf(intExtra))) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "error live before actionType: " + intExtra, null);
            return;
        }
        boolean z17 = true;
        if (intExtra == 1) {
            com.tencent.mm.plugin.finder.live.plugin.p5 p5Var = (com.tencent.mm.plugin.finder.live.plugin.p5) E3(com.tencent.mm.plugin.finder.live.plugin.p5.class);
            if (p5Var != null) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("PARAM_FINDER_LIVE_SHOW_FANS_MODIFY", true);
                p5Var.t1(bundle);
            }
            O3();
            return;
        }
        if (intExtra == 2) {
            if (z16) {
                if (k4Var.A1()) {
                    com.tencent.mm.plugin.finder.live.plugin.s3 s3Var = (com.tencent.mm.plugin.finder.live.plugin.s3) E3(com.tencent.mm.plugin.finder.live.plugin.s3.class);
                    if (s3Var != null) {
                        s3Var.A.k();
                    }
                } else if (((zd2.v0) business(zd2.v0.class)).Q && (ld0Var = (ld0) E3(ld0.class)) != null && (znVar = (zn) ld0Var.I.f111400e.T0(zn.class)) != null) {
                    znVar.P3();
                }
                O3();
                return;
            }
            return;
        }
        if (intExtra == 4) {
            if (z16) {
                if (((zd2.v0) business(zd2.v0.class)).O5 != null) {
                    cp2.k0 k0Var2 = (cp2.k0) E3(cp2.k0.class);
                    if (k0Var2 != null) {
                        k0Var2.v1();
                    }
                } else {
                    zd2.x0 x0Var = (zd2.x0) business(zd2.x0.class);
                    com.tencent.mm.plugin.finder.live.view.k0 k0Var3 = qb2.nc.f334687d;
                    if (k0Var3 != null && (context = k0Var3.getContext()) != null) {
                        k4Var.o1(context, x0Var.f444317q.getLong(0), x0Var.f444313m, x0Var.f444321u, ((zd2.v0) business(zd2.v0.class)).f444185n);
                    }
                }
                O3();
                return;
            }
            return;
        }
        if (intExtra == 8) {
            if (((zd2.v0) business(zd2.v0.class)).P4()) {
                if (k4Var.U1(qb2.nc.E)) {
                    ((zd2.v6) business(zd2.v6.class)).f444274g.postValue(new zd2.s6(true, null, 2, null));
                } else {
                    com.tencent.mm.plugin.finder.live.view.k0 k0Var4 = qb2.nc.f334687d;
                    if (k0Var4 != null && (context3 = k0Var4.getContext()) != null) {
                        tw4.u7.h(context3, context3.getResources().getString(R.string.dk8));
                    }
                }
                O3();
                return;
            }
            if (z16) {
                if (((zd2.v0) business(zd2.v0.class)).a4()) {
                    ((zd2.v6) business(zd2.v6.class)).f444274g.postValue(new zd2.s6(true, null, 2, null));
                } else {
                    com.tencent.mm.plugin.finder.live.view.k0 k0Var5 = qb2.nc.f334687d;
                    if (k0Var5 != null && (context2 = k0Var5.getContext()) != null) {
                        tw4.u7.h(context2, context2.getResources().getString(R.string.dk8));
                    }
                }
                O3();
                return;
            }
            return;
        }
        if (intExtra == 16) {
            boolean zO = ((zd2.x0) business(zd2.x0.class)).M3() ? ((zd2.g2) business(zd2.g2.class)).f443795q : rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_ACCOUNT_LIVE_HAS_SING_SONG_ABILITY_SETTING_BOOLEAN_SYNC, false);
            boolean z18 = ((Number) x52.nl.f420402a.j().p()).intValue() == 1;
            if (!zO && !z18) {
                z17 = false;
            }
            if (z17 && (fVar = (k72.f) controller(k72.f.class)) != null) {
                fVar.S3(false);
            }
            O3();
            return;
        }
        if (intExtra != 256) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "MMFinderLiveFunctionGuideType_GiftActivity, isAnchor:" + k4Var.A1(), null);
        if (k4Var.A1()) {
            com.tencent.mm.plugin.finder.live.view.k0 k0Var6 = qb2.nc.f334687d;
            Context context5 = k0Var6 != null ? k0Var6.getContext() : null;
            MMActivity mMActivity2 = context5 instanceof MMActivity ? (MMActivity) context5 : null;
            if (mMActivity2 == null) {
                return;
            }
            tb2.e liveRoomData = getStore().getLiveRoomData();
            com.tencent.mm.sdk.platformtools.m2.j(str, "MMFinderLiveFunctionGuideType_GiftActivity", null);
            ld2.u.p(this, null, null, new qr(mMActivity2, liveRoomData, null), 3, null);
        }
        O3();
    }

    public final void O3() {
        Intent intent;
        qb2.nc ncVar = qb2.nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        Context context = k0Var != null ? k0Var.getContext() : null;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity == null || (intent = mMActivity.getIntent()) == null) {
            return;
        }
        intent.removeExtra("FunctionGuideAction");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onFloatMode() {
        super.onFloatMode();
        this.f431733n = true;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveMsg(g21 g21Var) {
        super.onLiveMsg(g21Var);
        ah0.v.V(new rr(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        N3(false);
    }

    @Override // d72.e
    public void onNewIntent(Intent intent) {
        N3(false);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onNormalMode() {
        super.onNormalMode();
        if (this.f431733n) {
            N3(false);
            this.f431733n = false;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        if (((zd2.v0) business(zd2.v0.class)).P4()) {
            N3(false);
        }
    }
}
