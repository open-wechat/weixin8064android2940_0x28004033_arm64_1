package com.tencent.mm.plugin.sns.ad.landingpage.ui.activity;

import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import bt3.a;
import bt3.b;
import com.tencent.liteapp.ui.WxaLiteAppUI;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.tools.z3;
import ct3.w;
import java.util.LinkedHashMap;
import java.util.Map;
import js4.i;
import js4.j;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.f0;
import pw3.p;
import qs3.d0;
import qs3.j0;
import qs3.l;
import qs3.x;
import rg0.j1;
import vx3.n;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/landingpage/ui/activity/DynamicCanvasPageUI;", "Lcom/tencent/liteapp/ui/WxaLiteAppUI;", "Lbt3/b;", "Lqs3/x;", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class DynamicCanvasPageUI extends WxaLiteAppUI implements b, x {
    public long B1;
    public long C1;
    public long D1;
    public z3 E1;
    public Resources F1;
    public boolean G1;

    /* renamed from: z1 */
    public final Map f153456z1 = new LinkedHashMap();
    public final l A1 = new l();

    @Override // bt3.b
    public void D0(int i16, a observer) {
        SnsMethodCalculate.markStartTimeMs("putActivityResultObserver", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
        o.g(observer, "observer");
        this.f153456z1.put(Integer.valueOf(i16), observer);
        SnsMethodCalculate.markEndTimeMs("putActivityResultObserver", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
    }

    @Override // bt3.b
    public void G3(int i16) {
        SnsMethodCalculate.markStartTimeMs("removeActivityResultObserver", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
        this.f153456z1.remove(Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("removeActivityResultObserver", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI
    public boolean O6() {
        SnsMethodCalculate.markStartTimeMs("isDarkMode", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
        boolean zC = oj.C();
        SnsMethodCalculate.markEndTimeMs("isDarkMode", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
        return zC;
    }

    /* JADX WARN: Removed duplicated region for block: B:278:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x051a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void U6() {
        /*
            Method dump skipped, instructions count: 1387
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI.U6():void");
    }

    public final void V6() {
        SnsMethodCalculate.markStartTimeMs("updateUxInfo", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
        if (SnsAdNativeLandingPagesUI.P7(v4().l())) {
            String strO = v4().o();
            if (!(strO == null || strO.length() == 0)) {
                j1.d().g(new n(v4().o(), v4().l()));
                j1.d().a(2883, new w(this));
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateUxInfo", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources;
        SnsMethodCalculate.markStartTimeMs("getResources", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
        try {
            Resources resources2 = a3.f181964e;
            if (resources2 == null || getAssets() == null) {
                resources = super.getResources();
            } else {
                if (!this.G1 || this.F1 == null) {
                    this.F1 = resources2;
                    if ((resources2 instanceof i) && getBaseContext().getResources() != null) {
                        Resources resources3 = this.F1;
                        o.e(resources3, "null cannot be cast to non-null type com.tencent.mm.resources.MMResources");
                        Configuration configurationB = ((i) resources3).f284046e.b(getBaseContext().getResources().getConfiguration());
                        j.b(configurationB, oj.E(this.F1));
                        Resources resources4 = this.F1;
                        o.e(resources4, "null cannot be cast to non-null type com.tencent.mm.resources.MMResources");
                        ((i) resources4).getConfiguration().updateFrom(configurationB);
                        this.G1 = true;
                    }
                }
                resources = this.F1;
                if (resources == null) {
                    resources = super.getResources();
                }
            }
            SnsMethodCalculate.markEndTimeMs("getResources", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
            return resources;
        } catch (Throwable unused) {
            m2.e("SnsAd.DynamicCanvas", "it can't replace resource!!", null);
            Resources resources5 = super.getResources();
            SnsMethodCalculate.markEndTimeMs("getResources", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
            return resources5;
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String name) {
        SnsMethodCalculate.markStartTimeMs("getSystemService", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
        o.g(name, "name");
        Object systemService = super.getSystemService(name);
        if (!o.b("layout_inflater", name) || !(systemService instanceof LayoutInflater)) {
            SnsMethodCalculate.markEndTimeMs("getSystemService", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
            return systemService;
        }
        LayoutInflater layoutInflaterC = ad.c((LayoutInflater) systemService);
        SnsMethodCalculate.markEndTimeMs("getSystemService", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
        return layoutInflaterC;
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
        try {
            a aVar = (a) ((LinkedHashMap) this.f153456z1).get(Integer.valueOf(i16));
            if (aVar != null) {
                aVar.onActivityResult(i16, i17, intent);
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                super.onActivityResult(i16, i17, intent);
            }
        } catch (Throwable th6) {
            m2.e("SnsAd.DynamicCanvas", "the onActivityResult error: " + th6.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
        super.onCreate(bundle);
        try {
            U6();
            V6();
            j0.f339568a.a(4003001, (int) (this.B1 > 0 ? System.currentTimeMillis() - this.B1 : 0L), v4());
            SnsMethodCalculate.markStartTimeMs("linkToLandingPageProxy", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghIdUtil");
            try {
                AdLandingPagesProxy adLandingPagesProxy = AdLandingPagesProxy.getInstance();
                if (adLandingPagesProxy != null) {
                    if (adLandingPagesProxy.isConnected()) {
                        m2.j("SnsAd.PageParameter", "it is linking now", null);
                    } else {
                        m2.j("SnsAd.PageParameter", "it is going to link", null);
                        adLandingPagesProxy.connect(d0.f339545d);
                    }
                }
            } catch (Throwable th6) {
                p.c("linkToLandingPageProxy", th6);
            }
            SnsMethodCalculate.markEndTimeMs("linkToLandingPageProxy", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghIdUtil");
            this.E1 = qs3.f0.f339549a.a(this);
        } catch (Throwable unused) {
            m2.e("SnsAd.DynamicCanvas", "the activity has something error!!!", null);
            finish();
        }
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
        try {
            long jCurrentTimeMillis = this.B1 > 0 ? System.currentTimeMillis() - this.B1 : 0L;
            if (jCurrentTimeMillis > 0) {
                long j16 = this.D1;
                if (jCurrentTimeMillis - j16 > 0) {
                    jCurrentTimeMillis -= j16;
                }
            }
            j0.f339568a.a(4003056, (int) jCurrentTimeMillis, v4());
            super.onDestroy();
            m2.j("SnsAd.DynamicCanvas", "the canvas ui is destroyed!!", null);
        } catch (Throwable th6) {
            m2.e("SnsAd.DynamicCanvas", "there is an exception when destroy: " + th6.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
        super.onPause();
        z3 z3Var = this.E1;
        if (z3Var != null) {
            z3Var.d();
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
        super.onResume();
        z3 z3Var = this.E1;
        if (z3Var != null) {
            z3Var.e();
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
        super.onStart();
        if (this.C1 > 0) {
            this.D1 += System.currentTimeMillis() - this.C1;
        }
        this.C1 = 0L;
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
        super.onStop();
        this.C1 = System.currentTimeMillis();
        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        z3 z3Var;
        SnsMethodCalculate.markStartTimeMs("onWindowFocusChanged", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
        super.onWindowFocusChanged(z16);
        if (z16 && (z3Var = this.E1) != null) {
            z3Var.e();
        }
        SnsMethodCalculate.markEndTimeMs("onWindowFocusChanged", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
    }

    @Override // qs3.x
    public l v4() {
        SnsMethodCalculate.markStartTimeMs("getPageParam", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
        SnsMethodCalculate.markEndTimeMs("getPageParam", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.DynamicCanvasPageUI");
        return this.A1;
    }
}
