package com.tencent.mm.plugin.ting.ui;

import a15.c0;
import a94.e;
import a94.f;
import a94.h;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import bv4.n0;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.liteapp.ui.WxaLiteAppUI;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.feature.lite.i;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.lite.logic.z0;
import com.tencent.mm.plugin.lite.p;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i7;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import dl.si;
import f03.f0;
import f03.h0;
import i40.g0;
import i40.w;
import i40.x;
import i40.z;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;
import qf5.n;
import rd5.t0;
import vr.b2;

/* loaded from: classes12.dex */
public class TingPostLiteAppUI extends WxaLiteAppUI implements z, i7 {
    public final w A1;
    public x B1;

    /* renamed from: z1, reason: collision with root package name */
    public JSONObject f164771z1;

    public TingPostLiteAppUI() {
        new HashMap();
        ((i) ((g0) n0.c(g0.class))).getClass();
        this.A1 = new f0();
        this.B1 = null;
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI
    public boolean O6() {
        return oj.C();
    }

    @Override // i40.z
    public void U2(x xVar) {
        this.B1 = xVar;
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void closeWindow(Intent intent) {
        if (intent.hasExtra(WxaLiteAppInfo.KEY_EXTRA_DATA)) {
            try {
                this.f164771z1 = new JSONObject(intent.getStringExtra(WxaLiteAppInfo.KEY_EXTRA_DATA));
            } catch (Exception unused) {
            }
        }
        if (intent.getBooleanExtra("onlySetData", false)) {
            return;
        }
        super.closeWindow(intent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return a3.f181964e;
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        Object systemService = super.getSystemService(str);
        return "layout_inflater".equals(str) ? ad.c((LayoutInflater) systemService) : systemService;
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.liteapp.ui.a
    public void hideKeyboard() {
        ((i) ((g0) n0.c(g0.class))).getClass();
        h0.f224825a.b();
        super.hideKeyboard();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.liteapp.ui.a
    public void l3(boolean z16) {
        ((i) ((g0) n0.c(g0.class))).getClass();
        h0.f224825a.c(z16);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        x xVar = this.B1;
        if (xVar != null) {
            xVar.onActivityResult(i16, i17, intent);
            this.B1 = null;
        }
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckBaseLibSumFail(String str, List list) {
        super.onCheckBaseLibSumFail(str, list);
        g0 g0Var = (g0) n0.c(g0.class);
        LiteAppReporter liteAppReporter = this.U.I;
        ((i) g0Var).getClass();
        p.f135520a.f(liteAppReporter);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckLiteAppVersionError(int i16) {
        ((t0) t0.f344539d).B(new h(this));
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckSumFail(String str, List list) throws Throwable {
        super.onCheckSumFail(str, list);
        g0 g0Var = (g0) n0.c(g0.class);
        LiteAppReporter liteAppReporter = this.U.I;
        ((i) g0Var).getClass();
        z0.r().A(str, liteAppReporter);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        WeakReference weakReference = new WeakReference(this);
        w wVar = this.A1;
        e eVar = new e(this, weakReference);
        f0 f0Var = (f0) wVar;
        f0Var.getClass();
        f0Var.f224820b = eVar;
        ((f0) wVar).f224819a = true;
        ((i) ((g0) n0.c(g0.class))).getClass();
        h0.f224825a.a(wVar);
        ((i) ((g0) n0.c(g0.class))).Qd(Boolean.TRUE);
        if (!n.i().m()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1293L, 112L, 1L);
        }
        if (oj.C()) {
            setTheme(R.style.f50146yf);
        } else {
            setTheme(R.style.f50147yg);
        }
        super.onCreate(bundle);
        this.f27556h.f372719d.setWxKeyboardAction(new f(this));
        LiteAppLifeCycleEvent liteAppLifeCycleEvent = new LiteAppLifeCycleEvent();
        si siVar = liteAppLifeCycleEvent.f51815g;
        siVar.f214096a = 0;
        siVar.f214098c = this.f27636w;
        siVar.f214099d = Long.valueOf(this.f27624q);
        siVar.f214097b = this.f164771z1;
        liteAppLifeCycleEvent.e();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((i) ((g0) n0.c(g0.class))).getClass();
        h0.f224825a.d(this.A1);
        LiteAppLifeCycleEvent liteAppLifeCycleEvent = new LiteAppLifeCycleEvent();
        si siVar = liteAppLifeCycleEvent.f51815g;
        siVar.f214096a = 3;
        siVar.f214098c = this.f27636w;
        siVar.f214099d = Long.valueOf(this.f27624q);
        siVar.f214097b = this.f164771z1;
        liteAppLifeCycleEvent.e();
        ((i) ((g0) n0.c(g0.class))).Qd(Boolean.FALSE);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        LiteAppLifeCycleEvent liteAppLifeCycleEvent = new LiteAppLifeCycleEvent();
        si siVar = liteAppLifeCycleEvent.f51815g;
        siVar.f214096a = 2;
        siVar.f214098c = this.f27636w;
        siVar.f214099d = Long.valueOf(this.f27624q);
        siVar.f214097b = this.f164771z1;
        liteAppLifeCycleEvent.e();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        LiteAppLifeCycleEvent liteAppLifeCycleEvent = new LiteAppLifeCycleEvent();
        si siVar = liteAppLifeCycleEvent.f51815g;
        siVar.f214096a = 1;
        siVar.f214098c = this.f27636w;
        siVar.f214099d = Long.valueOf(this.f27624q);
        siVar.f214097b = this.f164771z1;
        liteAppLifeCycleEvent.e();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16) {
            ((c0) ((b2) n0.c(b2.class))).aa(a3.f181960a, this);
        } else {
            ((c0) ((b2) n0.c(b2.class))).fa(a3.f181960a, this);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        new JSONObject().toString();
        LiteAppCenter.publishGlobalEventToTopPage(this.f27624q, "app.screenshot", (JSONObject) null);
    }
}
