package com.tencent.mm.plugin.finder.live.component;

import aa0.x;
import ah0.v;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FinderLiveStartOtherActivityEvent;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.plugin.finder.live.view.b9;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.plugin.finder.live.view.t1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.qk;
import com.tencent.mm.ui.tools.z3;
import cv0.c;
import de2.y2;
import de2.z2;
import dz0.d2;
import dz0.pa;
import g70.f;
import h70.j;
import ji1.h0;
import kotlin.jvm.internal.o;
import md2.k4;
import o32.g;
import o34.m;
import oh5.n;
import org.json.JSONObject;
import p62.w1;
import p62.z1;
import pp4.u;
import qb2.nc;
import rg0.j1;
import s3.h;
import tb2.e;
import td2.a;
import th0.q;
import wq4.lr1;
import wq4.rv1;
import x52.nl;
import xb0.h3;
import yb0.x2;
import z90.r;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public class FinderLiveAnchorUIC extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final String f105688d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f105689e;

    /* renamed from: f, reason: collision with root package name */
    public k0 f105690f;

    /* renamed from: g, reason: collision with root package name */
    public z3 f105691g;

    /* renamed from: h, reason: collision with root package name */
    public b9 f105692h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f105693i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f105694m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f105695n;

    /* renamed from: o, reason: collision with root package name */
    public final FinderLiveAnchorUIC$liveStartOtherActivityEventListener$1 f105696o;

    /* renamed from: p, reason: collision with root package name */
    public Runnable f105697p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f105698q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.finder.live.component.FinderLiveAnchorUIC$liveStartOtherActivityEventListener$1] */
    public FinderLiveAnchorUIC(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
        this.f105688d = "MicroMsg.FinderLiveAnchorWithoutAffinityUI";
        final b0 b0Var = b0.f50648d;
        this.f105696o = new IListener<FinderLiveStartOtherActivityEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.live.component.FinderLiveAnchorUIC$liveStartOtherActivityEventListener$1
            {
                this.__eventId = -437996325;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderLiveStartOtherActivityEvent event = (FinderLiveStartOtherActivityEvent) iEvent;
                o.g(event, "event");
                this.f105699d.f105695n = true;
                return true;
            }
        };
    }

    public k0 B3() {
        AppCompatActivity activity = getActivity();
        o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        return new t1((MMActivity) activity, getFragment(), null);
    }

    public void C3() {
        if (getActivity() instanceof MMActivity) {
            AppCompatActivity activity = getActivity();
            o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) activity).setSelfNavigationBarVisible(8);
        }
        getContext().getWindow().addFlags(2097280);
        getContext().getWindow().addFlags(67108864);
        getContext().getWindow().clearFlags(1024);
        getContext().getWindow().clearFlags(512);
        getContext().getWindow().clearFlags(67108864);
        if (getContext().getResources().getConfiguration().orientation == 2) {
            getContext().getWindow().getDecorView().setSystemUiVisibility(7942);
            getContext().getWindow().addFlags(1024);
        } else {
            getContext().getWindow().getDecorView().setSystemUiVisibility(1792);
        }
        getContext().getWindow().addFlags(Integer.MIN_VALUE);
        getContext().getWindow().setStatusBarColor(0);
        getContext().getWindow().setNavigationBarColor(0);
        getContext().getWindow().setFormat(-3);
        getContext().getWindow().setSoftInputMode(51);
    }

    public final void D3() {
        b9.f109806v = toString();
        b9 b9Var = this.f105692h;
        if (b9Var != null) {
            b9Var.s2();
        }
        h0.a(true, false, true);
        m2.j(this.f105688d, "tryHideFloatBallWhenEnterPage hideFloatBall", null);
    }

    public void E3() {
        if (x8.D0(b9.f109806v, toString())) {
            e eVar = nc.E;
            boolean z16 = false;
            if (eVar != null && ((v0) eVar.a(v0.class)).E1) {
                e eVar2 = nc.E;
                if (!(eVar2 != null && ((v0) eVar2.a(v0.class)).W4())) {
                    if (!(((Number) ((g) ((n) nl.K5).getValue()).p()).intValue() == 1 && !this.f105695n)) {
                        return;
                    }
                }
                e eVar3 = nc.E;
                if (eVar3 != null && !((v0) eVar3.a(v0.class)).Q4()) {
                    z16 = true;
                }
                if (z16) {
                    b9 b9Var = this.f105692h;
                    if (b9Var != null) {
                        b9Var.F1();
                    }
                    if (((f) ((j) n0.c(j.class))).ya(getContext())) {
                        h0.b();
                    }
                    m2.j(this.f105688d, "tryShowFloatBallWhenExitPage resumeFloatBall", null);
                }
            }
        }
    }

    public final void F3() {
        m2.j(this.f105688d, "[LiveLifecycler]uninitBusiness " + this, null);
        k0 k0Var = this.f105690f;
        if (k0Var != null) {
            k0Var.unMount();
        }
        ((r) ((x) n0.c(x.class))).getClass();
        m.f316349a.b();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.aym;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        k0 k0Var = this.f105690f;
        if (k0Var != null) {
            k0Var.onActivityResult(i16, i17, intent);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        m2.j(this.f105688d, "[LiveLifecycler]onBackPressed " + this, null);
        k0 k0Var = this.f105690f;
        if (k0Var != null) {
            return k0Var.onBackPress();
        }
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onBeforeFinish(Intent intent) {
        super.onBeforeFinish(intent);
        if (this.f105693i) {
            F3();
        } else {
            this.f105697p = new w1(this);
        }
        this.f105694m = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [org.json.JSONObject] */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        m2.j(this.f105688d, "onConfigurationChanged newConfig:" + newConfig, null);
        k4 k4Var = k4.f304092a;
        if ((k4.f304096e && oj.A()) || qk.e()) {
            k0 k0Var = this.f105690f;
            t1 t1Var = k0Var instanceof t1 ? (t1) k0Var : null;
            if (t1Var != null) {
                de2.k4 liveStartUIC = t1Var.getLiveStartUIC();
                liveStartUIC.getClass();
                a aVar = liveStartUIC.f389172c;
                if (aVar != null) {
                    JSONObject fullSEIData = aVar.getFullSEIData();
                    JSONObject jSONObject = liveStartUIC.f210449o0;
                    q qVar = liveStartUIC.f389174e;
                    objValueOf = Boolean.valueOf(k0.notifySEIMicUserChange$default(aVar, fullSEIData, jSONObject, qVar != null ? qVar.S0() : null, true, null, 16, null));
                }
                if (qk.e()) {
                    v.V(new y2(liveStartUIC));
                } else if (o.b(objValueOf, Boolean.TRUE)) {
                    v.V(new z2(liveStartUIC));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:215:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x07cc  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0818  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0879  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x08fe  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0941  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0983  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x09c5  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x09f4  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x05b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015e  */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r33) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 2857
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.component.FinderLiveAnchorUIC.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        m2.j(this.f105688d, "[LiveLifecycler]onDestroy " + this, null);
        dead();
        b9 b9Var = this.f105692h;
        if (b9Var != null) {
            b9Var.r2();
        }
        if (!this.f105694m && !this.f105698q) {
            F3();
            this.f105698q = true;
        }
        ((h3) ((x2) n0.c(x2.class))).aa();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onNewIntent(Intent intent) {
        m2.j(this.f105688d, "[LiveLifecycler]onNewIntent " + this, null);
        super.onNewIntent(intent);
        k0 k0Var = this.f105690f;
        if (k0Var != null) {
            k0Var.onNewIntent(intent);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        m2.j(this.f105688d, "[LiveLifecycler]onPause " + this, null);
        super.onPause();
        z3 z3Var = this.f105691g;
        if (z3Var != null) {
            z3Var.d();
        }
        k0 k0Var = this.f105690f;
        if (k0Var != null) {
            k0Var.pause();
        }
        this.f105693i = true;
        Runnable runnable = this.f105697p;
        if (runnable != null) {
            runnable.run();
        }
        this.f105697p = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        m2.j(this.f105688d, "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(grantResults[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 64 || grantResults[0] == 0 || h.e(getActivity(), "android.permission.ACCESS_FINE_LOCATION")) {
            return;
        }
        Object objL = j1.u().d().l(274436, null);
        if (c.f(objL instanceof String ? (String) objL : null)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((f) ((j) n0.c(j.class))).getClass();
        if (jCurrentTimeMillis - u.f("android.permission.ACCESS_FINE_LOCATION", 64) < 300) {
            j jVar = (j) n0.c(j.class);
            Activity context = getContext();
            ((f) jVar).getClass();
            u.g(context);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        String str = this.f105688d;
        m2.j(str, "[LiveLifecycler]onResume " + this, null);
        this.f105695n = false;
        k0 k0Var = this.f105690f;
        if (k0Var != null) {
            k0Var.resume();
        }
        k0 k0Var2 = this.f105690f;
        if (k0Var2 != null) {
            k0Var2.post(new z1(this));
        }
        m2.j(str, "[LiveLifecycler]initBusiness " + this, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        StringBuilder sb6 = new StringBuilder("[LiveLifecycle] onSaveInstanceState ");
        sb6.append(this);
        sb6.append(" curData:");
        nc ncVar = nc.f334681a;
        sb6.append(nc.E);
        m2.j(this.f105688d, sb6.toString(), null);
        e eVar = e.f363001m;
        if (eVar != null) {
            x0 x0Var = (x0) eVar.a(x0.class);
            ph0.g gVar = new ph0.g();
            gVar.f327125a = 0;
            gVar.f327127c = x0Var.f444317q.getLong(0);
            gVar.f327140p = x0Var.f444321u;
            gVar.f327135k = x0Var.f444313m;
            gVar.f327130f = ((v0) x0Var.business(v0.class)).f444185n;
            gVar.f327136l = ((v0) x0Var.business(v0.class)).L1;
            LiveConfig liveConfigA = gVar.a();
            qb2.k4 k4Var = new qb2.k4();
            k4Var.f334544j.add(liveConfigA);
            qb2.k4.A.b(bundle, k4Var);
            if (bundle != null) {
                rv1 rv1Var = k4Var.f334535a;
                bundle.putByteArray("KEY_PARAMS_NOTICE", rv1Var != null ? rv1Var.toByteArray() : null);
            }
            if (bundle != null) {
                lr1 lr1Var = k4Var.f334536b;
                bundle.putByteArray("KEY_PARAMS_LIVE_TASK_INFO", lr1Var != null ? lr1Var.toByteArray() : null);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        m2.j(this.f105688d, "[LiveLifecycler]onStart " + this + ", activateUIKey:" + b9.f109806v, null);
        super.onStart();
        k0 k0Var = this.f105690f;
        if (k0Var != null) {
            k0Var.start();
        }
        D3();
        ((d2) ((pa) n0.c(pa.class))).mc();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        m2.j(this.f105688d, "[LiveLifecycler]onStop " + this + ", activateUIKey:" + b9.f109806v, null);
        super.onStop();
        if (x8.D0(b9.f109806v, toString())) {
            k0 k0Var = this.f105690f;
            if (k0Var != null) {
                k0Var.stop();
            }
            E3();
        }
    }
}
