package com.tencent.mm.plugin.game.luggage;

import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.game.report.api.GameWebPerformanceInfo;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.plugin.webview.luggage.ipc.ActiveMainProcessTask;
import com.tencent.mm.plugin.webview.luggage.u1;
import com.tencent.mm.plugin.webview.luggage.z2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.nc;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import hx.x1;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import vj.w6;
import vr.b2;

/* loaded from: classes6.dex */
public class LuggageGameWebViewUI extends MMSecDataActivity implements ue.n, i7 {

    /* renamed from: m */
    public static final /* synthetic */ int f131083m = 0;

    /* renamed from: e */
    public com.tencent.mm.plugin.game.luggage.page.f f131084e;

    /* renamed from: h */
    public com.tencent.mm.plugin.game.luggage.page.l f131087h;

    /* renamed from: f */
    public int f131085f = -1;

    /* renamed from: g */
    public boolean f131086g = true;

    /* renamed from: i */
    public final ConcurrentHashMap f131088i = new ConcurrentHashMap();

    /* loaded from: classes.dex */
    public static class a implements com.tencent.mm.ipcinvoker.j {
        private a() {
        }

        @Override // com.tencent.mm.ipcinvoker.j
        public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
            Bundle bundle = (Bundle) obj;
            if (bundle == null) {
                return;
            }
            String string = bundle.getString("key_open_business_type");
            String string2 = bundle.getString("key_back_appid");
            m2.j("MicroMsg.LuggageGameWebViewUI", "gamelog main process OpenBusinessViewUtil.launchBackApp businessType =%s ,appId = %s", string, string2);
            ((cs.s0) ((ds.r0) bv4.n0.c(ds.r0.class))).da(string, "", string2, 0, "");
        }
    }

    public final void L6() {
        com.tencent.mm.plugin.game.luggage.page.f fVar = this.f131084e;
        if (fVar == null || fVar.e()) {
            return;
        }
        O6();
        finish();
    }

    public com.tencent.mm.plugin.game.luggage.page.l M6(zc.x xVar, Bundle bundle) {
        return new com.tencent.mm.plugin.game.luggage.page.l(xVar, null, bundle);
    }

    public com.tencent.mm.plugin.game.luggage.page.x0 N6(Bundle bundle, String str) {
        String string = bundle.getString("float_ball_key");
        boolean z16 = bundle.getBoolean("float_layer_page", false);
        m2.j("MicroMsg.LuggageGameWebViewUI", "createPage ConstantsUI.WebViewUI.KextData = " + getIntent().getStringExtra("key_extData"), null);
        bundle.putString("key_extData", getIntent().getStringExtra("key_extData"));
        if (!x8.K0(string)) {
            return new com.tencent.mm.plugin.game.luggage.page.x0(this.f131084e.f443465j, zc.q0.a(getContext(), Integer.valueOf(z2.b(string))), bundle);
        }
        if (z16) {
            return new com.tencent.mm.plugin.game.luggage.page.a(this.f131084e.f443465j, null, bundle);
        }
        if (!bundle.containsKey("game_tab_data")) {
            zc.o0 o0VarG = p1.g(getContext(), str);
            return o0VarG != null ? new com.tencent.mm.plugin.game.luggage.page.c1(this.f131084e.f443465j, o0VarG, bundle) : new com.tencent.mm.plugin.game.luggage.page.x0(this.f131084e.f443465j, null, bundle);
        }
        this.f131087h = M6(this.f131084e.f443465j, bundle);
        P6();
        return this.f131087h;
    }

    public void O6() {
    }

    public void P6() {
    }

    public final void Q6() {
        boolean z16;
        GameFloatLayerInfo gameFloatLayerInfo;
        this.f131085f = getIntent().getIntExtra("screen_orientation", -1);
        boolean booleanExtra = getIntent().getBooleanExtra("from_shortcut", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("from_game_tab", false);
        if (!booleanExtra && !(!x8.K0(getIntent().getStringExtra("float_ball_key"))) && !booleanExtra2) {
            overridePendingTransition(nc.f196249e, nc.f196250f);
        }
        if (getIntent().getBooleanExtra("game_from_detail_back", false)) {
            overridePendingTransition(nc.f196247c, nc.f196248d);
        }
        new ActiveMainProcessTask().d();
        m2.j("MicroMsg.LuggageGameWebViewUI", "onCreate, startTime: %d, now: %d", Long.valueOf(getIntent().getLongExtra("start_activity_time", System.currentTimeMillis())), Long.valueOf(System.currentTimeMillis()));
        String stringExtra = getIntent().getStringExtra("rawUrl");
        if (x8.K0(stringExtra)) {
            m2.e("MicroMsg.LuggageGameWebViewUI", "url is null", null);
            return;
        }
        if (getIntent().getBooleanExtra("shouldCheckLimitedMode", true) && ((w6) rg0.j1.s(w6.class)).isTeenMode()) {
            stringExtra = ((w6) rg0.j1.s(w6.class)).c9();
            getIntent().putExtra("rawUrl", stringExtra);
        }
        GameWebPerformanceInfo gameWebPerformanceInfoB = GameWebPerformanceInfo.b(stringExtra);
        gameWebPerformanceInfoB.f64176d = stringExtra;
        gameWebPerformanceInfoB.f64188s = getIntent().getLongExtra("gamecenterui_createtime", 0L);
        gameWebPerformanceInfoB.f64189t = getIntent().getLongExtra("start_activity_time", System.currentTimeMillis());
        gameWebPerformanceInfoB.f64187r = getIntent().getLongExtra("start_time", gameWebPerformanceInfoB.f64189t);
        gameWebPerformanceInfoB.f64194y = System.currentTimeMillis();
        gameWebPerformanceInfoB.f64178f = 1;
        gameWebPerformanceInfoB.f64181i = 1;
        m2.j("MicroMsg.LuggageGameWebViewUI", "url: %s, __Time__\uff0c startTime: %d, gamecenterCreate: %d,startWebUI: %d, webUICreate: %d", stringExtra, Long.valueOf(gameWebPerformanceInfoB.f64187r), Long.valueOf(gameWebPerformanceInfoB.f64188s), Long.valueOf(gameWebPerformanceInfoB.f64189t), Long.valueOf(gameWebPerformanceInfoB.f64194y));
        kk4.d0.a(stringExtra);
        kk4.d0.i(stringExtra, System.currentTimeMillis());
        kk4.d0.j(stringExtra, System.currentTimeMillis());
        kk4.d0.e(stringExtra, gameWebPerformanceInfoB.f64187r);
        getWindow().setFlags(TPMediaCodecProfileLevel.HEVCMainTierLevel62, TPMediaCodecProfileLevel.HEVCMainTierLevel62);
        getWindow().setFormat(-3);
        com.tencent.mm.plugin.game.luggage.page.f fVar = new com.tencent.mm.plugin.game.luggage.page.f(this);
        this.f131084e = fVar;
        R6(fVar.f443458c);
        com.tencent.mm.plugin.game.luggage.page.f fVar2 = this.f131084e;
        fVar2.f131470l = new j0(this);
        fVar2.f443462g = new k0(this);
        GameWebViewLaunchParams gameWebViewLaunchParams = (GameWebViewLaunchParams) getIntent().getParcelableExtra("launchParams");
        if (gameWebViewLaunchParams == null || (gameFloatLayerInfo = gameWebViewLaunchParams.f131077d) == null) {
            z16 = false;
        } else {
            GameWebPerformanceInfo gameWebPerformanceInfoB2 = GameWebPerformanceInfo.b(gameFloatLayerInfo.f131064d);
            gameWebPerformanceInfoB2.f64176d = gameFloatLayerInfo.f131064d;
            gameWebPerformanceInfoB2.f64188s = getIntent().getLongExtra("gamecenterui_createtime", 0L);
            gameWebPerformanceInfoB2.f64189t = getIntent().getLongExtra("start_activity_time", System.currentTimeMillis());
            gameWebPerformanceInfoB2.f64187r = getIntent().getLongExtra("start_time", gameWebPerformanceInfoB2.f64189t);
            gameWebPerformanceInfoB2.f64194y = System.currentTimeMillis();
            gameWebPerformanceInfoB2.f64178f = 1;
            gameWebPerformanceInfoB2.f64181i = 1;
            kk4.d0.i(gameFloatLayerInfo.f131064d, System.currentTimeMillis());
            Bundle bundle = new Bundle();
            bundle.putString("rawUrl", gameFloatLayerInfo.f131064d);
            bundle.putBoolean("show_full_screen", gameFloatLayerInfo.f131065e);
            bundle.putInt("screen_orientation", gameFloatLayerInfo.f131066f);
            bundle.putBoolean("float_layer_page", true);
            bundle.putBoolean("needAnimation", false);
            bundle.putInt("customize_status_bar_color", getIntent().getIntExtra("customize_status_bar_color", 0));
            bundle.putString("customize_status_bar_color", getIntent().getStringExtra("status_bar_style"));
            this.f131084e.h(gameFloatLayerInfo.f131064d, bundle, false);
            z16 = true;
        }
        if (z16) {
            gameWebPerformanceInfoB.f64185p = 1;
            new Handler().postDelayed(new l0(this, stringExtra), 300L);
        } else {
            this.f131084e.g(stringExtra, getIntent().getExtras());
        }
        if (getIntent().getBooleanExtra("from_download_floagt_ball_shutdown_entrance", false)) {
            new Handler().postDelayed(new m0(this), 300L);
        }
    }

    public void R6(View view) {
        setContentView(this.f131084e.f443458c);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return this.f131085f;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity
    public void initSwipeBack() {
        fixStatusbar(false);
        super.initSwipeBack();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean noActionBar() {
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        this.f131084e.f443461f.g(i16, i17, intent);
        if (i16 == 10011) {
            L6();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!pv2.j.b(this.f131084e.b())) {
            vt2.i1 i1Var = pv2.f.f331121a;
            if (i1Var != null) {
                i1Var.onCancel();
            }
            pv2.f.f331121a = null;
            L6();
            return;
        }
        if (pv2.j.f331130d == 0) {
            return;
        }
        ((x1) bv4.n0.c(x1.class)).getClass();
        String appId = pv2.j.f331128b;
        String str = pv2.j.f331129c;
        p0 p0Var = new p0(this);
        kotlin.jvm.internal.o.g(appId, "appId");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        js1.l lVar2 = new js1.l();
        lVar2.f283861d = appId;
        lVar.f66574a = lVar2;
        lVar.f66575b = new js1.m();
        lVar.f66576c = "/cgi-bin/mmgame-bin/getcloudgamedownloadinfo";
        lVar.f66577d = 4786;
        com.tencent.mm.ipcinvoker.wx_extension.h0.a(lVar.a(), new rs1.q(p0Var, this, str, appId, 1));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Q6();
        com.tencent.mm.plugin.game.commlib.util.i.a(this);
        i0.f131152a.getAndIncrement();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        super.onCreateBeforeSetContentView();
        supportRequestWindowFeature(10);
        supportRequestWindowFeature(1);
        supportRequestWindowFeature(9);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        pv2.j.f331127a = false;
        pv2.j.f331128b = null;
        pv2.j.f331129c = null;
        WeakReference weakReference = pv2.j.f331131e;
        if (weakReference != null) {
            weakReference.clear();
        }
        pv2.j.f331131e = null;
        m2.j("MicroMsg.LuggageGameWebViewUI", "onDestroy", null);
        com.tencent.mm.plugin.game.commlib.util.i.f(this);
        h0.f131149a = null;
        h0.f131150b = 0L;
        ConcurrentHashMap concurrentHashMap = this.f131088i;
        Iterator it = concurrentHashMap.values().iterator();
        while (it.hasNext()) {
            this.f131084e.f443458c.removeView((View) it.next());
        }
        concurrentHashMap.clear();
        this.f131084e.a();
        com.tencent.mm.plugin.wepkg.event.h.f178116a.clear();
        m2.j("MicroMsg.LuggageGameWebViewUI", "fixInputMethodManagerLeak", null);
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager != null) {
            m2.j("MicroMsg.LuggageGameWebViewUI", "fixInputMethodManagerLeak, imm", null);
            String[] strArr = {"mCurRootView", "mServedView", "mNextServedView"};
            for (int i16 = 0; i16 < 3; i16++) {
                try {
                    Field declaredField = inputMethodManager.getClass().getDeclaredField(strArr[i16]);
                    if (!declaredField.isAccessible()) {
                        declaredField.setAccessible(true);
                    }
                    Object obj = declaredField.get(inputMethodManager);
                    if (obj != null && (obj instanceof View)) {
                        View view = (View) obj;
                        if (!(view.getContext() instanceof ContextWrapper)) {
                            if (view.getContext() != this) {
                                break;
                            } else {
                                declaredField.set(inputMethodManager, null);
                            }
                        } else if (((ContextWrapper) view.getContext()).getBaseContext() == this) {
                            declaredField.set(inputMethodManager, null);
                        }
                    }
                } catch (Throwable th6) {
                    m2.n("MicroMsg.LuggageGameWebViewUI", th6, "", new Object[0]);
                }
            }
        }
        i0.a();
        Bundle bundleExtra = getIntent().getBundleExtra("key_bundle_ext_data");
        if (bundleExtra != null && bundleExtra.getBoolean("key_open_by_sdk", false)) {
            m2.j("MicroMsg.LuggageGameWebViewUI", "gamelog OpenBusinessViewUtil.launchBackApp businessType =%s ,appId = %s", bundleExtra.getString("key_open_business_type"), bundleExtra.getString("key_back_appid"));
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundleExtra, a.class, null);
        }
        super.onDestroy();
        System.gc();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        m2.j("MicroMsg.LuggageGameWebViewUI", "onNewIntent, time: " + System.currentTimeMillis(), null);
        if (intent == null) {
            m2.s("MicroMsg.LuggageGameWebViewUI", "onNewIntent with null", null);
            return;
        }
        super.onNewIntent(intent);
        setIntent(intent);
        Q6();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m2.j("MicroMsg.LuggageGameWebViewUI", "onPause", null);
        hideVKB();
        u1.f172595b = false;
        zc.k kVarB = this.f131084e.b();
        if (kVarB != null) {
            kVarB.e();
        }
        com.tencent.mm.plugin.game.luggage.page.l lVar = this.f131087h;
        if (lVar != null) {
            lVar.Y();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m2.j("MicroMsg.LuggageGameWebViewUI", "onResume, time: " + System.currentTimeMillis(), null);
        u1.f172595b = true;
        com.tencent.mm.plugin.game.luggage.page.f fVar = this.f131084e;
        zc.k kVarB = fVar.b();
        if (kVarB != null) {
            kVarB.h();
        }
        fVar.k();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        m2.j("MicroMsg.LuggageGameWebViewUI", "onWindowFocusChanged, hasFocus: %b, time: %d", Boolean.valueOf(z16), Long.valueOf(System.currentTimeMillis()));
        if (z16 && oq4.l.f()) {
            ((a15.c0) ((b2) bv4.n0.c(b2.class))).aa(a3.f181960a, this);
        } else {
            ((a15.c0) ((b2) bv4.n0.c(b2.class))).fa(a3.f181960a, this);
        }
        super.onWindowFocusChanged(z16);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setMMOrientation() {
        int i16 = this.f131085f;
        if (i16 != -1) {
            setRequestedOrientation(i16);
            return;
        }
        boolean z16 = getSharedPreferences(a3.e(), 4).getBoolean("settings_landscape_mode", false);
        this.landscapeMode = z16;
        if (z16) {
            setRequestedOrientation(-1);
        } else {
            setRequestedOrientation(1);
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean supportNavigationSwipeBack() {
        return !getIntent().getBooleanExtra("disable_game_page_swipe", false);
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        try {
            zc.u0 u0Var = (zc.u0) u1.b().getLast();
            if ((u0Var instanceof com.tencent.mm.plugin.game.luggage.page.x0) && ((com.tencent.mm.plugin.game.luggage.page.x0) u0Var).v(1048576)) {
                u0Var.f443451i.c(new q0(this));
            }
        } catch (NoSuchElementException unused) {
            m2.e("MicroMsg.LuggageGameWebViewUI", "LuggagePageStackList size:%s", Integer.valueOf(u1.b().size()));
        }
    }
}
