package com.tencent.wxa.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.q1;
import androidx.lifecycle.b0;
import androidx.lifecycle.m;
import androidx.lifecycle.o;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import io.flutter.embedding.android.FlutterActivityLaunchConfigs;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.android.TransparencyMode;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.platform.PlatformPlugin;
import io.flutter.view.FlutterMain;
import java.util.Map;
import sf5.b;
import tf5.c;
import uf5.a;
import uf5.l;

/* loaded from: classes12.dex */
public class WxaFlutterActivity extends AppCompatActivity implements l, b {

    /* renamed from: e, reason: collision with root package name */
    public Toolbar f204170e;

    /* renamed from: f, reason: collision with root package name */
    public String f204171f;

    /* renamed from: g, reason: collision with root package name */
    public a f204172g;

    /* renamed from: h, reason: collision with root package name */
    public int f204173h;

    /* renamed from: i, reason: collision with root package name */
    public final b0 f204174i = new b0(this);

    static {
        FlutterActivityLaunchConfigs.BackgroundMode.opaque.name();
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
    public b getFlutterActivity() {
        return this;
    }

    @Override // sf5.b
    /* renamed from: getFlutterEngineId */
    public int getF27495f() {
        return this.f204173h;
    }

    @Override // sf5.b
    public String getFlutterViewId() {
        if (getIntent().hasExtra("activityId") && !TextUtils.isEmpty(getIntent().getStringExtra("activityId"))) {
            return getIntent().getStringExtra("activityId");
        }
        if (TextUtils.isEmpty(this.f204171f)) {
            this.f204171f = String.format("%d-%d", Long.valueOf(System.currentTimeMillis()), Integer.valueOf(hashCode()));
        }
        return this.f204171f;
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

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, androidx.lifecycle.y
    public o getLifecycle() {
        return this.f204174i;
    }

    @Override // uf5.l
    public RenderMode getRenderMode() {
        return (getIntent().hasExtra("background_mode") ? FlutterActivityLaunchConfigs.BackgroundMode.valueOf(getIntent().getStringExtra("background_mode")) : FlutterActivityLaunchConfigs.BackgroundMode.opaque) == FlutterActivityLaunchConfigs.BackgroundMode.opaque ? RenderMode.surface : RenderMode.texture;
    }

    @Override // uf5.l
    public TransparencyMode getTransparencyMode() {
        return (getIntent().hasExtra("background_mode") ? FlutterActivityLaunchConfigs.BackgroundMode.valueOf(getIntent().getStringExtra("background_mode")) : FlutterActivityLaunchConfigs.BackgroundMode.opaque) == FlutterActivityLaunchConfigs.BackgroundMode.opaque ? TransparencyMode.opaque : TransparencyMode.transparent;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        this.f204172g.c(i16, i17, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f204172g.d(true, false);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        try {
            Bundle bundle2 = getPackageManager().getActivityInfo(getComponentName(), 128).metaData;
            if (bundle2 != null) {
                int i16 = bundle2.getInt("io.flutter.embedding.android.NormalTheme", -1);
                if (i16 != -1) {
                    setTheme(i16);
                }
            } else {
                c.a("FlutterActivity", "Using the launch theme as normal theme.", new Object[0]);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            c.b("FlutterActivity", "Could not read meta-data for FlutterActivity. Using the launch theme as normal theme.", new Object[0]);
        }
        super.onCreate(bundle);
        this.f204174i.f(m.ON_CREATE);
        a aVar = new a(this, 0, null);
        this.f204172g = aVar;
        this.f204173h = aVar.f372716a;
        aVar.e();
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        Toolbar toolbar = new Toolbar(this, null);
        toolbar.setLayoutParams(new Toolbar.LayoutParams(-1, -2));
        if (toolbar.f5356z == null) {
            toolbar.f5356z = new q1();
        }
        q1 q1Var = toolbar.f5356z;
        q1Var.f5550h = false;
        q1Var.f5547e = 0;
        q1Var.f5543a = 0;
        q1Var.f5548f = 0;
        q1Var.f5544b = 0;
        toolbar.setVisibility(8);
        this.f204170e = toolbar;
        linearLayout.addView(toolbar);
        setSupportActionBar(this.f204170e);
        linearLayout.addView(this.f204172g.f(null, null, null), new LinearLayout.LayoutParams(-1, -1));
        setContentView(linearLayout);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f204172g.g(false);
        this.f204174i.f(m.ON_DESTROY);
    }

    @Override // uf5.l
    public void onFlutterUiDisplayed() {
    }

    @Override // androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.f204172g.h(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f204172g.i();
        this.f204174i.f(m.ON_PAUSE);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.f204172g.j();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        this.f204172g.k(i16, strArr, iArr);
    }

    @Override // androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f204174i.f(m.ON_RESUME);
        this.f204172g.l();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.f204174i.f(m.ON_START);
        this.f204172g.m();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.f204172g.n();
        this.f204174i.f(m.ON_STOP);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i16) {
        this.f204172g.o(i16);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onUserLeaveHint() {
        this.f204172g.p();
    }

    @Override // uf5.l
    public PlatformPlugin providePlatformPlugin(Activity activity, FlutterEngine flutterEngine) {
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
