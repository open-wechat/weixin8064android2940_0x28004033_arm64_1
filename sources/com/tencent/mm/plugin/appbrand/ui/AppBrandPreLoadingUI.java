package com.tencent.mm.plugin.appbrand.ui;

import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import android.view.Window;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityCloseBeforeReadyStruct;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import com.tencent.mm.plugin.appbrand.service.AppBrandUIEnterAnimationCompleteEvent;
import com.tencent.mm.plugin.appbrand.service.AppBrandUIFinishEvent;
import com.tencent.mm.plugin.secdata.ui.MMSecDataFragmentActivity;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@tw4.a(7)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ui/AppBrandPreLoadingUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataFragmentActivity;", "", "<init>", "()V", "AppBrandUIEnterAnimationCompleteEventListener", "AppBrandUIFinishEventListener", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class AppBrandPreLoadingUI extends MMSecDataFragmentActivity {
    public static final /* synthetic */ ki5.v[] B = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(AppBrandPreLoadingUI.class, "isForeground", "isForeground()Z", 0))};
    public final oh5.g A;

    /* renamed from: m, reason: collision with root package name */
    public l91.j f84159m;

    /* renamed from: p, reason: collision with root package name */
    public Intent f84162p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f84163q;

    /* renamed from: s, reason: collision with root package name */
    public boolean f84165s;

    /* renamed from: t, reason: collision with root package name */
    public AppBrandUIEnterAnimationCompleteEventListener f84166t;

    /* renamed from: u, reason: collision with root package name */
    public AppBrandUIFinishEventListener f84167u;

    /* renamed from: x, reason: collision with root package name */
    public WxaAttributes$WxaVersionInfo f84170x;

    /* renamed from: y, reason: collision with root package name */
    public l91.e f84171y;

    /* renamed from: i, reason: collision with root package name */
    public String f84158i = "";

    /* renamed from: n, reason: collision with root package name */
    public final gi5.d f84160n = new k6(Boolean.TRUE, this);

    /* renamed from: o, reason: collision with root package name */
    public int f84161o = -1;

    /* renamed from: r, reason: collision with root package name */
    public String f84164r = "";

    /* renamed from: v, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.report.model.l0 f84168v = new com.tencent.mm.plugin.appbrand.report.model.l0();

    /* renamed from: w, reason: collision with root package name */
    public String f84169w = "";

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f84172z = oh5.h.a(new m6(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ui/AppBrandPreLoadingUI$AppBrandUIEnterAnimationCompleteEventListener;", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/plugin/appbrand/service/AppBrandUIEnterAnimationCompleteEvent;", "<init>", "(Lcom/tencent/mm/plugin/appbrand/ui/AppBrandPreLoadingUI;)V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes6.dex */
    public final class AppBrandUIEnterAnimationCompleteEventListener extends IListener<AppBrandUIEnterAnimationCompleteEvent> {
        public AppBrandUIEnterAnimationCompleteEventListener() {
            super(com.tencent.mm.app.b0.f50648d);
            this.__eventId = 551436157;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            AppBrandUIEnterAnimationCompleteEvent event = (AppBrandUIEnterAnimationCompleteEvent) iEvent;
            kotlin.jvm.internal.o.g(event, "event");
            com.tencent.mm.plugin.appbrand.service.i0 i0Var = event.f83449g;
            String str = i0Var.f83509a;
            StringBuilder sb6 = new StringBuilder("AppBrandUIEnterAnimationCompleteEvent.callback: eventHash=");
            sb6.append(event.hashCode());
            sb6.append(", targetUiName = ");
            AppBrandPreLoadingUI appBrandPreLoadingUI = AppBrandPreLoadingUI.this;
            sb6.append(appBrandPreLoadingUI.f84169w);
            sb6.append(", received = ");
            sb6.append(str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandPreLoadingUI", sb6.toString(), null);
            if (!kotlin.jvm.internal.o.b(appBrandPreLoadingUI.f84169w, i0Var.f83509a)) {
                return false;
            }
            appBrandPreLoadingUI.finish();
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ui/AppBrandPreLoadingUI$AppBrandUIFinishEventListener;", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/plugin/appbrand/service/AppBrandUIFinishEvent;", "<init>", "(Lcom/tencent/mm/plugin/appbrand/ui/AppBrandPreLoadingUI;)V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes6.dex */
    public final class AppBrandUIFinishEventListener extends IListener<AppBrandUIFinishEvent> {
        public AppBrandUIFinishEventListener() {
            super(com.tencent.mm.app.b0.f50648d);
            this.__eventId = 1492455567;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            AppBrandUIFinishEvent event = (AppBrandUIFinishEvent) iEvent;
            kotlin.jvm.internal.o.g(event, "event");
            StringBuilder sb6 = new StringBuilder("AppBrandUIFinishEvent.callback: eventHash=");
            sb6.append(event.hashCode());
            sb6.append(", targetUiName=");
            AppBrandPreLoadingUI appBrandPreLoadingUI = AppBrandPreLoadingUI.this;
            sb6.append(appBrandPreLoadingUI.f84169w);
            sb6.append(", received=");
            com.tencent.mm.plugin.appbrand.service.j0 j0Var = event.f83450g;
            sb6.append(j0Var != null ? j0Var.f83519a : null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandPreLoadingUI", sb6.toString(), null);
            if (!ym5.l.c(appBrandPreLoadingUI.f84169w, j0Var != null ? j0Var.f83519a : null)) {
                return false;
            }
            appBrandPreLoadingUI.finish();
            return false;
        }
    }

    public AppBrandPreLoadingUI() {
        oh5.h.a(new j6(this));
        this.A = oh5.h.b(oh5.i.f319904e, new l6(this));
    }

    public final void T6(Intent intent, String str) {
        SparseArray sparseArray;
        l91.j jVar;
        String stringExtra = intent.getStringExtra("MicroMsg.AppBrandPreLoadingLogic.icon");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = intent.getStringExtra("MicroMsg.AppBrandPreLoadingLogic.name");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        String stringExtra3 = intent.getStringExtra("MicroMsg.AppBrandPreLoadingLogic.appId");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.f84158i = stringExtra3;
        this.f84170x = (WxaAttributes$WxaVersionInfo) intent.getParcelableExtra("MicroMsg.AppBrandPreLoadingLogic.versionInfo");
        String stringExtra4 = intent.getStringExtra("MicroMsg.AppBrandPreLoadingLogic.targetActivityName");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.f84169w = stringExtra4;
        int intExtra = intent.getIntExtra("MicroMsg.AppBrandPreLoadingLogic.intentKey", -1);
        this.f84161o = intExtra;
        l91.h hVar = l91.h.f296797a;
        synchronized (hVar) {
            sparseArray = l91.h.f296798b;
            l91.j jVar2 = (l91.j) sparseArray.get(intExtra);
            if (jVar2 == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PendingIntentPoster", "updateCtx: get a null task by intentKey = " + intExtra, null);
            } else {
                jVar2.f296802a = this;
            }
        }
        int i16 = this.f84161o;
        synchronized (hVar) {
            jVar = (l91.j) sparseArray.get(i16);
        }
        AppBrandInitConfigWC appBrandInitConfigWC = jVar != null ? jVar.f296804c : null;
        if (appBrandInitConfigWC != null) {
            ((t8) ((bd) uc.f.a(bd.class))).k(this, appBrandInitConfigWC);
            AppBrandStatObject appBrandStatObject = appBrandInitConfigWC.R1;
            if (appBrandStatObject != null && 1225 == appBrandStatObject.f82713f) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WMPFVoip.WmpfVoipWindowFlags", "add, activity: " + this, null);
                Window window = getWindow();
                if (window != null) {
                    window.addFlags(6815744);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WMPFVoip.WmpfVoipWindowFlags", "clear, activity: " + this, null);
                Window window2 = getWindow();
                if (window2 != null) {
                    window2.clearFlags(6815744);
                }
            }
        }
        AppBrandUIEnterAnimationCompleteEventListener appBrandUIEnterAnimationCompleteEventListener = this.f84166t;
        if (appBrandUIEnterAnimationCompleteEventListener != null) {
            appBrandUIEnterAnimationCompleteEventListener.dead();
        }
        AppBrandUIEnterAnimationCompleteEventListener appBrandUIEnterAnimationCompleteEventListener2 = new AppBrandUIEnterAnimationCompleteEventListener();
        appBrandUIEnterAnimationCompleteEventListener2.alive();
        this.f84166t = appBrandUIEnterAnimationCompleteEventListener2;
        AppBrandUIFinishEventListener appBrandUIFinishEventListener = this.f84167u;
        if (appBrandUIFinishEventListener != null) {
            appBrandUIFinishEventListener.dead();
        }
        AppBrandUIFinishEventListener appBrandUIFinishEventListener2 = new AppBrandUIFinishEventListener();
        appBrandUIFinishEventListener2.alive();
        this.f84167u = appBrandUIFinishEventListener2;
        String stringExtra5 = intent.getStringExtra("MicroMsg.AppBrandPreLoadingLogic.serviceName");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        this.f84164r = stringExtra5;
        U6().m(stringExtra, stringExtra2);
        U6().setAppServiceType(com.tencent.mm.sdk.platformtools.c2.g(intent, "MicroMsg.AppBrandPreLoadingLogic.appServiceType", 0));
        tc tcVarU6 = U6();
        b9 b9Var = tcVarU6 instanceof b9 ? (b9) tcVarU6 : null;
        if (b9Var != null) {
            h21.q0 q0Var = appBrandInitConfigWC != null ? appBrandInitConfigWC.f72882u2 : null;
            if (q0Var == null) {
                q0Var = h21.q0.f258333d;
            }
            b9Var.setTheme(q0Var);
        }
        if (U6() instanceof vc) {
            tc tcVarU62 = U6();
            kotlin.jvm.internal.o.e(tcVarU62, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.ui.IAppBrandLoadingSplashCloseable");
            ((vc) tcVarU62).f(new h6(this));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandPreLoadingUI", "attach[" + str + "]: uiFlavor = " + V6() + ", iconUrl = " + stringExtra + ", name = " + stringExtra2, null);
        Intent intent2 = new Intent();
        intent2.setClassName(this, this.f84164r);
        l91.e eVar = new l91.e(this.f84161o, "MicroMsg.AppBrand.AppBrandPreLoadingUI", new i6(this, str));
        this.f84171y = eVar;
        try {
            this.f84165s = bindService(intent2, eVar, 65);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandPreLoadingUI", "attach[" + str + "]: bind " + this.f84164r + " ret = " + this.f84165s, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.AppBrandPreLoadingUI", "attach[" + str + "]: bindService fail", e16);
        }
        com.tencent.mm.plugin.appbrand.report.model.l0 l0Var = new com.tencent.mm.plugin.appbrand.report.model.l0();
        this.f84168v = l0Var;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        l0Var.f82953a = SystemClock.elapsedRealtime();
    }

    public final tc U6() {
        return (tc) this.A.getValue();
    }

    public final int V6() {
        return ((Number) ((oh5.n) this.f84172z).getValue()).intValue();
    }

    public final void W6() {
        this.f84159m = l91.h.f296797a.b(this.f84161o);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandPreLoadingUI", "tryToInterruptPost: interrupt #" + this.f84161o + " successful", null);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        super.finish();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandPreLoadingUI", "finish: isCloseByUser:" + this.f84163q + ", appId:" + this.f84158i, null);
        if (!this.f84163q) {
            View viewFindViewById = findViewById(R.id.content);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandPreLoadingUI", "finish", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/appbrand/ui/AppBrandPreLoadingUI", "finish", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            super.overridePendingTransition(0, 0);
            return;
        }
        l91.j jVar = this.f84159m;
        if (jVar != null) {
            AppBrandInitConfigWC appBrandInitConfigWC = jVar.f296804c;
            com.tencent.mm.plugin.appbrand.report.model.l0 l0Var = this.f84168v;
            kotlin.jvm.internal.o.d(jVar);
            AppBrandStatObject appBrandStatObject = jVar.f296805d;
            l0Var.getClass();
            l0Var.f82960h = appBrandInitConfigWC.f28806v;
            l0Var.f82955c = com.tencent.mm.plugin.appbrand.report.n2.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
            l0Var.f82956d = appBrandInitConfigWC.f72848d;
            l0Var.f82957e = appBrandInitConfigWC.L;
            l0Var.f82958f = appBrandInitConfigWC.f72851g;
            l0Var.f82959g = appBrandStatObject.f82713f;
            l0Var.f82961i = l0Var.f82954b ? 1 : 0;
            long j16 = l0Var.f82953a;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            l0Var.f82962j = SystemClock.elapsedRealtime() - j16;
            l0Var.f82963k = System.currentTimeMillis();
            l0Var.f82964l = appBrandInitConfigWC.f28810x;
            l0Var.f82965m = appBrandInitConfigWC.f72862a2.f83045g;
            l0Var.f82966n = appBrandInitConfigWC.f72862a2.f83042d;
            this.f84168v.a();
            QualitySession qualitySession = appBrandInitConfigWC.f72862a2;
            WeAppQualityCloseBeforeReadyStruct weAppQualityCloseBeforeReadyStruct = new WeAppQualityCloseBeforeReadyStruct();
            weAppQualityCloseBeforeReadyStruct.f59536d = weAppQualityCloseBeforeReadyStruct.b("InstanceId", qualitySession.f83042d, true);
            weAppQualityCloseBeforeReadyStruct.f59537e = weAppQualityCloseBeforeReadyStruct.b("AppId", qualitySession.f83043e, true);
            weAppQualityCloseBeforeReadyStruct.f59538f = qualitySession.f83047i;
            int i16 = qualitySession.f83044f;
            weAppQualityCloseBeforeReadyStruct.f59539g = i16 != 1 ? i16 != 2 ? i16 != 3 ? null : fl.u.demo : fl.u.debug : fl.u.release;
            weAppQualityCloseBeforeReadyStruct.f59540h = qualitySession.f83045g;
            weAppQualityCloseBeforeReadyStruct.f59542j = qualitySession.f83046h;
            weAppQualityCloseBeforeReadyStruct.f59545m = weAppQualityCloseBeforeReadyStruct.b(gl.d4.COL_USERNAME, appBrandInitConfigWC.f28810x, true);
            weAppQualityCloseBeforeReadyStruct.f59546n = 2L;
            weAppQualityCloseBeforeReadyStruct.f59547o = 0L;
            weAppQualityCloseBeforeReadyStruct.f59548p = weAppQualityCloseBeforeReadyStruct.b("networkType", com.tencent.mm.plugin.appbrand.report.n2.b(com.tencent.mm.sdk.platformtools.a3.f181960a), true);
            weAppQualityCloseBeforeReadyStruct.f59549q = appBrandInitConfigWC.K1 ? 1L : 0L;
            weAppQualityCloseBeforeReadyStruct.f59550r = 2L;
            weAppQualityCloseBeforeReadyStruct.f59543k = appBrandInitConfigWC.I;
            long jI = weAppQualityCloseBeforeReadyStruct.i();
            weAppQualityCloseBeforeReadyStruct.f59544l = jI;
            weAppQualityCloseBeforeReadyStruct.f59541i = jI - weAppQualityCloseBeforeReadyStruct.f59543k;
            weAppQualityCloseBeforeReadyStruct.f59551s = 0L;
            weAppQualityCloseBeforeReadyStruct.k();
            this.f84159m = null;
        }
        if (V6() == 5) {
            ((t8) ((bd) uc.f.a(bd.class))).j(this, null);
        } else if (V6() == 4) {
            super.overridePendingTransition(com.tencent.mm.ui.nc.f196247c, com.tencent.mm.ui.nc.f196248d);
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean isSupportNavigationSwipeBack() {
        return false;
    }

    @Override // com.tencent.mm.ui.vas.launcher.VASLauncher, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f84163q = true;
        W6();
        super.onBackPressed();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0098  */
    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.ui.AppBrandPreLoadingUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.plugin.appbrand.app.a2 a2Var = com.tencent.mm.plugin.appbrand.app.a2.f70660d;
        int taskId = getTaskId();
        a2Var.getClass();
        t0.d dVar = com.tencent.mm.plugin.appbrand.app.a2.f70671r;
        synchronized (dVar) {
            dVar.remove(Integer.valueOf(taskId));
        }
        super.onDestroy();
        Intent intent = new Intent();
        intent.setClassName(this, this.f84164r);
        if (this.f84165s) {
            try {
                l91.e eVar = this.f84171y;
                if (eVar != null) {
                    kotlin.jvm.internal.o.d(eVar);
                    unbindService(eVar);
                }
                stopService(intent);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandPreLoadingUI", "onDestroy: ", e16);
            }
        }
        AppBrandUIEnterAnimationCompleteEventListener appBrandUIEnterAnimationCompleteEventListener = this.f84166t;
        if (appBrandUIEnterAnimationCompleteEventListener != null) {
            appBrandUIEnterAnimationCompleteEventListener.dead();
        }
        AppBrandUIFinishEventListener appBrandUIFinishEventListener = this.f84167u;
        if (appBrandUIFinishEventListener != null) {
            appBrandUIFinishEventListener.dead();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity
    public void onEnterAnimationComplete() {
        super.onEnterAnimationComplete();
        tw4.f.c(this, null);
        tc tcVarU6 = U6();
        e6 e6Var = tcVarU6 instanceof e6 ? (e6) tcVarU6 : null;
        if (e6Var != null) {
            e6Var.setLoadingIconVisibility(true);
        }
    }

    @Override // com.tencent.mm.ui.vas.launcher.VASLauncher, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent == null) {
            return;
        }
        this.f84162p = null;
        this.f84163q = false;
        T6(intent, "onNewIntent");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (!this.f84163q) {
            overridePendingTransition(0, 0);
        }
        ((gi5.b) this.f84160n).d(this, B[0], Boolean.FALSE);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        kotlin.jvm.internal.o.g(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandPreLoadingUI", "onRestoreInstanceState: pendingIntent = " + this.f84162p, null);
        Intent intent = this.f84162p;
        if (intent != null) {
            savedInstanceState.putParcelable("MicroMsg.AppBrandPreLoadingUI.intent", intent);
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ((gi5.b) this.f84160n).d(this, B[0], Boolean.TRUE);
    }
}
