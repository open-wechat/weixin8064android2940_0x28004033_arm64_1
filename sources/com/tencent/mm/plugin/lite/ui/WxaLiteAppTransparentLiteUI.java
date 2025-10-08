package com.tencent.mm.plugin.lite.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.liteapp.ui.WxaLiteAppTransparentUI;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i7;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import dl.si;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class WxaLiteAppTransparentLiteUI extends WxaLiteAppTransparentUI implements i40.z, i7, ue.n {

    /* renamed from: x0, reason: collision with root package name */
    public JSONObject f135720x0;

    /* renamed from: y0, reason: collision with root package name */
    public final f03.f0 f135721y0 = new f03.f0();

    /* renamed from: l1, reason: collision with root package name */
    public i40.x f135719l1 = null;

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentUI
    public boolean I6() {
        return oj.C();
    }

    @Override // i40.z
    public void U2(i40.x xVar) {
        this.f135719l1 = xVar;
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentUI, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void closeWindow(Intent intent) {
        if (intent.hasExtra(WxaLiteAppInfo.KEY_EXTRA_DATA)) {
            try {
                this.f135720x0 = new JSONObject(intent.getStringExtra(WxaLiteAppInfo.KEY_EXTRA_DATA));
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

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentUI, com.tencent.liteapp.ui.a
    public void hideKeyboard() {
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
        f03.h0.f224825a.b();
        super.hideKeyboard();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentUI, com.tencent.liteapp.ui.a
    public void l3(boolean z16) {
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
        f03.h0.f224825a.c(z16);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        ue.h.a(this).g(i16, i17, intent);
        i40.x xVar = this.f135719l1;
        if (xVar != null) {
            xVar.onActivityResult(i16, i17, intent);
            this.f135719l1 = null;
        }
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentUI, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckBaseLibSumFail(String str, List list) {
        super.onCheckBaseLibSumFail(str, list);
        com.tencent.mm.plugin.lite.p.f135520a.f(this.M.I);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckLiteAppVersionError(int i16) {
        ((rd5.t0) rd5.t0.f344539d).B(new m2(this));
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentUI, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckSumFail(String str, List list) throws Throwable {
        super.onCheckSumFail(str, list);
        com.tencent.mm.plugin.lite.logic.z0.r().A(str, this.M.I);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentUI, com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com.tencent.mm.plugin.lite.o oVar = com.tencent.mm.plugin.lite.p.f135520a;
        if (!com.tencent.mm.plugin.lite.p.f135521b.get()) {
            rc.c.b("MicroMsg.WxaLiteAppTransparentLiteUI", "LiteAppProcessProfileInit has no init.", new Object[0]);
            super.onCreate(bundle);
            finish();
            return;
        }
        j2 j2Var = new j2(this, new WeakReference(this));
        f03.f0 f0Var = this.f135721y0;
        f0Var.getClass();
        f0Var.f224820b = j2Var;
        f0Var.f224819a = true;
        f03.h0.f224825a.a(f0Var);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qd(Boolean.TRUE);
        if (!qf5.n.i().m()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1293L, 112L, 1L);
        }
        super.onCreate(bundle);
        this.f27599f.f372719d.setWxKeyboardAction(new k2(this));
        MMActivity.initLanguage(this);
        long longExtra = getIntent().getLongExtra("callbackUuid", -1L);
        if (longExtra > 0) {
            HashMap map = com.tencent.mm.plugin.lite.w.f135853u;
            i40.f0 f0Var2 = (i40.f0) map.get(Long.valueOf(longExtra));
            if (f0Var2 != null) {
                f0Var2.onCreate(this.f27607o);
                map.remove(Long.valueOf(longExtra));
            }
        }
        LiteAppLifeCycleEvent liteAppLifeCycleEvent = new LiteAppLifeCycleEvent();
        si siVar = liteAppLifeCycleEvent.f51815g;
        siVar.f214096a = 0;
        siVar.f214098c = this.f27613u;
        siVar.f214099d = Long.valueOf(this.f27607o);
        siVar.f214097b = this.f135720x0;
        liteAppLifeCycleEvent.e();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentUI, com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Bundle bundleExtra = getIntent().getBundleExtra(WxaLiteAppInfo.KEY_EXTRA_DATA);
        if (bundleExtra != null && bundleExtra.containsKey("key_multi_task_common_info")) {
            ((com.tencent.mm.plugin.multitask.p1) ((com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class))).Ba(0, "MultiTaskForSnapshotMinusScreen", 1048576, "");
        }
        LiteAppLifeCycleEvent liteAppLifeCycleEvent = new LiteAppLifeCycleEvent();
        si siVar = liteAppLifeCycleEvent.f51815g;
        siVar.f214096a = 3;
        siVar.f214098c = this.f27613u;
        siVar.f214099d = Long.valueOf(this.f27607o);
        siVar.f214097b = this.f135720x0;
        liteAppLifeCycleEvent.e();
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qd(Boolean.FALSE);
        f03.h0.f224825a.d(this.f135721y0);
        ue.h.b(this);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentUI, com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        LiteAppLifeCycleEvent liteAppLifeCycleEvent = new LiteAppLifeCycleEvent();
        si siVar = liteAppLifeCycleEvent.f51815g;
        siVar.f214096a = 2;
        siVar.f214098c = this.f27613u;
        siVar.f214099d = Long.valueOf(this.f27607o);
        siVar.f214097b = this.f135720x0;
        liteAppLifeCycleEvent.e();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentUI, com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        LiteAppLifeCycleEvent liteAppLifeCycleEvent = new LiteAppLifeCycleEvent();
        si siVar = liteAppLifeCycleEvent.f51815g;
        siVar.f214096a = 1;
        siVar.f214098c = this.f27613u;
        siVar.f214099d = Long.valueOf(this.f27607o);
        siVar.f214097b = this.f135720x0;
        liteAppLifeCycleEvent.e();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentUI, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16 && oq4.l.f()) {
            ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).aa(a3.f181960a, this);
        } else {
            ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).fa(a3.f181960a, this);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        LiteAppCenter.publishGlobalEventToTopPage(this.f27607o, "app.screenshot", (JSONObject) null);
    }
}
