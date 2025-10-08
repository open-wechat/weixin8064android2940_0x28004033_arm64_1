package com.tencent.liteapp.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.ext.ui.SwipeBackActivity;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import io.flutter.Log;
import io.flutter.embedding.android.FlutterActivityLaunchConfigs;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.android.TransparencyMode;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.platform.PlatformPlugin;
import io.flutter.view.FlutterMain;
import java.util.Map;

/* loaded from: classes12.dex */
public class WxaLiteAppBaseUI extends SwipeBackActivity implements uf5.l, sf5.b {

    /* renamed from: g */
    public String f27555g;

    /* renamed from: h */
    public uf5.a f27556h;

    /* renamed from: i */
    public WxaLiteAppInfo f27557i;

    /* renamed from: m */
    public boolean f27558m = false;

    /* renamed from: n */
    public View f27559n;

    /* renamed from: o */
    public LiteAppCenter.PageInfo f27560o;

    /* renamed from: p */
    public int f27561p;

    static {
        FlutterActivityLaunchConfigs.BackgroundMode.opaque.name();
    }

    public WxaLiteAppBaseUI() {
        LiteAppCenter.initLib();
    }

    public View I6() {
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.addView(this.f27556h.f(null, null, null), new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    public void J6() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        DisplayMetrics displayMetrics2 = LiteAppCenter.mDisplayMetrics;
        if (displayMetrics2 != null) {
            displayMetrics.setTo(displayMetrics2);
        }
    }

    @Override // io.flutter.embedding.android.FlutterEngineConfigurator
    public void cleanUpFlutterEngine(FlutterEngine flutterEngine) {
    }

    @Override // io.flutter.embedding.android.FlutterEngineConfigurator
    public void configureFlutterEngine(FlutterEngine flutterEngine) {
    }

    @Override // uf5.l, sf5.b
    public Activity getActivity() {
        return this;
    }

    @Override // uf5.l
    public String getAppBundlePath() {
        String dataString;
        return (((getApplicationInfo().flags & 2) != 0) && "android.intent.action.RUN".equals(getIntent().getAction()) && (dataString = getIntent().getDataString()) != null) ? dataString : FlutterMain.findAppBundlePath();
    }

    @Override // uf5.l
    public String getCachedEngineId() {
        return getIntent().getStringExtra("cached_engine_id");
    }

    @Override // uf5.l
    public Context getContext() {
        return this;
    }

    @Override // uf5.l
    public String getDartEntrypointFunctionName() {
        if (getIntent().hasExtra("dart_entrypoint")) {
            return getIntent().getStringExtra("dart_entrypoint");
        }
        try {
            Bundle bundle = getPackageManager().getActivityInfo(getComponentName(), 128).metaData;
            String string = bundle != null ? bundle.getString("io.flutter.Entrypoint") : null;
            return string != null ? string : FlattProperty.PROC_MM;
        } catch (PackageManager.NameNotFoundException unused) {
            return FlattProperty.PROC_MM;
        }
    }

    @Override // uf5.l
    public sf5.b getFlutterActivity() {
        return this;
    }

    @Override // sf5.b
    /* renamed from: getFlutterEngineId */
    public int getF27495f() {
        return this.f27561p;
    }

    @Override // sf5.b
    public String getFlutterViewId() {
        if (getIntent().hasExtra("activityId") && !TextUtils.isEmpty(getIntent().getStringExtra("activityId"))) {
            return getIntent().getStringExtra("activityId");
        }
        if (TextUtils.isEmpty(this.f27555g)) {
            this.f27555g = String.format("%d-%d", Long.valueOf(System.currentTimeMillis()), Integer.valueOf(hashCode()));
        }
        return this.f27555g;
    }

    @Override // sf5.b
    public String getFlutterViewName() {
        return getIntent().hasExtra(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME) ? getIntent().getStringExtra(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME) : "";
    }

    @Override // sf5.b
    /* renamed from: getFlutterViewParams */
    public Map getD() {
        if (!getIntent().hasExtra("params")) {
            return null;
        }
        getIntent().getSerializableExtra("params");
        return null;
    }

    @Override // uf5.l
    public String getInitialRoute() {
        if (getIntent().hasExtra("initial_route")) {
            return getIntent().getStringExtra("initial_route");
        }
        try {
            Bundle bundle = getPackageManager().getActivityInfo(getComponentName(), 128).metaData;
            String string = bundle != null ? bundle.getString("io.flutter.InitialRoute") : null;
            return string != null ? string : "/";
        } catch (PackageManager.NameNotFoundException unused) {
            return "/";
        }
    }

    @Override // uf5.l
    public RenderMode getRenderMode() {
        return (getIntent().hasExtra("background_mode") ? FlutterActivityLaunchConfigs.BackgroundMode.valueOf(getIntent().getStringExtra("background_mode")) : FlutterActivityLaunchConfigs.BackgroundMode.opaque) == FlutterActivityLaunchConfigs.BackgroundMode.opaque ? RenderMode.surface : RenderMode.texture;
    }

    @Override // uf5.l
    public TransparencyMode getTransparencyMode() {
        if (this.f27558m) {
            return TransparencyMode.transparent;
        }
        return (getIntent().hasExtra("background_mode") ? FlutterActivityLaunchConfigs.BackgroundMode.valueOf(getIntent().getStringExtra("background_mode")) : FlutterActivityLaunchConfigs.BackgroundMode.opaque) == FlutterActivityLaunchConfigs.BackgroundMode.opaque ? TransparencyMode.opaque : TransparencyMode.transparent;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        this.f27556h.c(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f27556h.d(true, false);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        LiteAppReferrerInfo liteAppReferrerInfo;
        WxaLiteAppInfo wxaLiteAppInfo;
        LiteAppReferrerInfo liteAppReferrerInfo2;
        LiteAppOpenScene liteAppOpenScene;
        try {
            Bundle bundle2 = getPackageManager().getActivityInfo(getComponentName(), 128).metaData;
            if (bundle2 != null) {
                int i16 = bundle2.getInt("io.flutter.embedding.android.NormalTheme", -1);
                if (i16 != -1) {
                    setTheme(i16);
                }
            } else {
                Log.d("FlutterActivity", "Using the launch theme as normal theme.");
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("FlutterActivity", "Could not read meta-data for FlutterActivity. Using the launch theme as normal theme.");
        }
        super.onCreate(bundle);
        J6();
        if (!qf5.n.i().m()) {
            finish();
            return;
        }
        ((androidx.lifecycle.b0) getLifecycle()).f(androidx.lifecycle.m.ON_CREATE);
        LiteAppReporter liteAppReporter = WxaLiteAppUI.f27619y1;
        if (liteAppReporter == null || (wxaLiteAppInfo = this.f27557i) == null || (liteAppReferrerInfo2 = wxaLiteAppInfo.referrerInfo) == null || (liteAppOpenScene = liteAppReferrerInfo2.scene) == null) {
            Object[] objArr = new Object[4];
            objArr[0] = Boolean.valueOf(liteAppReporter != null);
            objArr[1] = Boolean.valueOf(this.f27557i != null);
            WxaLiteAppInfo wxaLiteAppInfo2 = this.f27557i;
            objArr[2] = Boolean.valueOf((wxaLiteAppInfo2 == null || wxaLiteAppInfo2.referrerInfo == null) ? false : true);
            WxaLiteAppInfo wxaLiteAppInfo3 = this.f27557i;
            objArr[3] = Boolean.valueOf((wxaLiteAppInfo3 == null || (liteAppReferrerInfo = wxaLiteAppInfo3.referrerInfo) == null || liteAppReferrerInfo.scene == null) ? false : true);
            rc.c.b("WxaLiteAp.WxaLiteAppBaseUI", String.format("Failed to set scene - reporter: %b, appInfo: %b, referrerInfo: %b, scene: %b", objArr), new Object[0]);
        } else {
            liteAppReporter.setScene(liteAppOpenScene.getValue());
        }
        uf5.a aVar = new uf5.a(this, this.f27561p, WxaLiteAppUI.f27619y1);
        this.f27556h = aVar;
        this.f27561p = aVar.f372716a;
        aVar.e();
        View viewI6 = I6();
        this.f27559n = viewI6;
        setContentView(viewI6);
    }

    @Override // com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onDestroy();
        uf5.a aVar = this.f27556h;
        if (aVar != null) {
            aVar.g(false);
            ((androidx.lifecycle.b0) getLifecycle()).f(androidx.lifecycle.m.ON_DESTROY);
        }
    }

    @Override // uf5.l
    public void onFlutterUiDisplayed() {
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.f27556h.h(intent);
    }

    @Override // com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f27556h.i();
        ((androidx.lifecycle.b0) getLifecycle()).f(androidx.lifecycle.m.ON_PAUSE);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.f27556h.j();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        this.f27556h.k(i16, strArr, iArr);
    }

    @Override // com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onResume();
        ((androidx.lifecycle.b0) getLifecycle()).f(androidx.lifecycle.m.ON_RESUME);
        this.f27556h.l();
    }

    @Override // com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        ((androidx.lifecycle.b0) getLifecycle()).f(androidx.lifecycle.m.ON_START);
        this.f27556h.m();
    }

    @Override // com.tencent.mm.ext.ui.SwipeBackActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.f27556h.n();
        ((androidx.lifecycle.b0) getLifecycle()).f(androidx.lifecycle.m.ON_STOP);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i16) {
        this.f27556h.o(i16);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onUserLeaveHint() {
        this.f27556h.p();
    }

    @Override // uf5.l
    public PlatformPlugin providePlatformPlugin(Activity activity, FlutterEngine flutterEngine) {
        if (activity == null || flutterEngine == null) {
            return null;
        }
        return new PlatformPlugin(this, flutterEngine.getPlatformChannel());
    }

    @Override // uf5.l
    public boolean shouldAttachEngineToActivity() {
        return true;
    }

    @Override // sf5.b
    public Object getActivity() {
        return this;
    }
}
