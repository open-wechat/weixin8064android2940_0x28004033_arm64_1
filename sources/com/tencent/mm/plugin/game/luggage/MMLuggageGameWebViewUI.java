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
import com.tencent.mm.plugin.webview.luggage.z2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nc;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.lang.reflect.Field;
import vj.w6;

/* loaded from: classes6.dex */
public class MMLuggageGameWebViewUI extends MMSecDataActivity implements ue.n {

    /* renamed from: e */
    public com.tencent.mm.plugin.game.luggage.page.f f131094e;

    /* renamed from: f */
    public int f131095f = -1;

    /* renamed from: g */
    public boolean f131096g = true;

    /* renamed from: h */
    public com.tencent.mm.plugin.game.luggage.page.l f131097h;

    public com.tencent.mm.plugin.game.luggage.page.x0 L6(Bundle bundle, String str) {
        String string = bundle.getString("float_ball_key");
        boolean z16 = bundle.getBoolean("float_layer_page", false);
        if (!x8.K0(string)) {
            return new com.tencent.mm.plugin.game.luggage.page.x0(this.f131094e.f443465j, zc.q0.a(getContext(), Integer.valueOf(z2.b(string))), bundle);
        }
        if (z16) {
            return new com.tencent.mm.plugin.game.luggage.page.a(this.f131094e.f443465j, null, bundle);
        }
        if (!bundle.containsKey("game_tab_data")) {
            zc.o0 o0VarG = p1.g(getContext(), str);
            return o0VarG != null ? new com.tencent.mm.plugin.game.luggage.page.c1(this.f131094e.f443465j, o0VarG, bundle) : new com.tencent.mm.plugin.game.luggage.page.x0(this.f131094e.f443465j, null, bundle);
        }
        this.f131097h = new com.tencent.mm.plugin.game.luggage.page.l(this.f131094e.f443465j, null, bundle);
        N6();
        return this.f131097h;
    }

    public void M6() {
    }

    public void N6() {
    }

    public void O6(View view) {
        setContentView(this.f131094e.f443458c);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return this.f131095f;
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
        this.f131094e.f443461f.g(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f131094e.e()) {
            return;
        }
        M6();
        finish();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        boolean z16;
        GameFloatLayerInfo gameFloatLayerInfo;
        super.onCreate(bundle);
        this.f131095f = getIntent().getIntExtra("screen_orientation", -1);
        boolean booleanExtra = getIntent().getBooleanExtra("from_shortcut", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("from_game_tab", false);
        if (!booleanExtra && !(!x8.K0(getIntent().getStringExtra("float_ball_key"))) && !booleanExtra2) {
            overridePendingTransition(nc.f196249e, nc.f196250f);
        }
        if (getIntent().getBooleanExtra("game_from_detail_back", false)) {
            overridePendingTransition(nc.f196247c, nc.f196248d);
        }
        new ActiveMainProcessTask().d();
        m2.j("MicroMsg.MMLuggageGameWebViewUI", "onCreate, startTime: %d, now: %d", Long.valueOf(getIntent().getLongExtra("start_activity_time", System.currentTimeMillis())), Long.valueOf(System.currentTimeMillis()));
        String stringExtra = getIntent().getStringExtra("rawUrl");
        if (x8.K0(stringExtra)) {
            m2.e("MicroMsg.MMLuggageGameWebViewUI", "url is null", null);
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
        m2.j("MicroMsg.MMLuggageGameWebViewUI", "url: %s, __Time__\uff0c startTime: %d, gamecenterCreate: %d,startWebUI: %d, webUICreate: %d", stringExtra, Long.valueOf(gameWebPerformanceInfoB.f64187r), Long.valueOf(gameWebPerformanceInfoB.f64188s), Long.valueOf(gameWebPerformanceInfoB.f64189t), Long.valueOf(gameWebPerformanceInfoB.f64194y));
        kk4.d0.a(stringExtra);
        kk4.d0.i(stringExtra, System.currentTimeMillis());
        kk4.d0.j(stringExtra, System.currentTimeMillis());
        kk4.d0.e(stringExtra, gameWebPerformanceInfoB.f64187r);
        com.tencent.mm.plugin.game.commlib.util.i.a(this);
        getWindow().setFlags(TPMediaCodecProfileLevel.HEVCMainTierLevel62, TPMediaCodecProfileLevel.HEVCMainTierLevel62);
        getWindow().setFormat(-3);
        com.tencent.mm.plugin.game.luggage.page.f fVar = new com.tencent.mm.plugin.game.luggage.page.f(this);
        this.f131094e = fVar;
        O6(fVar.f443458c);
        com.tencent.mm.plugin.game.luggage.page.f fVar2 = this.f131094e;
        fVar2.f131470l = new b1(this);
        fVar2.f443462g = new c1(this);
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
            Bundle bundle2 = new Bundle();
            bundle2.putString("rawUrl", gameFloatLayerInfo.f131064d);
            bundle2.putBoolean("show_full_screen", gameFloatLayerInfo.f131065e);
            bundle2.putInt("screen_orientation", gameFloatLayerInfo.f131066f);
            bundle2.putBoolean("float_layer_page", true);
            bundle2.putBoolean("needAnimation", false);
            bundle2.putInt("customize_status_bar_color", getIntent().getIntExtra("customize_status_bar_color", 0));
            bundle2.putString("customize_status_bar_color", getIntent().getStringExtra("status_bar_style"));
            this.f131094e.h(gameFloatLayerInfo.f131064d, bundle2, false);
            z16 = true;
        }
        if (z16) {
            gameWebPerformanceInfoB.f64185p = 1;
            new Handler().postDelayed(new d1(this, stringExtra), 300L);
        } else {
            this.f131094e.g(stringExtra, getIntent().getExtras());
        }
        if (getIntent().getBooleanExtra("from_download_floagt_ball_shutdown_entrance", false)) {
            new Handler().postDelayed(new e1(this), 300L);
        }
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
        super.onDestroy();
        m2.j("MicroMsg.MMLuggageGameWebViewUI", "onDestroy", null);
        com.tencent.mm.plugin.game.commlib.util.i.f(this);
        h0.f131149a = null;
        h0.f131150b = 0L;
        this.f131094e.a();
        com.tencent.mm.plugin.wepkg.event.h.f178116a.clear();
        m2.j("MicroMsg.MMLuggageGameWebViewUI", "fixInputMethodManagerLeak", null);
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager != null) {
            m2.j("MicroMsg.MMLuggageGameWebViewUI", "fixInputMethodManagerLeak, imm", null);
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
                    m2.n("MicroMsg.MMLuggageGameWebViewUI", th6, "", new Object[0]);
                }
            }
        }
        System.gc();
        i0.a();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m2.j("MicroMsg.MMLuggageGameWebViewUI", "onPause", null);
        hideVKB();
        zc.k kVarB = this.f131094e.b();
        if (kVarB != null) {
            kVarB.e();
        }
        com.tencent.mm.plugin.game.luggage.page.l lVar = this.f131097h;
        if (lVar != null) {
            lVar.Y();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m2.j("MicroMsg.MMLuggageGameWebViewUI", "onResume, time: " + System.currentTimeMillis(), null);
        com.tencent.mm.plugin.game.luggage.page.f fVar = this.f131094e;
        zc.k kVarB = fVar.b();
        if (kVarB != null) {
            kVarB.h();
        }
        fVar.k();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        m2.j("MicroMsg.MMLuggageGameWebViewUI", "onWindowFocusChanged, hasFocus: %b, time: %d", Boolean.valueOf(z16), Long.valueOf(System.currentTimeMillis()));
        super.onWindowFocusChanged(z16);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setMMOrientation() {
        int i16 = this.f131095f;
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
}
