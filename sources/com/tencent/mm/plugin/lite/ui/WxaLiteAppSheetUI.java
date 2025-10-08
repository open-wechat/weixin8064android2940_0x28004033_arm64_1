package com.tencent.mm.plugin.lite.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.liteapp.ui.WxaLiteAppFragment;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.lite.api.LiteAppHalfScreenConfig;
import com.tencent.mm.plugin.lite.api.LiteAppHalfScreenStatusChangeListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i7;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import dl.si;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/lite/ui/WxaLiteAppSheetUI;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/tencent/liteapp/ui/a;", "Li40/z;", "Lcom/tencent/mm/plugin/lite/LiteAppCenter$IFragmentCallback;", "Lcom/tencent/mm/sdk/platformtools/i7;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class WxaLiteAppSheetUI extends AppCompatActivity implements com.tencent.liteapp.ui.a, i40.z, LiteAppCenter.IFragmentCallback, i7 {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f135703t = 0;

    /* renamed from: f, reason: collision with root package name */
    public JSONObject f135705f;

    /* renamed from: h, reason: collision with root package name */
    public boolean f135707h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f135708i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f135709m;

    /* renamed from: n, reason: collision with root package name */
    public LiteAppHalfScreenStatusChangeListener f135710n;

    /* renamed from: p, reason: collision with root package name */
    public double f135712p;

    /* renamed from: s, reason: collision with root package name */
    public i40.x f135715s;

    /* renamed from: e, reason: collision with root package name */
    public final String f135704e = "MicroMsg.WxaLiteAppLiteUI";

    /* renamed from: g, reason: collision with root package name */
    public final WxaLiteAppFragment f135706g = (WxaLiteAppFragment) new com.tencent.liteapp.ui.k(WxaLiteAppFragment.class).a();

    /* renamed from: o, reason: collision with root package name */
    public double f135711o = 0.75d;

    /* renamed from: q, reason: collision with root package name */
    public long f135713q = -1;

    /* renamed from: r, reason: collision with root package name */
    public long f135714r = -1;

    public final void G6() {
        View viewFindViewById = findViewById(R.id.gd9);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ((ScrollableFrameLayout) viewFindViewById).h();
    }

    @Override // i40.z
    public void U2(i40.x onActResult) {
        kotlin.jvm.internal.o.g(onActResult, "onActResult");
        this.f135715s = onActResult;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IFragmentCallback
    public void closeWindow(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        if (intent.hasExtra(WxaLiteAppInfo.KEY_EXTRA_DATA)) {
            try {
                this.f135705f = new JSONObject(intent.getStringExtra(WxaLiteAppInfo.KEY_EXTRA_DATA));
            } catch (Exception unused) {
            }
        }
        runOnUiThread(new y1(this));
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        if (this.f135707h) {
            return;
        }
        this.f135707h = true;
        WxaLiteAppFragment wxaLiteAppFragment = this.f135706g;
        if (wxaLiteAppFragment != null && wxaLiteAppFragment.f27586o == 0) {
            rc.c.b(this.f135704e, "finish appUuid=0", new Object[0]);
            super.finish();
            return;
        }
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qd(Boolean.FALSE);
        if (this.f135708i) {
            super.finish();
            return;
        }
        G6();
        new q3(Looper.getMainLooper()).postDelayed(new z1(new WeakReference(this), this), 330L);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return a3.f181964e;
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        Object systemService = super.getSystemService(name);
        if (!kotlin.jvm.internal.o.b("layout_inflater", name)) {
            return systemService;
        }
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        return ad.c((LayoutInflater) systemService);
    }

    @Override // com.tencent.liteapp.ui.a
    /* renamed from: getWxaLiteAppActivity */
    public Activity getF27503q() {
        return this;
    }

    @Override // com.tencent.liteapp.ui.a
    public void h1(Map map) {
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IFragmentCallback
    public void halfScreenScrollToBottom() {
        super.halfScreenScrollToBottom();
        View viewFindViewById = findViewById(R.id.gd9);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ((ScrollableFrameLayout) viewFindViewById).h();
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IFragmentCallback
    public void halfScreenScrollToResume() {
        super.halfScreenScrollToResume();
        View viewFindViewById = findViewById(R.id.gd9);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ((ScrollableFrameLayout) viewFindViewById).g();
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.IFragmentCallback
    public void halfScreenScrollToTop() {
        super.halfScreenScrollToTop();
        View viewFindViewById = findViewById(R.id.gd9);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ((ScrollableFrameLayout) viewFindViewById).i();
    }

    @Override // com.tencent.liteapp.ui.a
    public void hideKeyboard() {
        Object systemService = getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View viewFindViewById = findViewById(R.id.gd9);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(((FrameLayout) viewFindViewById).getWindowToken(), 0);
    }

    @Override // com.tencent.liteapp.ui.a
    public void i() {
    }

    @Override // com.tencent.liteapp.ui.a
    public void l3(boolean z16) {
    }

    @Override // com.tencent.liteapp.ui.a, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void navigateBack(boolean z16) {
        ah0.v.V(new a2(this));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        i40.x xVar = this.f135715s;
        if (xVar != null) {
            kotlin.jvm.internal.o.d(xVar);
            xVar.onActivityResult(i16, i17, intent);
            this.f135715s = null;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f135706g.f27548e.d(true, false);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        final i40.f0 f0Var;
        com.tencent.mm.plugin.lite.o oVar = com.tencent.mm.plugin.lite.p.f135520a;
        if (!com.tencent.mm.plugin.lite.p.f135521b.get()) {
            rc.c.b(this.f135704e, "LiteAppProcessProfileInit has no init.", new Object[0]);
            super.onCreate(bundle);
            finish();
            return;
        }
        WxaLiteAppFragment wxaLiteAppFragment = this.f135706g;
        wxaLiteAppFragment.f27593v = true;
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qd(Boolean.TRUE);
        super.onCreate(bundle);
        setContentView(R.layout.f45261bq1);
        overridePendingTransition(R.anim.f34568k, R.anim.f34569l);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        androidx.fragment.app.i2 i2VarBeginTransaction = supportFragmentManager != null ? supportFragmentManager.beginTransaction() : null;
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        View viewFindViewById = findViewById(R.id.gd9);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        h0Var.f292782d = viewFindViewById;
        Bundle bundleExtra = getIntent().getBundleExtra("bundle");
        if (bundleExtra != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
            int i16 = displayMetrics.heightPixels;
            if (bundleExtra.containsKey("heightPercent")) {
                double d16 = bundleExtra.getDouble("heightPercent");
                this.f135711o = d16;
                if (d16 <= 0.0d || d16 >= 1.0d) {
                    this.f135711o = 0.75d;
                }
            }
            LiteAppHalfScreenConfig liteAppHalfScreenConfig = bundleExtra.containsKey("halfScreenConfig") ? (LiteAppHalfScreenConfig) bundleExtra.getParcelable("halfScreenConfig") : null;
            boolean z16 = liteAppHalfScreenConfig != null ? liteAppHalfScreenConfig.f134918e : bundleExtra.containsKey("enableDragToCloseInHalfScreen") && bundleExtra.getBoolean("enableDragToCloseInHalfScreen");
            this.f135709m = liteAppHalfScreenConfig != null ? liteAppHalfScreenConfig.f134919f : bundleExtra.containsKey("enableDragToFullScreenInHalfScreen") && bundleExtra.getBoolean("enableDragToFullScreenInHalfScreen");
            this.f135710n = liteAppHalfScreenConfig != null ? liteAppHalfScreenConfig.f134920g : (LiteAppHalfScreenStatusChangeListener) bundleExtra.getParcelable("halfScreenStatusChangeListener");
            ((ScrollableFrameLayout) h0Var.f292782d).setCanScrollToBottom(z16);
            ((ScrollableFrameLayout) h0Var.f292782d).setCanScrollToTop(this.f135709m);
            ((ScrollableFrameLayout) h0Var.f292782d).setCanScrollWhenFullScreen(this.f135709m && z16);
            ((ScrollableFrameLayout) h0Var.f292782d).setChildScrolledReferee(new b2(this));
            double d17 = i16;
            double d18 = this.f135711o * d17;
            this.f135712p = d18;
            double d19 = this.f135709m ? d17 : d18;
            double d26 = d17 - d18;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) d19);
            layoutParams.gravity = 48;
            layoutParams.topMargin = (int) d26;
            ((ScrollableFrameLayout) h0Var.f292782d).setLayoutParams(layoutParams);
            ((ScrollableFrameLayout) h0Var.f292782d).setSpaceHolderHeight((float) d26);
            if (bundleExtra.containsKey("liteappReferrerInfo")) {
                LiteAppReferrerInfo liteAppReferrerInfo = (LiteAppReferrerInfo) bundleExtra.getParcelable("liteappReferrerInfo");
                if (liteAppReferrerInfo != null && liteAppReferrerInfo.innerData.has("appUuid")) {
                    this.f135713q = liteAppReferrerInfo.innerData.getLong("appUuid");
                }
                if (liteAppReferrerInfo != null && liteAppReferrerInfo.innerData.has("pageId")) {
                    this.f135714r = liteAppReferrerInfo.innerData.getLong("pageId");
                }
            }
        }
        ((ScrollableFrameLayout) h0Var.f292782d).setOutlineProvider(new c2());
        ((ScrollableFrameLayout) h0Var.f292782d).setClipToOutline(true);
        ((ScrollableFrameLayout) h0Var.f292782d).setEnableGestureDelegate(new d2(this));
        ((ScrollableFrameLayout) h0Var.f292782d).setUiEventListener(new h2(this, h0Var));
        final long longExtra = getIntent().getLongExtra("callbackUuid", -1L);
        if (longExtra > 0 && (f0Var = (i40.f0) com.tencent.mm.plugin.lite.w.f135853u.get(Long.valueOf(longExtra))) != null) {
            wxaLiteAppFragment.getLifecycle().a(new androidx.lifecycle.v() { // from class: com.tencent.mm.plugin.lite.ui.WxaLiteAppSheetUI.onCreate.5
                @Override // androidx.lifecycle.v
                public void onStateChanged(androidx.lifecycle.y source, androidx.lifecycle.m event) {
                    kotlin.jvm.internal.o.g(source, "source");
                    kotlin.jvm.internal.o.g(event, "event");
                    if (event == androidx.lifecycle.m.ON_CREATE) {
                        WxaLiteAppSheetUI wxaLiteAppSheetUI = this;
                        f0Var.onCreate(wxaLiteAppSheetUI.f135706g.f27586o);
                        com.tencent.mm.plugin.lite.w.f135853u.remove(Long.valueOf(longExtra));
                        wxaLiteAppSheetUI.f135706g.getLifecycle().c(this);
                    }
                }
            });
        }
        LiteAppHalfScreenStatusChangeListener liteAppHalfScreenStatusChangeListener = this.f135710n;
        if (liteAppHalfScreenStatusChangeListener != null) {
            liteAppHalfScreenStatusChangeListener.a(com.tencent.mm.plugin.lite.api.m.ON_CREATE);
        }
        if (i2VarBeginTransaction != null) {
            i2VarBeginTransaction.h(R.id.gd9, wxaLiteAppFragment, null, 1);
        }
        if (i2VarBeginTransaction != null) {
            i2VarBeginTransaction.d();
        }
        View viewFindViewById2 = findViewById(R.id.f41973i41);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById2;
        if (bundleExtra != null) {
            frameLayout.setBackgroundColor(bundleExtra.getInt("KHalfScreenBackGroundColor", 0));
        }
        frameLayout.setOnClickListener(new i2(this));
        MMActivity.initLanguage(this);
        float f16 = (float) this.f135712p;
        View viewFindViewById3 = findViewById(R.id.gd9);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        ScrollableFrameLayout scrollableFrameLayout = (ScrollableFrameLayout) viewFindViewById3;
        if (scrollableFrameLayout.horizontalScroll) {
            scrollableFrameLayout.setTranslationX(f16);
        } else {
            scrollableFrameLayout.setTranslationY(f16);
        }
        scrollableFrameLayout.e(a.f135728f, 300L, new j(scrollableFrameLayout));
        LiteAppLifeCycleEvent liteAppLifeCycleEvent = new LiteAppLifeCycleEvent();
        si siVar = liteAppLifeCycleEvent.f51815g;
        siVar.f214096a = 0;
        siVar.f214098c = wxaLiteAppFragment.f27551h;
        siVar.f214099d = Long.valueOf(wxaLiteAppFragment.f27586o);
        siVar.f214097b = this.f135705f;
        liteAppLifeCycleEvent.e();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        LiteAppLifeCycleEvent liteAppLifeCycleEvent = new LiteAppLifeCycleEvent();
        si siVar = liteAppLifeCycleEvent.f51815g;
        siVar.f214096a = 3;
        WxaLiteAppFragment wxaLiteAppFragment = this.f135706g;
        siVar.f214098c = wxaLiteAppFragment.f27551h;
        siVar.f214099d = Long.valueOf(wxaLiteAppFragment.f27586o);
        siVar.f214097b = this.f135705f;
        liteAppLifeCycleEvent.e();
        LiteAppHalfScreenStatusChangeListener liteAppHalfScreenStatusChangeListener = this.f135710n;
        if (liteAppHalfScreenStatusChangeListener != null) {
            liteAppHalfScreenStatusChangeListener.a(com.tencent.mm.plugin.lite.api.m.ON_STOP);
        }
        if (this.f135713q <= 0 || this.f135714r <= 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "hide");
        jSONObject.put(oa.b.SOURCE, "halfPage");
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).xd(this.f135713q, this.f135714r, "overlayStateChange", jSONObject);
    }

    @Override // androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        LiteAppLifeCycleEvent liteAppLifeCycleEvent = new LiteAppLifeCycleEvent();
        si siVar = liteAppLifeCycleEvent.f51815g;
        siVar.f214096a = 2;
        WxaLiteAppFragment wxaLiteAppFragment = this.f135706g;
        siVar.f214098c = wxaLiteAppFragment.f27551h;
        siVar.f214099d = Long.valueOf(wxaLiteAppFragment.f27586o);
        siVar.f214097b = this.f135705f;
        liteAppLifeCycleEvent.e();
        LiteAppHalfScreenStatusChangeListener liteAppHalfScreenStatusChangeListener = this.f135710n;
        if (liteAppHalfScreenStatusChangeListener != null) {
            liteAppHalfScreenStatusChangeListener.a(com.tencent.mm.plugin.lite.api.m.ON_PAUSE);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws JSONException {
        super.onResume();
        LiteAppHalfScreenStatusChangeListener liteAppHalfScreenStatusChangeListener = this.f135710n;
        if (liteAppHalfScreenStatusChangeListener != null) {
            liteAppHalfScreenStatusChangeListener.a(com.tencent.mm.plugin.lite.api.m.ON_RESUME);
        }
        if (this.f135713q > 0 && this.f135714r > 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "show");
            jSONObject.put(oa.b.SOURCE, "halfPage");
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).xd(this.f135713q, this.f135714r, "overlayStateChange", jSONObject);
        }
        LiteAppLifeCycleEvent liteAppLifeCycleEvent = new LiteAppLifeCycleEvent();
        si siVar = liteAppLifeCycleEvent.f51815g;
        siVar.f214096a = 1;
        WxaLiteAppFragment wxaLiteAppFragment = this.f135706g;
        siVar.f214098c = wxaLiteAppFragment.f27551h;
        siVar.f214099d = Long.valueOf(wxaLiteAppFragment.f27586o);
        siVar.f214097b = this.f135705f;
        liteAppLifeCycleEvent.e();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        LiteAppHalfScreenStatusChangeListener liteAppHalfScreenStatusChangeListener = this.f135710n;
        if (liteAppHalfScreenStatusChangeListener != null) {
            liteAppHalfScreenStatusChangeListener.a(com.tencent.mm.plugin.lite.api.m.ON_START);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        LiteAppHalfScreenStatusChangeListener liteAppHalfScreenStatusChangeListener = this.f135710n;
        if (liteAppHalfScreenStatusChangeListener != null) {
            liteAppHalfScreenStatusChangeListener.a(com.tencent.mm.plugin.lite.api.m.ON_STOP);
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16) {
            vr.b2 b2Var = (vr.b2) bv4.n0.c(vr.b2.class);
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((a15.c0) b2Var).aa(context, this);
            return;
        }
        vr.b2 b2Var2 = (vr.b2) bv4.n0.c(vr.b2.class);
        Context context2 = a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        ((a15.c0) b2Var2).fa(context2, this);
    }

    @Override // com.tencent.liteapp.ui.a
    public void r6() {
    }

    @Override // com.tencent.liteapp.ui.a
    public void setIsPopGestureEnabled(boolean z16) {
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        LiteAppCenter.publishGlobalEventToTopPage(this.f135706g.f27586o, "app.screenshot", (JSONObject) null);
    }

    @Override // com.tencent.liteapp.ui.a
    public void v() {
    }
}
