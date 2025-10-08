package com.tencent.mm.plugin.lite.ui;

import android.app.ActivityManager;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.liteapp.ui.WxaLiteAppUI;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i7;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import dl.si;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class WxaLiteAppIsolateTaskUI extends WxaLiteAppUI implements i40.z, ue.n, i7 {
    public JSONObject A1;
    public final i40.w C1;
    public i40.x D1;

    /* renamed from: z1, reason: collision with root package name */
    public int f135689z1 = -1;
    public Intent B1 = null;

    public WxaLiteAppIsolateTaskUI() {
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
        this.C1 = new f03.f0();
        this.D1 = null;
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI
    public boolean O6() {
        return oj.C();
    }

    @Override // i40.z
    public void U2(i40.x xVar) {
        this.D1 = xVar;
    }

    public final void U6(boolean z16) {
        Intent intent;
        Object[] objArr = new Object[1];
        objArr[0] = z16 ? "onResume" : "onCreate";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaLiteAppIsolateTaskUI", "addWindowFlags from=[%s]", objArr);
        this.f135689z1 = getTaskId();
        Intent intent2 = getIntent();
        if (z16 && (intent = this.B1) != null) {
            intent2 = intent;
        }
        Bundle extras = intent2.getExtras();
        if (extras == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaLiteAppIsolateTaskUI", "getIntent getExtras is null", null);
            return;
        }
        Bundle bundle = extras.getBundle(WxaLiteAppInfo.KEY_EXTRA_DATA);
        if (bundle == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaLiteAppIsolateTaskUI", "getBundle.extraData is null", null);
            return;
        }
        Boolean boolValueOf = Boolean.valueOf(bundle.getBoolean("showLiteAppOnLockedScreen", false));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaLiteAppIsolateTaskUI", "canShowLiteAppOnLocked=%s, containsKey=%s", boolValueOf, Boolean.valueOf(bundle.containsKey("showLiteAppOnLockedScreen")));
        if (boolValueOf.booleanValue()) {
            getWindow().addFlags(6815872);
        }
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void closeWindow(Intent intent) {
        if (intent.hasExtra(WxaLiteAppInfo.KEY_EXTRA_DATA)) {
            try {
                this.A1 = new JSONObject(intent.getStringExtra(WxaLiteAppInfo.KEY_EXTRA_DATA));
            } catch (Exception unused) {
            }
        }
        if (intent.getBooleanExtra("onlySetData", false)) {
            return;
        }
        super.closeWindow(intent);
    }

    @Override // com.tencent.mm.ext.ui.SwipeBackActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        r93.c cVarDa;
        if (keyEvent.getKeyCode() == 4 && (cVarDa = ((w50.j) ((w50.i) bv4.n0.c(w50.i.class))).da(this)) != null && ((MultiTaskUIC) cVarDa).F3(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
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
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
        f03.h0.f224825a.b();
        super.hideKeyboard();
    }

    @Override // com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        HashSet hashSet = new HashSet(Collections.emptySet());
        ((w50.j) ((w50.i) bv4.n0.c(w50.i.class))).aa(this, hashSet);
        return hashSet;
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.liteapp.ui.a
    public void l3(boolean z16) {
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
        f03.h0.f224825a.c(z16);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        ue.h.a(this).g(i16, i17, intent);
        i40.x xVar = this.D1;
        if (xVar != null) {
            xVar.onActivityResult(i16, i17, intent);
            this.D1 = null;
        }
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckBaseLibSumFail(String str, List list) {
        super.onCheckBaseLibSumFail(str, list);
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        LiteAppReporter liteAppReporter = this.U.I;
        ((com.tencent.mm.feature.lite.i) g0Var).getClass();
        com.tencent.mm.plugin.lite.p.f135520a.f(liteAppReporter);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckLiteAppVersionError(int i16) {
        ((rd5.t0) rd5.t0.f344539d).B(new b1(this));
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckSumFail(String str, List list) throws Throwable {
        super.onCheckSumFail(str, list);
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        LiteAppReporter liteAppReporter = this.U.I;
        ((com.tencent.mm.feature.lite.i) g0Var).getClass();
        com.tencent.mm.plugin.lite.logic.z0.r().A(str, liteAppReporter);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        WeakReference weakReference = new WeakReference(this);
        i40.w wVar = this.C1;
        y0 y0Var = new y0(this, weakReference);
        f03.f0 f0Var = (f03.f0) wVar;
        f0Var.getClass();
        f0Var.f224820b = y0Var;
        ((f03.f0) wVar).f224819a = true;
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
        f03.h0.f224825a.a(wVar);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qd(Boolean.TRUE);
        if (!qf5.n.i().m()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1293L, 112L, 1L);
        }
        if (oj.C()) {
            setTheme(R.style.f50146yf);
        } else {
            setTheme(R.style.f50147yg);
        }
        super.onCreate(bundle);
        U6(false);
        uf5.a aVar = this.f27556h;
        if (aVar != null) {
            aVar.f372719d.setWxKeyboardAction(new z0(this));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaLiteAppIsolateTaskUI", "onCreate delegate is null", null);
        }
        MMActivity.initLanguage(this);
        View decorView = getWindow().getDecorView();
        if (decorView instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) decorView;
            if (viewGroup.getChildCount() > 0) {
                View childAt = viewGroup.getChildAt(0);
                r93.c cVarDa = ((w50.j) ((w50.i) bv4.n0.c(w50.i.class))).da(this);
                if (cVarDa != null) {
                    ((MultiTaskUIC) cVarDa).E3(childAt, null, false);
                }
            }
        }
        long longExtra = getIntent().getLongExtra("callbackUuid", -1L);
        if (longExtra > 0) {
            HashMap map = com.tencent.mm.plugin.lite.w.f135853u;
            i40.f0 f0Var2 = (i40.f0) map.get(Long.valueOf(longExtra));
            if (f0Var2 != null) {
                f0Var2.onCreate(this.f27624q);
                map.remove(Long.valueOf(longExtra));
            }
        }
        LiteAppLifeCycleEvent liteAppLifeCycleEvent = new LiteAppLifeCycleEvent();
        si siVar = liteAppLifeCycleEvent.f51815g;
        siVar.f214096a = 0;
        siVar.f214098c = this.f27636w;
        siVar.f214099d = Long.valueOf(this.f27624q);
        siVar.f214097b = this.A1;
        liteAppLifeCycleEvent.e();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ActivityManager activityManager;
        super.onDestroy();
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
        f03.h0.f224825a.d(this.C1);
        LiteAppLifeCycleEvent liteAppLifeCycleEvent = new LiteAppLifeCycleEvent();
        si siVar = liteAppLifeCycleEvent.f51815g;
        siVar.f214096a = 3;
        siVar.f214098c = this.f27636w;
        siVar.f214099d = Long.valueOf(this.f27624q);
        siVar.f214097b = this.A1;
        liteAppLifeCycleEvent.e();
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qd(Boolean.FALSE);
        ue.h.b(this);
        if (!isFinishing() || (activityManager = (ActivityManager) getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)) == null) {
            return;
        }
        for (ActivityManager.AppTask appTask : activityManager.getAppTasks()) {
            if (Build.VERSION.SDK_INT >= 29 && this.f135689z1 == appTask.getTaskInfo().taskId) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaLiteAppIsolateTaskUI", "task.remove isolate task", null);
                appTask.finishAndRemoveTask();
            }
        }
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaLiteAppIsolateTaskUI", "onNewIntent=%s", intent.toString());
        this.B1 = intent;
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        LiteAppLifeCycleEvent liteAppLifeCycleEvent = new LiteAppLifeCycleEvent();
        si siVar = liteAppLifeCycleEvent.f51815g;
        siVar.f214096a = 2;
        siVar.f214098c = this.f27636w;
        siVar.f214099d = Long.valueOf(this.f27624q);
        siVar.f214097b = this.A1;
        liteAppLifeCycleEvent.e();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        U6(true);
        LiteAppLifeCycleEvent liteAppLifeCycleEvent = new LiteAppLifeCycleEvent();
        si siVar = liteAppLifeCycleEvent.f51815g;
        siVar.f214096a = 1;
        siVar.f214098c = this.f27636w;
        siVar.f214099d = Long.valueOf(this.f27624q);
        siVar.f214097b = this.A1;
        liteAppLifeCycleEvent.e();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16) {
            ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).aa(a3.f181960a, this);
        } else {
            ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).fa(a3.f181960a, this);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        LiteAppCenter.publishGlobalEventToTopPage(this.f27624q, "app.screenshot", (JSONObject) null);
    }
}
