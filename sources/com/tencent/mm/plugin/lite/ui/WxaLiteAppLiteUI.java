package com.tencent.mm.plugin.lite.ui;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.storage.LiteAppOpenScene;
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
import dl.si;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class WxaLiteAppLiteUI extends WxaLiteAppUI implements i40.z, ue.n, i7 {
    public final i40.w A1;
    public q03.p B1;
    public q03.i C1;
    public i40.x D1;

    /* renamed from: z1 */
    public JSONObject f135697z1;

    public WxaLiteAppLiteUI() {
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
        this.A1 = new f03.f0();
        this.B1 = null;
        this.C1 = null;
        this.D1 = null;
    }

    public static /* synthetic */ void U6(WxaLiteAppLiteUI wxaLiteAppLiteUI, boolean z16) {
        if (wxaLiteAppLiteUI.V6().booleanValue()) {
            return;
        }
        super.navigateBack(z16);
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI
    public boolean O6() {
        return oj.C();
    }

    @Override // i40.z
    public void U2(i40.x xVar) {
        this.D1 = xVar;
    }

    public final Boolean V6() {
        if ((this.B1 != null || this.C1 != null) && this.I) {
            if (this.T) {
                return Boolean.TRUE;
            }
            LiteAppOpenScene liteAppOpenScene = this.f27557i.referrerScene;
            Objects.toString(liteAppOpenScene);
            LiteAppOpenScene liteAppOpenScene2 = LiteAppOpenScene.STAR;
            if (liteAppOpenScene != liteAppOpenScene2 && liteAppOpenScene != LiteAppOpenScene.FLOAT) {
                return Boolean.FALSE;
            }
            q03.p pVar = this.B1;
            boolean z16 = false;
            if (pVar != null && liteAppOpenScene == liteAppOpenScene2 && !pVar.U(2, false)) {
                z16 = true;
            }
            q03.i iVar = this.C1;
            return (iVar == null || liteAppOpenScene != LiteAppOpenScene.FLOAT || iVar.p2(2)) ? z16 : true ? Boolean.FALSE : Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void closeWindow(Intent intent) {
        if (intent.hasExtra(WxaLiteAppInfo.KEY_EXTRA_DATA)) {
            try {
                this.f135697z1 = new JSONObject(intent.getStringExtra(WxaLiteAppInfo.KEY_EXTRA_DATA));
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
        if (keyEvent.getKeyCode() == 4 && (cVarDa = ((w50.j) ((w50.i) bv4.n0.c(w50.i.class))).da(this)) != null && ((MultiTaskUIC) cVarDa).F3(keyEvent) && this.B1 == null && this.C1 == null) {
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

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.liteapp.ui.a, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void navigateBack(final boolean z16) {
        runOnUiThread(new Runnable() { // from class: com.tencent.mm.plugin.lite.ui.WxaLiteAppLiteUI$$a
            @Override // java.lang.Runnable
            public final void run() {
                WxaLiteAppLiteUI.U6(this.f135698d, z16);
            }
        });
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
        if (V6().booleanValue()) {
            return;
        }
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
        ((rd5.t0) rd5.t0.f344539d).B(new s1(this));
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
    public void onCreate(Bundle bundle) throws Throwable {
        String str;
        Activity activity;
        Activity activity2;
        com.tencent.mm.plugin.lite.o oVar = com.tencent.mm.plugin.lite.p.f135520a;
        if (!com.tencent.mm.plugin.lite.p.f135521b.get()) {
            rc.c.b("MicroMsg.WxaLiteAppLiteUI", "LiteAppProcessProfileInit has no init.", new Object[0]);
            super.onCreate(bundle);
            finish();
            return;
        }
        WeakReference weakReference = new WeakReference(this);
        i40.w wVar = this.A1;
        p1 p1Var = new p1(this, weakReference);
        f03.f0 f0Var = (f03.f0) wVar;
        f0Var.getClass();
        f0Var.f224820b = p1Var;
        f0Var.f224819a = true;
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
        f03.h0.f224825a.a(wVar);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qd(Boolean.TRUE);
        if (!qf5.n.i().m()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1293L, 112L, 1L);
        }
        if (oj.C()) {
            setTheme(R.style.yf);
        } else {
            setTheme(R.style.yg);
        }
        super.onCreate(bundle);
        if (this.f27556h == null) {
            return;
        }
        q03.s sVar = (q03.s) com.tencent.mm.plugin.lite.w.f135854v.get(Long.valueOf(this.f27624q));
        if (sVar != null) {
            com.tencent.mm.plugin.lite.w.j(this, this.f27636w, this.f27624q, this.f27641y, this.f27638x, sVar);
            q03.p pVar = this.B1;
            if (pVar != null && (str = pVar.H) != null) {
                com.tencent.mm.sdk.platformtools.m2.j("LiteAppMultiTaskHelper", "coverBitmapToAvoidWhiteScreen coverBitmapPath: ".concat(str), null);
                kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
                Bitmap bitmapA = s93.b.f354099a.a(str, null);
                h0Var.f292782d = bitmapA;
                if (bitmapA != null) {
                    s83.c cVar = pVar.f13431d;
                    ImageView imageView = new ImageView(cVar != null ? cVar.getActivity() : null);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    imageView.setLayoutParams(layoutParams);
                    imageView.setVisibility(0);
                    imageView.setImageBitmap((Bitmap) h0Var.f292782d);
                    FrameLayout frameLayout = (cVar == null || (activity2 = cVar.getActivity()) == null) ? null : new FrameLayout(activity2);
                    if (frameLayout != null) {
                        frameLayout.setLayoutParams(layoutParams);
                        frameLayout.addView(imageView);
                        if (cVar != null && (activity = cVar.getActivity()) != null) {
                            activity.addContentView(frameLayout, layoutParams);
                        }
                        ah0.v.T(200L, new q03.m(imageView, h0Var));
                    }
                }
            }
        }
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Md(this.f27624q, "context", weakReference);
        this.f27556h.f372719d.setWxKeyboardAction(new q1(this));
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
        if (ym5.l.c(this.f27636w, "wxalite2fd372f050eecd471a4392786dfae78c")) {
            ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FTSSOSHomeWebViewUI)).sd(this, qq1.a.SearchHome);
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
        siVar.f214097b = this.f135697z1;
        liteAppLifeCycleEvent.e();
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Bundle bundleExtra = getIntent().getBundleExtra(WxaLiteAppInfo.KEY_EXTRA_DATA);
        if (bundleExtra != null && bundleExtra.containsKey("key_multi_task_common_info")) {
            ((com.tencent.mm.plugin.multitask.p1) ((com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class))).Ba(0, "MultiTaskForSnapshotMinusScreen", 1048576, "");
        }
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
        f03.h0.f224825a.d(this.A1);
        LiteAppLifeCycleEvent liteAppLifeCycleEvent = new LiteAppLifeCycleEvent();
        si siVar = liteAppLifeCycleEvent.f51815g;
        siVar.f214096a = 3;
        siVar.f214098c = this.f27636w;
        siVar.f214099d = Long.valueOf(this.f27624q);
        siVar.f214097b = this.f135697z1;
        liteAppLifeCycleEvent.e();
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qd(Boolean.FALSE);
        ue.h.b(this);
        q03.p pVar = this.B1;
        if (pVar != null) {
            pVar.getClass();
        }
        q03.i iVar = this.C1;
        if (iVar != null) {
            iVar.r2();
        }
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        LiteAppLifeCycleEvent liteAppLifeCycleEvent = new LiteAppLifeCycleEvent();
        si siVar = liteAppLifeCycleEvent.f51815g;
        siVar.f214096a = 2;
        siVar.f214098c = this.f27636w;
        siVar.f214099d = Long.valueOf(this.f27624q);
        siVar.f214097b = this.f135697z1;
        liteAppLifeCycleEvent.e();
        q03.p pVar = this.B1;
        if (pVar != null) {
            pVar.A();
        }
        q03.i iVar = this.C1;
        if (iVar != null) {
            iVar.F1();
        }
    }

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.liteapp.ui.WxaLiteAppBaseUI, com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        LiteAppLifeCycleEvent liteAppLifeCycleEvent = new LiteAppLifeCycleEvent();
        si siVar = liteAppLifeCycleEvent.f51815g;
        siVar.f214096a = 1;
        siVar.f214098c = this.f27636w;
        siVar.f214099d = Long.valueOf(this.f27624q);
        siVar.f214097b = this.f135697z1;
        liteAppLifeCycleEvent.e();
        q03.p pVar = this.B1;
        if (pVar != null) {
            pVar.z();
        }
        q03.i iVar = this.C1;
        if (iVar != null) {
            iVar.E1();
        }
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

    @Override // com.tencent.liteapp.ui.WxaLiteAppUI, com.tencent.liteapp.ui.a
    public void setIsPopGestureEnabled(boolean z16) {
        super.setIsPopGestureEnabled(z16);
        q03.p pVar = this.B1;
        if (pVar != null) {
            pVar.d0();
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        LiteAppCenter.publishGlobalEventToTopPage(this.f27624q, "app.screenshot", (JSONObject) null);
    }
}
