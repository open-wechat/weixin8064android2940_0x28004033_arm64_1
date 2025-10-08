package com.tencent.mm.plugin.ting.ui;

import a15.c0;
import a94.a;
import a94.b;
import a94.d;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import bv4.n0;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.liteapp.ui.WxaLiteAppTransparentUI;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.feature.lite.i;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.lite.logic.z0;
import com.tencent.mm.plugin.lite.p;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i7;
import com.tencent.mm.ui.MMActivity;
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
import java.util.List;
import oq4.l;
import org.json.JSONObject;
import qf5.n;
import rd5.t0;
import vr.b2;

/* loaded from: classes12.dex */
public class TingPostLiteAppTransparentUI extends WxaLiteAppTransparentUI implements z, i7 {

    /* renamed from: l1, reason: collision with root package name */
    public x f164768l1;

    /* renamed from: x0, reason: collision with root package name */
    public JSONObject f164769x0;

    /* renamed from: y0, reason: collision with root package name */
    public final w f164770y0;

    public TingPostLiteAppTransparentUI() {
        ((i) ((g0) n0.c(g0.class))).getClass();
        this.f164770y0 = new f0();
        this.f164768l1 = null;
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentUI
    public boolean I6() {
        return oj.C();
    }

    @Override // i40.z
    public void U2(x xVar) {
        this.f164768l1 = xVar;
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentUI, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void closeWindow(Intent intent) {
        if (intent.hasExtra(WxaLiteAppInfo.KEY_EXTRA_DATA)) {
            try {
                this.f164769x0 = new JSONObject(intent.getStringExtra(WxaLiteAppInfo.KEY_EXTRA_DATA));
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

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        x xVar = this.f164768l1;
        if (xVar != null) {
            xVar.onActivityResult(i16, i17, intent);
            this.f164768l1 = null;
        }
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentUI, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckBaseLibSumFail(String str, List list) {
        super.onCheckBaseLibSumFail(str, list);
        g0 g0Var = (g0) n0.c(g0.class);
        LiteAppReporter liteAppReporter = this.M.I;
        ((i) g0Var).getClass();
        p.f135520a.f(liteAppReporter);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckLiteAppVersionError(int i16) {
        ((t0) t0.f344539d).B(new d(this));
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentUI, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckSumFail(String str, List list) throws Throwable {
        super.onCheckSumFail(str, list);
        g0 g0Var = (g0) n0.c(g0.class);
        LiteAppReporter liteAppReporter = this.M.I;
        ((i) g0Var).getClass();
        z0.r().A(str, liteAppReporter);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentUI, com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        WeakReference weakReference = new WeakReference(this);
        w wVar = this.f164770y0;
        a aVar = new a(this, weakReference);
        f0 f0Var = (f0) wVar;
        f0Var.getClass();
        f0Var.f224820b = aVar;
        ((f0) wVar).f224819a = true;
        ((i) ((g0) n0.c(g0.class))).getClass();
        h0.f224825a.a(wVar);
        ((i) ((g0) n0.c(g0.class))).Qd(Boolean.TRUE);
        if (!n.i().m()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1293L, 112L, 1L);
        }
        super.onCreate(bundle);
        this.f27599f.f372719d.setWxKeyboardAction(new b(this));
        MMActivity.initLanguage(this);
        LiteAppLifeCycleEvent liteAppLifeCycleEvent = new LiteAppLifeCycleEvent();
        si siVar = liteAppLifeCycleEvent.f51815g;
        siVar.f214096a = 0;
        siVar.f214098c = this.f27613u;
        siVar.f214099d = Long.valueOf(this.f27607o);
        siVar.f214097b = this.f164769x0;
        liteAppLifeCycleEvent.e();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentUI, com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        LiteAppLifeCycleEvent liteAppLifeCycleEvent = new LiteAppLifeCycleEvent();
        si siVar = liteAppLifeCycleEvent.f51815g;
        siVar.f214096a = 3;
        siVar.f214098c = this.f27613u;
        siVar.f214099d = Long.valueOf(this.f27607o);
        siVar.f214097b = this.f164769x0;
        liteAppLifeCycleEvent.e();
        ((i) ((g0) n0.c(g0.class))).Qd(Boolean.FALSE);
        ((i) ((g0) n0.c(g0.class))).getClass();
        h0.f224825a.d(this.f164770y0);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentUI, com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        LiteAppLifeCycleEvent liteAppLifeCycleEvent = new LiteAppLifeCycleEvent();
        si siVar = liteAppLifeCycleEvent.f51815g;
        siVar.f214096a = 2;
        siVar.f214098c = this.f27613u;
        siVar.f214099d = Long.valueOf(this.f27607o);
        siVar.f214097b = this.f164769x0;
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
        siVar.f214097b = this.f164769x0;
        liteAppLifeCycleEvent.e();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppTransparentUI, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16 && l.f()) {
            ((c0) ((b2) n0.c(b2.class))).aa(a3.f181960a, this);
        } else {
            ((c0) ((b2) n0.c(b2.class))).fa(a3.f181960a, this);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        new JSONObject().toString();
        LiteAppCenter.publishGlobalEventToTopPage(this.f27607o, "app.screenshot", (JSONObject) null);
    }
}
