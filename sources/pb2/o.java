package pb2;

import ah0.v;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import d72.c0;
import kotlinx.coroutines.flow.g3;
import ld2.u;
import md2.k4;
import wq4.v61;
import wq4.ws1;
import wq4.xa4;
import wq4.xs1;
import y62.fl;
import y62.ok;
import zd2.g6;
import zd2.n4;
import zd2.r4;
import zd2.s4;

/* loaded from: classes3.dex */
public final class o extends d72.b implements nb2.a, h72.n {

    /* renamed from: m */
    public final String f326379m;

    /* renamed from: n */
    public ViewGroup f326380n;

    /* renamed from: o */
    public ViewGroup f326381o;

    /* renamed from: p */
    public mb2.b f326382p;

    /* renamed from: q */
    public mb2.c f326383q;

    /* renamed from: r */
    public c0 f326384r;

    /* renamed from: s */
    public final ob2.c f326385s;

    /* renamed from: t */
    public g6 f326386t;

    /* renamed from: u */
    public boolean f326387u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f326379m = "MilestoneBannerController_" + hashCode();
        this.f326385s = new ob2.c(store, store.getLiveRoomData());
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N3(wq4.ws1 r9) {
        /*
            r8 = this;
            if (r9 == 0) goto L7a
            int r0 = r9.f413674g
            r1 = 1
            boolean r0 = ah0.v.y(r0, r1)
            r2 = 0
            if (r0 == 0) goto L2a
            java.lang.String r0 = r9.f413671d
            if (r0 != 0) goto L12
            java.lang.String r0 = ""
        L12:
            md2.j4 r3 = md2.j4.f304079a
            r3.E()
            md2.k4 r3 = md2.k4.f304092a
            com.tencent.mm.sdk.platformtools.r4 r3 = r3.L0()
            java.lang.String r4 = "milestone_"
            java.lang.String r0 = r4.concat(r0)
            boolean r0 = r3.getBoolean(r0, r2)
            if (r0 == 0) goto L2a
            goto L2b
        L2a:
            r1 = r2
        L2b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "checkShowLotteryResult hasLottery: "
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r2 = " ext_flag: "
            r0.append(r2)
            int r2 = r9.f413674g
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r2 = 0
            java.lang.String r3 = r8.f326379m
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            if (r1 != 0) goto L7a
            int r0 = r9.f413674g
            if (r0 <= 0) goto L7a
            zd2.g6 r0 = new zd2.g6
            zd2.h6 r2 = zd2.h6.f443823g
            pb2.b r3 = new pb2.b
            r3.<init>(r8, r9)
            pb2.c r4 = new pb2.c
            r4.<init>(r8)
            r5 = 0
            r6 = 8
            r7 = 0
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            java.lang.Class<zd2.o6> r9 = zd2.o6.class
            androidx.lifecycle.c1 r9 = r8.business(r9)
            zd2.o6 r9 = (zd2.o6) r9
            r9.getClass()
            zd2.j6 r1 = new zd2.j6
            r1.<init>(r9, r0)
            ah0.v.V(r1)
            r8.f326386t = r0
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pb2.o.N3(wq4.ws1):void");
    }

    public final mb2.b O3() {
        mb2.b bVar = this.f326382p;
        if (bVar == null) {
            ViewGroup viewGroup = this.f326380n;
            bVar = viewGroup != null ? new mb2.b(viewGroup, this) : null;
        }
        this.f326382p = bVar;
        return bVar;
    }

    public final mb2.c P3() {
        mb2.c cVar = this.f326383q;
        if (cVar == null) {
            ViewGroup viewGroup = this.f326380n;
            cVar = viewGroup != null ? new mb2.c(viewGroup, this) : null;
        }
        this.f326383q = cVar;
        return cVar;
    }

    public final boolean Q3() {
        Context context;
        View view;
        mb2.b bVar = this.f326382p;
        if (bVar == null || (view = bVar.f303748a) == null || (context = view.getContext()) == null) {
            context = a3.f181960a;
        }
        return oj.Q() && (oj.P(context) || oj.O(context.getContentResolver()));
    }

    public void R3() {
        ws1 ws1Var;
        n4 n4VarC3 = ((r4) business(r4.class)).C3();
        String str = (n4VarC3 == null || (ws1Var = n4VarC3.f443958d) == null) ? null : ws1Var.f413671d;
        m2.j(this.f326379m, "onBubbleClick currentLotteryId: " + str, null);
        if (k4.f304092a.A1()) {
            T3(null);
        } else {
            T3(str);
        }
    }

    public final void S3(ok okVar, ws1 ws1Var, di5.l lVar) {
        ViewGroup viewGroup = this.f326381o;
        Context context = viewGroup != null ? viewGroup.getContext() : null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        boolean zIsDestroyed = activity != null ? activity.isDestroyed() : false;
        String str = this.f326379m;
        s4.a(ws1Var, str, "showLotteryResult source: " + okVar);
        if (zIsDestroyed) {
            m2.j(str, "showLotteryResult page isDestroyed", null);
            return;
        }
        fl flVar = (fl) controller(fl.class);
        if (flVar != null) {
            flVar.N3();
        }
        String str2 = ws1Var.f413671d;
        m2.j("FinderLiveMilestoneUtil", "recordCardOpenLottery lottery: " + str2, null);
        k4.f304092a.L0().putBoolean("milestone_" + str2, true);
        if (ws1Var.f413674g > 0) {
            u.p(this, null, null, new m(this, okVar, ws1Var, lVar, null), 3, null);
        }
    }

    public final void T3(String str) {
        if (I3() && !Q3() && !oj.a0()) {
            K3(new n(this, str));
            return;
        }
        fl flVar = (fl) controller(fl.class);
        if (flVar != null) {
            flVar.R3(str);
        }
    }

    public final void U3(xs1 xs1Var) {
        xa4 xa4Var;
        xa4 xa4Var2;
        n4 n4VarC3 = ((r4) business(r4.class)).C3();
        ws1 ws1Var = n4VarC3 != null ? n4VarC3.f443958d : null;
        if (xs1Var == null && ws1Var == null) {
            c0 c0Var = this.f326384r;
            if (c0Var != null) {
                c0Var.c(8);
                return;
            }
            return;
        }
        if ((ws1Var == null || (xa4Var2 = ws1Var.f413672e) == null || xa4Var2.f414163g != 1) ? false : true) {
            return;
        }
        if (((ws1Var == null || (xa4Var = ws1Var.f413672e) == null || xa4Var.f414163g != 2) ? false : true) || xs1Var == null) {
            return;
        }
        mb2.b bVarO3 = O3();
        if (bVarO3 != null) {
            String str = xs1Var.f414608e;
            if (str == null) {
                str = "";
            }
            bVarO3.f303751d.setText(str);
        }
        mb2.b bVarO32 = O3();
        if (bVarO32 != null) {
            bVarO32.f303750c.setVisibility(0);
        }
        mb2.c cVarP3 = P3();
        if (cVarP3 != null) {
            cVarP3.f303754f.setVisibility(8);
        }
        c0 c0Var2 = this.f326384r;
        if (c0Var2 != null) {
            c0Var2.c(0);
        }
    }

    @Override // h72.n
    public void j0(n4 data, boolean z16, boolean z17, boolean z18) {
        kotlin.jvm.internal.o.g(data, "data");
        v.V(new k(z16, data, this, z17, z18));
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        u.d(this, null, null, new e(this, null), 3, null);
        u.d(this, null, null, new g(this, null), 3, null);
        u.d(this, null, null, new i(this, null), 3, null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        this.f326385s.b("onDestroy");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        if (this.f326387u) {
            R3();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStartFromWindow() {
        ws1 ws1Var = (ws1) ((g3) ((r4) business(r4.class)).f444054i).getValue();
        if (ws1Var != null) {
            StringBuilder sb6 = new StringBuilder("onLiveStartFromWindow status: ");
            xa4 xa4Var = ws1Var.f413672e;
            sb6.append(xa4Var != null ? Integer.valueOf(xa4Var.f414163g) : null);
            sb6.append(" id: ");
            sb6.append(ws1Var.f413671d);
            m2.j(this.f326379m, sb6.toString(), null);
            xa4 xa4Var2 = ws1Var.f413672e;
            boolean z16 = false;
            if (xa4Var2 != null && xa4Var2.f414163g == 3) {
                z16 = true;
            }
            if (z16) {
                N3(ws1Var);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        Intent intent;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        this.f326380n = (ViewGroup) pluginLayout.findViewById(R.id.fb3);
        this.f326381o = (ViewGroup) pluginLayout.findViewById(R.id.evm);
        ViewGroup viewGroup = this.f326380n;
        if (viewGroup != null) {
            c0 c0Var = new c0(viewGroup, this);
            this.f326384r = c0Var;
            this.f208505i = new l(c0Var);
        }
        c0 c0Var2 = this.f326384r;
        if (c0Var2 != null) {
            c0Var2.c(8);
        }
        ws1 ws1Var = (ws1) ((g3) ((r4) business(r4.class)).f444054i).getValue();
        if (ws1Var != null) {
            this.f326385s.a(ws1Var);
        }
        xs1 xs1Var = (xs1) ((g3) ((r4) business(r4.class)).f444052g).getValue();
        if (xs1Var != null) {
            U3(xs1Var);
        }
        ViewGroup viewGroup2 = this.f326381o;
        Integer numValueOf = null;
        Context context = viewGroup2 != null ? viewGroup2.getContext() : null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && (intent = activity.getIntent()) != null) {
            numValueOf = Integer.valueOf(intent.getIntExtra("KEY_PARAMS_DO_ACTION", 0));
        }
        if (numValueOf != null && numValueOf.intValue() == 12) {
            this.f326387u = true;
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        Intent intent;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        if (this.f326387u) {
            ViewGroup viewGroup = this.f326381o;
            Context context = viewGroup != null ? viewGroup.getContext() : null;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null && (intent = activity.getIntent()) != null) {
                intent.putExtra("KEY_PARAMS_DO_ACTION", 0);
            }
            this.f326387u = false;
        }
        this.f326382p = null;
        this.f326383q = null;
        this.f326380n = null;
        this.f326381o = null;
        this.f326384r = null;
    }
}
