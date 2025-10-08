package wd2;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;
import com.tencent.mm.plugin.finder.live.view.b9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.nc;
import wq4.a04;
import wq4.jp1;
import wq4.xz3;

/* loaded from: classes3.dex */
public class o6 extends UIComponent {

    /* renamed from: d */
    public boolean f390997d;

    /* renamed from: e */
    public int f390998e;

    /* renamed from: f */
    public boolean f390999f;

    /* renamed from: g */
    public boolean f391000g;

    /* renamed from: h */
    public boolean f391001h;

    /* renamed from: i */
    public boolean f391002i;

    /* renamed from: m */
    public com.tencent.mm.ui.tools.z3 f391003m;

    /* renamed from: n */
    public v52.r2 f391004n;

    /* renamed from: o */
    public FinderLiveViewCallback f391005o;

    /* renamed from: p */
    public b9 f391006p;

    /* renamed from: q */
    public boolean f391007q;

    /* renamed from: r */
    public boolean f391008r;

    /* renamed from: s */
    public final oh5.g f391009s;

    /* renamed from: t */
    public Runnable f391010t;

    /* renamed from: u */
    public boolean f391011u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f391009s = oh5.h.a(new n6(this));
    }

    public final void B3(String str) {
        xd2.m mVarC;
        tb2.e eVar;
        xd2.n nVar = nc.D;
        LinkedList linkedList = (nVar == null || (mVarC = nVar.c()) == null || (eVar = mVarC.f422691e) == null) ? null : ((zd2.v0) eVar.a(zd2.v0.class)).f444160h6;
        if (linkedList != null) {
            xz3 xz3Var = new xz3();
            xz3Var.set(0, str);
            xz3Var.set(1, Long.valueOf(SystemClock.elapsedRealtime()));
            linkedList.add(xz3Var);
        }
    }

    public final boolean C3() {
        boolean booleanExtra = getIntent().getBooleanExtra("KEY_ENTER_LIVE_BACK_NEED_MINI_WINDOW", true);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorUIC", "backAndDismissMiniWindow:  leaveByBack=" + this.f391002i + " swipeBack=" + this.f391008r + " backNeedMiniWindow=" + booleanExtra, null);
        return (this.f391002i || this.f391008r) && !booleanExtra;
    }

    public final bc2.a D3() {
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout;
        FinderLiveViewCallback finderLiveViewCallback = this.f391005o;
        if (finderLiveViewCallback == null || (finderLiveVisitorPluginLayout = finderLiveViewCallback.f105655t.f378679e) == null) {
            return null;
        }
        return finderLiveVisitorPluginLayout.getIFinderLiveCommonAdapter();
    }

    public final Window E3() {
        return (Window) ((oh5.n) this.f391009s).getValue();
    }

    public final void F3(int i16, int i17) {
        Map mapK = ph5.c1.k(new oh5.l("live_share_type", Integer.valueOf(i16)), new oh5.l("live_share_type_count", Integer.valueOf(i17)));
        mapK.putAll(fe2.l5.f228148u1.a());
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("finder_live_room_share_event", null, mapK, 25561);
    }

    public final void G3() {
        nc ncVar = nc.f334681a;
        boolean z16 = false;
        if (!nc.f334689e) {
            tb2.e eVar = tb2.e.f363001m;
            if (eVar != null && ((zd2.c6) eVar.a(zd2.c6.class)).B) {
                z16 = true;
            }
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorUIC", "tryHideFloatBallWhenEnterPage current shoppingInMiniProgram", null);
            return;
        }
        b9.f109806v = toString();
        b9 b9Var = this.f391006p;
        if (b9Var != null) {
            b9Var.s2();
        }
        zh1.x xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da();
        if (xVarDa != null) {
            xVarDa.e0();
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorUIC", "tryHideFloatBallWhenEnterPage hideFloatBall", null);
    }

    public final void I3() {
        zh1.x xVarDa;
        if (!x8.D0(toString(), b9.f109806v)) {
            yc2.r4.f434488a.e();
            return;
        }
        tb2.e eVar = tb2.e.f363001m;
        zd2.v0 v0Var = eVar != null ? (zd2.v0) eVar.a(zd2.v0.class) : null;
        if (v0Var == null || v0Var.E1) {
            b9 b9Var = this.f391006p;
            if (b9Var != null) {
                b9Var.w2(false);
            }
        } else {
            b9 b9Var2 = this.f391006p;
            if (b9Var2 != null) {
                b9Var2.w2(true);
            }
            yc2.r4.f434488a.e();
        }
        nc ncVar = nc.f334681a;
        if (nc.W && (xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da()) != null) {
            xVarDa.m0();
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorUIC", "tryShowFloatBallWhenExitPage resumeFloatBall, gainFocus: " + nc.W, null);
    }

    public final void J3() throws JSONException {
        jp1 jp1Var;
        xd2.m data;
        LiveConfig liveConfig;
        oh5.f0 f0Var = null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorUIC", "uninitBusiness", null);
        this.f391001h = true;
        if (C3()) {
            tb2.e eVar = tb2.e.f363001m;
            zd2.v0 v0Var = eVar != null ? (zd2.v0) eVar.a(zd2.v0.class) : null;
            if (v0Var != null) {
                v0Var.E1 = false;
            }
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            yc2.t3 t3Var = yc2.t3.f434552g;
            p0Var.zf(t3Var);
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0.Qe((yc2.p0) mVarC, getContext(), t3Var, null, false, null, 28, null);
            qi0.c cVar = qi0.c.f337183a;
            ((com.tencent.mm.plugin.ball.service.d) qi0.c.f337184b.f337192a).f87720d.f87638h = null;
        }
        FinderLiveViewCallback finderLiveViewCallback = this.f391005o;
        if (finderLiveViewCallback != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", "[LiveLifecycle]onUninit " + finderLiveViewCallback, null);
            StringBuilder sb6 = new StringBuilder("ViewManagerRelease:");
            v52.u4 u4Var = finderLiveViewCallback.f105655t;
            sb6.append(u4Var.f378679e);
            sb6.append(" it.isManualClosed: ");
            FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = u4Var.f378679e;
            sb6.append(finderLiveVisitorPluginLayout != null ? Boolean.valueOf(finderLiveVisitorPluginLayout.isManualClosed()) : null);
            sb6.append(" liveId: ");
            FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout2 = u4Var.f378679e;
            sb6.append((finderLiveVisitorPluginLayout2 == null || (data = finderLiveVisitorPluginLayout2.getData()) == null || (liveConfig = data.f422690d) == null) ? null : Long.valueOf(liveConfig.f64540e));
            sb6.append(" activityFinish: ");
            Activity activity = u4Var.f378675a;
            sb6.append(activity.isFinishing());
            String string = sb6.toString();
            String str = u4Var.f378677c;
            com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
            u4Var.f378678d = true;
            FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout3 = u4Var.f378679e;
            if (finderLiveVisitorPluginLayout3 != null) {
                finderLiveVisitorPluginLayout3.checkMiniWindow();
                finderLiveVisitorPluginLayout3.unMount();
                if (finderLiveVisitorPluginLayout3.isManualClosed()) {
                    ni0.b.T1.a();
                } else {
                    tb2.e eVar2 = nc.E;
                    long j16 = (eVar2 == null || (jp1Var = ((zd2.x0) eVar2.a(zd2.x0.class)).f444317q) == null) ? 0L : jp1Var.getLong(0);
                    com.tencent.mm.sdk.platformtools.m2.j(str, "ViewManagerRelease curService bind liveId: " + j16, null);
                    ni0.b.T1.e(j16);
                }
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var == null && activity.isFinishing()) {
                ni0.b.T1.a();
            }
        }
        ((z90.r) ((aa0.x) bv4.n0.c(aa0.x.class))).getClass();
        o34.m.f316349a.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K3() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.o6.K3():void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b1f;
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0158  */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r13, int r14, android.content.Intent r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 476
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.o6.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        FinderLiveViewCallback finderLiveViewCallback = this.f391005o;
        if (finderLiveViewCallback != null) {
            FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = finderLiveViewCallback.f105655t.f378679e;
            zOnBackPress = finderLiveVisitorPluginLayout != null ? finderLiveVisitorPluginLayout.onBackPress() : false;
            if (!zOnBackPress) {
                finderLiveViewCallback.f105658w = true;
            }
        }
        if (!zOnBackPress) {
            this.f391002i = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorUIC", "[LiveLifecycle]onBackPressed " + this + ", ret:" + zOnBackPress + ", leaveByBack:" + this.f391002i, null);
        return zOnBackPress;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onBeforeFinish(Intent intent) throws JSONException {
        super.onBeforeFinish(intent);
        if (this.f390999f) {
            J3();
        } else {
            this.f391010t = new h6(this);
        }
        this.f391000g = true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout;
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorUIC", "[LiveLifecycle]onConfigurationChanged orientation:" + newConfig.orientation, null);
        super.onConfigurationChanged(newConfig);
        FinderLiveViewCallback finderLiveViewCallback = this.f391005o;
        if (finderLiveViewCallback == null || (finderLiveVisitorPluginLayout = finderLiveViewCallback.f105655t.f378679e) == null) {
            return;
        }
        finderLiveVisitorPluginLayout.onConfigurationChanged(newConfig);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:451:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:571:0x0704 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16, types: [java.lang.Object] */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r47) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1899
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.o6.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() throws JSONException {
        B3("onDestroy");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorUIC", "[LiveLifecycle]onDestroy " + this + ' ' + this.f391000g + ' ' + this.f390999f, null);
        if (!this.f391000g || !this.f390999f) {
            K3();
        }
        v52.r2 r2Var = this.f391004n;
        if (r2Var != null) {
            r2Var.onDetach();
        }
        b9 b9Var = this.f391006p;
        if (b9Var != null) {
            b9Var.r2();
        }
        ((xb0.h3) ((yb0.x2) bv4.n0.c(yb0.x2.class))).aa();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onNewIntent(Intent intent) {
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout;
        super.onNewIntent(intent);
        FinderLiveViewCallback finderLiveViewCallback = this.f391005o;
        if (finderLiveViewCallback == null || (finderLiveVisitorPluginLayout = finderLiveViewCallback.f105655t.f378679e) == null) {
            return;
        }
        finderLiveVisitorPluginLayout.onNewIntent(intent);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorUIC", "[LiveLifecycle]onPause " + this + ", " + this.f391010t, null);
        super.onPause();
        B3("onPause");
        this.f390999f = true;
        com.tencent.mm.ui.tools.z3 z3Var = this.f391003m;
        if (z3Var != null) {
            z3Var.d();
        }
        com.tencent.mm.ui.tools.z3 z3Var2 = this.f391003m;
        if (z3Var2 != null) {
            z3Var2.f197543b = null;
        }
        this.f391003m = null;
        Runnable runnable = this.f391010t;
        if (runnable != null) {
            runnable.run();
        }
        this.f391010t = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout;
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        FinderLiveViewCallback finderLiveViewCallback = this.f391005o;
        if (finderLiveViewCallback == null || (finderLiveVisitorPluginLayout = finderLiveViewCallback.f105655t.f378679e) == null) {
            return;
        }
        finderLiveVisitorPluginLayout.onRequestPermissionsResult(i16, permissions, grantResults);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRestoreInstanceState(Bundle bundle) {
        qb2.k4 k4Var;
        jp1 jp1Var;
        super.onRestoreInstanceState(bundle);
        qb2.j4 j4Var = qb2.k4.A;
        boolean z16 = false;
        if (bundle == null) {
            k4Var = null;
        } else {
            String string = bundle.getString("KEY_PARAMS_CONFIG_KEY");
            if (string == null) {
                string = "";
            }
            com.tencent.mm.sdk.platformtools.m2.o("Finder.FinderLiveBundle", "getFromBundle " + bundle.hashCode() + ", key:" + string, new Object[0]);
            k4Var = (qb2.k4) qb2.k4.B.get(string);
        }
        qb2.k4 k4VarA = j4Var.a(getIntent());
        tb2.e eVar = tb2.e.f363001m;
        long j16 = (eVar == null || (jp1Var = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q) == null) ? 0L : jp1Var.getLong(0);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorUIC", "[LiveLifecycle] onRestoreInstanceState " + this + " configProvider:" + k4VarA + " restoreConfigProvider:" + k4Var + " curLiveId:" + j16, null);
        if (k4VarA == null && j16 == 0 && k4Var != null) {
            LiveConfig liveConfigD = k4Var.d();
            if (liveConfigD != null && liveConfigD.f64540e == 0) {
                z16 = true;
            }
            if (z16) {
                return;
            }
            nc ncVar = nc.f334681a;
            xd2.n nVar = new xd2.n();
            nVar.h(k4Var);
            ncVar.d0(nVar);
            this.f391004n = new v52.r2(getContext());
            View viewFindViewById = getRootView().findViewById(R.id.fkh);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) viewFindViewById;
            View viewFindViewById2 = getRootView().findViewById(R.id.evz);
            kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            FinderLiveViewCallback finderLiveViewCallback = new FinderLiveViewCallback(refreshLoadMoreLayout, viewFindViewById2, (MMActivity) activity, getFragment(), this.f391004n, false, false, 64, null);
            v52.r2 r2Var = this.f391004n;
            if (r2Var != null) {
                r2Var.o(finderLiveViewCallback);
            }
            this.f391005o = finderLiveViewCallback;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws JSONException {
        View decorView;
        xd2.m mVarC;
        LiveConfig liveConfig;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorUIC", "[LiveLifecycle]onResume " + this + ',', null);
        yc2.z0 z0Var = yc2.z0.f434729a;
        String strValueOf = String.valueOf(getContext().hashCode());
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        String str = strC;
        JSONObject jSONObject = new JSONObject();
        nc ncVar = nc.f334681a;
        xd2.n nVar = nc.D;
        jSONObject.put("liveid", ah0.v.t((nVar == null || (mVarC = nVar.c()) == null || (liveConfig = mVarC.f422690d) == null) ? 0L : liveConfig.f64540e));
        z0Var.b(new yc2.y0(strValueOf, "65", "65", str, jSONObject));
        B3("onResume");
        Activity context = getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        Window window = context.getWindow();
        if (window != null && (decorView = window.getDecorView()) != null) {
            decorView.post(new m6(this));
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorUIC", "initBusiness", null);
        FinderLiveViewCallback finderLiveViewCallback = this.f391005o;
        if (finderLiveViewCallback != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", "[LiveLifecycle]onInit " + finderLiveViewCallback, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        StringBuilder sb6 = new StringBuilder("[LiveLifecycle] onSaveInstanceState ");
        sb6.append(this);
        sb6.append(" curData:");
        tb2.e eVar = tb2.e.f363001m;
        sb6.append(eVar != null ? (zd2.v0) eVar.a(zd2.v0.class) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorUIC", sb6.toString(), null);
        tb2.e eVar2 = tb2.e.f363001m;
        if (eVar2 != null) {
            zd2.x0 x0Var = (zd2.x0) eVar2.a(zd2.x0.class);
            ph0.g gVar = new ph0.g();
            gVar.f327125a = 1;
            gVar.f327127c = x0Var.f444317q.getLong(0);
            gVar.f327140p = x0Var.f444321u;
            gVar.f327135k = x0Var.f444313m;
            gVar.f327130f = ((zd2.v0) x0Var.business(zd2.v0.class)).f444185n;
            gVar.f327136l = ((zd2.v0) x0Var.business(zd2.v0.class)).L1;
            LiveConfig liveConfigA = gVar.a();
            liveConfigA.V = x0Var.f444310g;
            qb2.k4 k4Var = new qb2.k4();
            k4Var.f334544j.add(liveConfigA);
            nc ncVar = nc.f334681a;
            xd2.n nVar = nc.D;
            k4Var.f334560z = nVar != null ? nVar.f() : null;
            StringBuilder sb7 = new StringBuilder("checkstreamparams onSaveInstanceState ");
            a04 a04Var = k4Var.f334560z;
            sb7.append(a04Var != null ? Integer.valueOf(a04Var.hashCode()) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorUIC", sb7.toString(), null);
            qb2.k4.A.b(bundle, k4Var);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorUIC", "[LiveLifecycle]onStart " + this + ", activateUIKey:" + b9.f109806v, null);
        super.onStart();
        B3("onStart");
        G3();
        qi0.c cVar = qi0.c.f337183a;
        ((com.tencent.mm.plugin.ball.service.d) qi0.c.f337184b.f337192a).f87720d.f87638h = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorUIC", "[LiveLifecycle]onStop " + this + ", activateUIKey:" + b9.f109806v, null);
        super.onStop();
        yc2.z0.a(yc2.z0.f434729a, String.valueOf(getContext().hashCode()), null, 2, null);
        B3("onStop");
        I3();
    }
}
