package com.tencent.mm.plugin.appbrand.ui;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.AppBrandHalfScreenCloseAnimationSettingEvent;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.Objects;

@tw4.a(1)
/* loaded from: classes8.dex */
public class AppBrandPluginUI extends AppBrandUI {

    /* renamed from: p0, reason: collision with root package name */
    public int f84154p0 = -1;

    /* renamed from: x0, reason: collision with root package name */
    public int f84155x0 = -1;

    /* renamed from: y0, reason: collision with root package name */
    public IListener f84156y0;

    public final com.tencent.mm.plugin.appbrand.k6 A7() {
        if (h7() == null) {
            return null;
        }
        return (com.tencent.mm.plugin.appbrand.k6) h7().getActiveRuntime();
    }

    public final boolean B7() {
        com.tencent.mm.plugin.appbrand.weishi.c.a(A7());
        return false;
    }

    public final boolean C7() {
        ComponentName componentName;
        ComponentName componentName2;
        B7();
        com.tencent.mm.plugin.appbrand.k6 k6VarA7 = A7();
        if (k6VarA7 instanceof com.tencent.mm.plugin.appbrand.k6) {
            AppBrandInitConfigWC appBrandInitConfigWCA0 = k6VarA7.a0();
            if (appBrandInitConfigWCA0.n() == h21.f3.OPAQUE) {
                return true;
            }
            if (appBrandInitConfigWCA0.n() == h21.f3.TRANSPARENT) {
                return false;
            }
        }
        try {
            ActivityManager.RunningTaskInfo runningTaskInfoZ = com.tencent.mm.sdk.platformtools.x8.z(this, getTaskId());
            if (runningTaskInfoZ != null && (componentName2 = runningTaskInfoZ.baseActivity) != null) {
                if (componentName2.equals(getComponentName())) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPluginUI", "shouldKeepPluginUIOpaque return true, task.baseActivity=self, keep PluginUI opaque", null);
                    return true;
                }
                String[] strArr = {"WXBizEntryActivity", "AppBrandLaunchProxyUI"};
                for (int i16 = 0; i16 < 2; i16++) {
                    String str = strArr[i16];
                    if (runningTaskInfoZ.baseActivity.getShortClassName().endsWith(str)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPluginUI", "shouldKeepPluginUIOpaque return true, task.baseActivity=[%s], keep PluginUI opaque", str);
                        return true;
                    }
                }
            }
            Object[] objArr = new Object[1];
            objArr[0] = (runningTaskInfoZ == null || (componentName = runningTaskInfoZ.baseActivity) == null) ? "null" : componentName.getShortClassName();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPluginUI", "shouldKeepPluginUIOpaque return false, task.baseActivity=[%s]", objArr);
            return false;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPluginUI", "shouldKeepPluginUIOpaque return false, get e=%s", e16);
            return false;
        }
    }

    public final boolean D7() {
        com.tencent.mm.plugin.appbrand.k6 k6VarA7 = A7();
        if (k6VarA7 == null) {
            return false;
        }
        return k6VarA7.f79175w2.p();
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.AppBrandUI, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        com.tencent.mm.plugin.appbrand.k6 k6VarA7 = A7();
        if (!D7() || k6VarA7 == null) {
            super.finish();
            return;
        }
        g6 g6Var = new g6(this);
        com.tencent.mm.plugin.appbrand.widget.halfscreen.j0 j0Var = k6VarA7.f79175w2;
        j0Var.getClass();
        com.tencent.mm.plugin.appbrand.widget.halfscreen.s sVar = new com.tencent.mm.plugin.appbrand.widget.halfscreen.s(g6Var, j0Var);
        com.tencent.mm.plugin.appbrand.widget.f0 f0Var = j0Var.f85928d;
        if (f0Var != null) {
            com.tencent.mm.plugin.appbrand.widget.f0.w(f0Var, com.tencent.mm.plugin.appbrand.widget.c0.f85814h, sVar, false, 4, null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.AppBrandUI
    public void j7(AppBrandInitConfigWC appBrandInitConfigWC) {
        int i16;
        HalfScreenConfig halfScreenConfig = appBrandInitConfigWC == null ? null : appBrandInitConfigWC.D1;
        if (halfScreenConfig != null && halfScreenConfig.c()) {
            int i17 = this.f84154p0;
            if (i17 != -1 && (i16 = this.f84155x0) != -1) {
                overridePendingTransition(i16, i17);
                this.f84154p0 = -1;
                this.f84155x0 = -1;
                return;
            } else {
                if (halfScreenConfig.a(this) == h21.z1.f258424d) {
                    if (D7()) {
                        overridePendingTransition(0, 0);
                        return;
                    } else {
                        overridePendingTransition(0, R.anim.f34591a7);
                        return;
                    }
                }
                if (D7()) {
                    super.overridePendingTransition(0, 0);
                    return;
                } else {
                    super.overridePendingTransition(0, com.tencent.mm.ui.nc.f196248d);
                    return;
                }
            }
        }
        if (appBrandInitConfigWC == null || h21.e3.DISABLED == appBrandInitConfigWC.m()) {
            super.overridePendingTransition(0, 0);
            return;
        }
        if (appBrandInitConfigWC.E1) {
            overridePendingTransition(R.anim.f34590a6, R.anim.f34591a7);
            return;
        }
        if (appBrandInitConfigWC.f72878q2 && !appBrandInitConfigWC.U1) {
            overridePendingTransition(R.anim.f34590a6, R.anim.f34591a7);
            return;
        }
        h21.e3 e3Var = h21.e3.DEFAULT;
        h21.e3 e3VarM = appBrandInitConfigWC.m();
        t8 t8Var = t8.INSTANCE;
        if (e3Var != e3VarM) {
            t8Var.j(this, appBrandInitConfigWC);
        } else if (s7.b()) {
            super.overridePendingTransition(com.tencent.mm.ui.nc.f196247c, com.tencent.mm.ui.nc.f196248d);
        } else {
            t8Var.j(this, appBrandInitConfigWC);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.AppBrandUI
    public void k7(AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject) {
        if (com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.u.a(this, appBrandInitConfigWC, appBrandStatObject)) {
            tw4.f.c(this, null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPluginUI", "init convertActivityToTranslucent", null);
            return;
        }
        if (h21.e3.DISABLED == appBrandInitConfigWC.l()) {
            super.overridePendingTransition(0, 0);
            return;
        }
        AppBrandInitConfigWC appBrandInitConfigWCF7 = f7();
        if (com.tencent.mm.plugin.appbrand.utils.t.b(appBrandInitConfigWC.X1)) {
            super.overridePendingTransition(0, 0);
            return;
        }
        B7();
        if (appBrandInitConfigWC.D1.c()) {
            if (appBrandInitConfigWC.D1.a(this) == h21.z1.f258424d) {
                if (D7()) {
                    overridePendingTransition(0, 0);
                    return;
                } else {
                    overridePendingTransition(R.anim.f34592a8, 0);
                    return;
                }
            }
            if (D7()) {
                super.overridePendingTransition(0, 0);
                return;
            } else {
                super.overridePendingTransition(com.tencent.mm.ui.nc.f196245a, 0);
                return;
            }
        }
        if (appBrandInitConfigWCF7 != null && appBrandInitConfigWCF7.E1) {
            super.k7(appBrandInitConfigWC, appBrandStatObject);
            return;
        }
        if (appBrandInitConfigWCF7.f72878q2 && !appBrandInitConfigWCF7.U1) {
            super.k7(appBrandInitConfigWC, appBrandStatObject);
            return;
        }
        h21.e3 e3Var = h21.e3.DEFAULT;
        h21.e3 e3VarL = appBrandInitConfigWCF7.l();
        t8 t8Var = t8.INSTANCE;
        if (e3Var != e3VarL) {
            t8Var.k(this, appBrandInitConfigWCF7);
        } else if (s7.b()) {
            super.overridePendingTransition(com.tencent.mm.ui.nc.f196245a, com.tencent.mm.ui.nc.f196246b);
        } else {
            t8Var.k(this, appBrandInitConfigWCF7);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.AppBrandUI
    public boolean m7() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.AppBrandUI
    public boolean n7(AppBrandRuntime appBrandRuntime) {
        return super.n7(appBrandRuntime) && !C7();
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.AppBrandUI, com.tencent.mm.plugin.appbrand.ui.wxa_container.AppBrandContainerFragmentActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        IListener<AppBrandHalfScreenCloseAnimationSettingEvent> iListener = new IListener<AppBrandHalfScreenCloseAnimationSettingEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.appbrand.ui.AppBrandPluginUI.1
            {
                this.__eventId = -858972213;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                AppBrandHalfScreenCloseAnimationSettingEvent appBrandHalfScreenCloseAnimationSettingEvent = (AppBrandHalfScreenCloseAnimationSettingEvent) iEvent;
                int i16 = appBrandHalfScreenCloseAnimationSettingEvent.f51326g.f214136a;
                AppBrandPluginUI appBrandPluginUI = AppBrandPluginUI.this;
                if (i16 != appBrandPluginUI.hashCode()) {
                    return false;
                }
                appBrandPluginUI.f84154p0 = appBrandHalfScreenCloseAnimationSettingEvent.f51326g.f214137b;
                appBrandPluginUI.f84155x0 = 0;
                return true;
            }
        };
        this.f84156y0 = iListener;
        iListener.alive();
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.AppBrandLauncherUI)).sd(this, qq1.a.MiniProgramList);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.AppBrandUI, com.tencent.mm.plugin.appbrand.ui.wxa_container.AppBrandContainerFragmentActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f84156y0.dead();
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.AppBrandUI, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity
    public void onEnterAnimationComplete() {
        super.onEnterAnimationComplete();
        if (!C7()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPluginUI", "onEnterAnimationComplete convert PluginUI to translucent", null);
            tw4.f.c(this, null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPluginUI", "onEnter convertActivityToTranslucent", null);
        } else {
            com.tencent.mm.plugin.appbrand.k6 k6VarA7 = A7();
            if (k6VarA7 != null) {
                k6VarA7.k1(false);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.AppBrandUI, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        com.tencent.mm.sdk.platformtools.m2.j("platformViewDebug", "appbrand on pause", null);
        super.onPause();
        B7();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        B7();
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.AppBrandUI, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        com.tencent.mm.sdk.platformtools.m2.j("platformViewDebug", "appbrand on resume", null);
        super.onResume();
        B7();
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.AppBrandUI, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        com.tencent.mm.sdk.platformtools.m2.j("platformViewDebug", "appbrand on stop", null);
        super.onStop();
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.AppBrandUI
    public LayoutInflater p7() {
        Context applicationContext = getApplicationContext();
        Object obj = u3.j.f369215a;
        LayoutInflater layoutInflater = (LayoutInflater) u3.f.b(applicationContext, LayoutInflater.class);
        Objects.requireNonNull(layoutInflater);
        return com.tencent.mm.ui.ad.a(layoutInflater, new ContextThemeWrapper(getApplicationContext(), getTheme()));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    @Override // com.tencent.mm.plugin.appbrand.ui.AppBrandUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q7(com.tencent.mm.plugin.appbrand.AppBrandRuntime r5) {
        /*
            r4 = this;
            boolean r0 = fa1.b.f227592a
            if (r0 == 0) goto L8
            super.q7(r5)
            return
        L8:
            r0 = 0
            if (r5 == 0) goto L4d
            boolean r1 = com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible.e(r5)
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L33
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig r1 = r5.a0()
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r1 = (com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC) r1
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r1 = r1.D1
            boolean r1 = r1.c()
            if (r1 != 0) goto L33
            boolean r1 = r5 instanceof com.tencent.mm.plugin.appbrand.k6
            if (r1 == 0) goto L30
            r1 = r5
            com.tencent.mm.plugin.appbrand.k6 r1 = (com.tencent.mm.plugin.appbrand.k6) r1
            boolean r1 = com.tencent.mm.plugin.appbrand.cf.a(r1)
            if (r1 == 0) goto L30
            r1 = r3
            goto L31
        L30:
            r1 = r2
        L31:
            if (r1 == 0) goto L4d
        L33:
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig r1 = r5.a0()
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r1 = (com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC) r1
            boolean r1 = r1.Z
            if (r1 == 0) goto L43
            r5.k1(r2)
            r5.f70491x0 = r0
            goto L4d
        L43:
            r5.k1(r3)
            com.tencent.mm.plugin.appbrand.ui.f6 r1 = new com.tencent.mm.plugin.appbrand.ui.f6
            r1.<init>(r4)
            r5.f70491x0 = r1
        L4d:
            boolean r1 = r5 instanceof com.tencent.mm.plugin.appbrand.k6
            if (r1 == 0) goto L75
            com.tencent.mm.plugin.appbrand.k6 r5 = (com.tencent.mm.plugin.appbrand.k6) r5
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r5 = r5.a0()
            h21.e3 r1 = h21.e3.DISABLED
            h21.e3 r2 = r5.l()
            if (r1 != r2) goto L75
            boolean r1 = r4.C7()
            if (r1 != 0) goto L75
            java.lang.String r5 = r5.f72848d
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r1 = "MicroMsg.AppBrandPluginUI"
            java.lang.String r2 = "onRuntimeLoaded, appId:%s, disableEnterAnimation && !keepOpaque, convertActivityToTranslucent"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r5)
            tw4.f.c(r4, r0)
        L75:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.ui.AppBrandPluginUI.q7(com.tencent.mm.plugin.appbrand.AppBrandRuntime):void");
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.AppBrandUI
    public boolean w7() {
        return false;
    }
}
