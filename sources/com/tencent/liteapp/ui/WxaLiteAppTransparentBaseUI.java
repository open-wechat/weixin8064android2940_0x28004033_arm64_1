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
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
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
public class WxaLiteAppTransparentBaseUI extends AppCompatActivity implements uf5.l, sf5.b {

    /* renamed from: e */
    public String f27598e;

    /* renamed from: f */
    public uf5.a f27599f;

    /* renamed from: g */
    public WxaLiteAppInfo f27600g;

    /* renamed from: h */
    public boolean f27601h = false;

    /* renamed from: i */
    public View f27602i;

    /* renamed from: m */
    public LiteAppCenter.PageInfo f27603m;

    /* renamed from: n */
    public int f27604n;

    static {
        FlutterActivityLaunchConfigs.BackgroundMode.opaque.name();
    }

    public WxaLiteAppTransparentBaseUI() {
        LiteAppCenter.initLib();
    }

    public View F6() {
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.addView(this.f27599f.f(null, null, null), new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    public void G6() {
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
        return this.f27604n;
    }

    @Override // sf5.b
    public String getFlutterViewId() {
        if (getIntent().hasExtra("activityId") && !TextUtils.isEmpty(getIntent().getStringExtra("activityId"))) {
            return getIntent().getStringExtra("activityId");
        }
        if (TextUtils.isEmpty(this.f27598e)) {
            this.f27598e = String.format("%d-%d", Long.valueOf(System.currentTimeMillis()), Integer.valueOf(hashCode()));
        }
        return this.f27598e;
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
        if (this.f27601h) {
            return TransparencyMode.transparent;
        }
        return (getIntent().hasExtra("background_mode") ? FlutterActivityLaunchConfigs.BackgroundMode.valueOf(getIntent().getStringExtra("background_mode")) : FlutterActivityLaunchConfigs.BackgroundMode.opaque) == FlutterActivityLaunchConfigs.BackgroundMode.opaque ? TransparencyMode.opaque : TransparencyMode.transparent;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        this.f27599f.c(i16, i17, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f27599f.d(true, false);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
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
        G6();
        if (qf5.n.i().m()) {
            ((androidx.lifecycle.b0) getLifecycle()).f(androidx.lifecycle.m.ON_CREATE);
            LiteAppReporter liteAppReporter = WxaLiteAppUI.f27619y1;
            if (liteAppReporter == null || (wxaLiteAppInfo = this.f27600g) == null || (liteAppReferrerInfo2 = wxaLiteAppInfo.referrerInfo) == null || (liteAppOpenScene = liteAppReferrerInfo2.scene) == null) {
                Object[] objArr = new Object[4];
                objArr[0] = Boolean.valueOf(liteAppReporter != null);
                objArr[1] = Boolean.valueOf(this.f27600g != null);
                WxaLiteAppInfo wxaLiteAppInfo2 = this.f27600g;
                objArr[2] = Boolean.valueOf((wxaLiteAppInfo2 == null || wxaLiteAppInfo2.referrerInfo == null) ? false : true);
                WxaLiteAppInfo wxaLiteAppInfo3 = this.f27600g;
                objArr[3] = Boolean.valueOf((wxaLiteAppInfo3 == null || (liteAppReferrerInfo = wxaLiteAppInfo3.referrerInfo) == null || liteAppReferrerInfo.scene == null) ? false : true);
                rc.c.b("WxaLiteAp.WxaLiteAppTransparentBaseUI", String.format("Failed to set scene - reporter: %b, appInfo: %b, referrerInfo: %b, scene: %b", objArr), new Object[0]);
            } else {
                liteAppReporter.setScene(liteAppOpenScene.getValue());
            }
            uf5.a aVar = new uf5.a(this, this.f27604n, WxaLiteAppUI.f27619y1);
            this.f27599f = aVar;
            this.f27604n = aVar.f372716a;
            aVar.e();
            View viewF6 = F6();
            this.f27602i = viewF6;
            setContentView(viewF6);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        uf5.a aVar = this.f27599f;
        if (aVar != null) {
            aVar.g(false);
            ((androidx.lifecycle.b0) getLifecycle()).f(androidx.lifecycle.m.ON_DESTROY);
        }
    }

    @Override // uf5.l
    public void onFlutterUiDisplayed() {
    }

    @Override // androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.f27599f.h(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f27599f.i();
        ((androidx.lifecycle.b0) getLifecycle()).f(androidx.lifecycle.m.ON_PAUSE);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.f27599f.j();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        this.f27599f.k(i16, strArr, iArr);
    }

    @Override // androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ((androidx.lifecycle.b0) getLifecycle()).f(androidx.lifecycle.m.ON_RESUME);
        this.f27599f.l();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        ((androidx.lifecycle.b0) getLifecycle()).f(androidx.lifecycle.m.ON_START);
        this.f27599f.m();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.f27599f.n();
        ((androidx.lifecycle.b0) getLifecycle()).f(androidx.lifecycle.m.ON_STOP);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i16) {
        this.f27599f.o(i16);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onUserLeaveHint() {
        this.f27599f.p();
    }

    @Override // uf5.l
    public PlatformPlugin providePlatformPlugin(Activity activity, FlutterEngine flutterEngine) {
        if (activity != null) {
            return new PlatformPlugin(this, flutterEngine.getPlatformChannel());
        }
        return null;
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
