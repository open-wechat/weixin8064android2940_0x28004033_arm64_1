package com.tencent.liteapp.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import io.flutter.embedding.android.FlutterActivityLaunchConfigs;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.android.TransparencyMode;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.platform.PlatformPlugin;
import io.flutter.view.FlutterMain;
import java.util.Map;

/* loaded from: classes12.dex */
public class WxaLiteAppBaseFragment extends HellAndroidXFragment implements uf5.l, sf5.b {

    /* renamed from: d */
    public String f27547d;

    /* renamed from: e */
    public uf5.a f27548e;

    /* renamed from: f */
    public WxaLiteAppInfo f27549f;

    /* renamed from: g */
    public View f27550g;

    /* renamed from: h */
    public String f27551h;

    /* renamed from: i */
    public String f27552i;

    /* renamed from: m */
    public String f27553m;

    /* renamed from: n */
    public int f27554n;

    static {
        FlutterActivityLaunchConfigs.BackgroundMode.opaque.name();
    }

    public WxaLiteAppBaseFragment() {
        LiteAppCenter.initLib();
    }

    public FlutterActivityLaunchConfigs.BackgroundMode N() {
        return getArguments().containsKey("background_mode") ? FlutterActivityLaunchConfigs.BackgroundMode.valueOf(getArguments().getString("background_mode")) : getActivity().getIntent().hasExtra("background_mode") ? FlutterActivityLaunchConfigs.BackgroundMode.valueOf(getActivity().getIntent().getStringExtra("background_mode")) : FlutterActivityLaunchConfigs.BackgroundMode.opaque;
    }

    public WxaLiteAppInfo O(String appId, String minVersion) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(minVersion, "minVersion");
        if (gc.c.f237188a == null) {
            kotlin.jvm.internal.o.o("config");
            throw null;
        }
        if (gc.c.f237188a != null) {
            throw new RuntimeException("Please setup storage first.");
        }
        kotlin.jvm.internal.o.o("config");
        throw null;
    }

    @Override // io.flutter.embedding.android.FlutterEngineConfigurator
    public void cleanUpFlutterEngine(FlutterEngine flutterEngine) {
    }

    @Override // io.flutter.embedding.android.FlutterEngineConfigurator
    public void configureFlutterEngine(FlutterEngine flutterEngine) {
    }

    @Override // androidx.fragment.app.Fragment, uf5.l, sf5.b
    public /* bridge */ /* synthetic */ Activity getActivity() {
        return super.getActivity();
    }

    @Override // uf5.l
    public String getAppBundlePath() {
        return FlutterMain.findAppBundlePath();
    }

    @Override // uf5.l
    public String getCachedEngineId() {
        return getArguments().containsKey("cached_engine_id") ? getArguments().getString("cached_engine_id") : getActivity().getIntent().getStringExtra("cached_engine_id");
    }

    @Override // uf5.l
    public String getDartEntrypointFunctionName() {
        if (getArguments().containsKey("dart_entrypoint")) {
            return getArguments().getString("dart_entrypoint");
        }
        if (getActivity().getIntent().hasExtra("dart_entrypoint")) {
            return getActivity().getIntent().getStringExtra("dart_entrypoint");
        }
        try {
            Bundle bundle = getActivity().getPackageManager().getActivityInfo(getActivity().getComponentName(), 128).metaData;
            String string = bundle != null ? bundle.getString("io.flutter.Entrypoint") : null;
            return string != null ? string : FlattProperty.PROC_MM;
        } catch (PackageManager.NameNotFoundException e16) {
            rc.c.b("WxaLiteAp.WxaLiteAppBaseFragment", "getDartEntrypointFunctionName fail. %s", e16.toString());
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
        return this.f27554n;
    }

    @Override // sf5.b
    public String getFlutterViewId() {
        if (getArguments().containsKey("activityId") && !TextUtils.isEmpty(getArguments().getString("activityId"))) {
            rc.c.c("WxaLiteAp.WxaLiteAppBaseFragment", "getFlutterViewId from Arguments", new Object[0]);
            return getArguments().getString("activityId");
        }
        if (getActivity().getIntent().hasExtra("activityId") && !TextUtils.isEmpty(getActivity().getIntent().getStringExtra("activityId"))) {
            rc.c.c("WxaLiteAp.WxaLiteAppBaseFragment", "getFlutterViewId from Activity Intent", new Object[0]);
            return getActivity().getIntent().getStringExtra("activityId");
        }
        if (TextUtils.isEmpty(this.f27547d)) {
            this.f27547d = String.format("%d-%d", Long.valueOf(System.currentTimeMillis()), Integer.valueOf(hashCode()));
        }
        return this.f27547d;
    }

    @Override // sf5.b
    public String getFlutterViewName() {
        if (!getArguments().containsKey(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME) || TextUtils.isEmpty(getArguments().getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME))) {
            return getActivity().getIntent().hasExtra(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME) ? getActivity().getIntent().getStringExtra(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME) : "";
        }
        rc.c.c("WxaLiteAp.WxaLiteAppBaseFragment", "getFlutterViewName from Arguments", new Object[0]);
        return getArguments().getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
    }

    @Override // sf5.b
    /* renamed from: getFlutterViewParams */
    public Map getD() {
        if (getArguments().containsKey("params")) {
            getArguments().getSerializable("params");
        }
        if (!getActivity().getIntent().hasExtra("params")) {
            return null;
        }
        getActivity().getIntent().getSerializableExtra("params");
        return null;
    }

    @Override // uf5.l
    public String getInitialRoute() {
        if (getArguments().containsKey("initial_route")) {
            return getArguments().getString("initial_route");
        }
        if (getActivity().getIntent().hasExtra("initial_route")) {
            return getActivity().getIntent().getStringExtra("initial_route");
        }
        try {
            Bundle bundle = getActivity().getPackageManager().getActivityInfo(getActivity().getComponentName(), 128).metaData;
            String string = bundle != null ? bundle.getString("io.flutter.InitialRoute") : null;
            return string != null ? string : "/";
        } catch (PackageManager.NameNotFoundException unused) {
            return "/";
        }
    }

    @Override // uf5.l
    public RenderMode getRenderMode() {
        return N() == FlutterActivityLaunchConfigs.BackgroundMode.opaque ? RenderMode.surface : RenderMode.texture;
    }

    @Override // uf5.l
    public TransparencyMode getTransparencyMode() {
        return N() == FlutterActivityLaunchConfigs.BackgroundMode.opaque ? TransparencyMode.opaque : TransparencyMode.transparent;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        LiteAppReferrerInfo liteAppReferrerInfo;
        WxaLiteAppInfo wxaLiteAppInfo;
        LiteAppReferrerInfo liteAppReferrerInfo2;
        LiteAppOpenScene liteAppOpenScene;
        super.onCreate(bundle);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        DisplayMetrics displayMetrics2 = LiteAppCenter.mDisplayMetrics;
        if (displayMetrics2 != null) {
            displayMetrics.setTo(displayMetrics2);
        }
        LiteAppReporter liteAppReporter = WxaLiteAppUI.f27619y1;
        if (liteAppReporter == null || (wxaLiteAppInfo = this.f27549f) == null || (liteAppReferrerInfo2 = wxaLiteAppInfo.referrerInfo) == null || (liteAppOpenScene = liteAppReferrerInfo2.scene) == null) {
            Object[] objArr = new Object[4];
            objArr[0] = Boolean.valueOf(liteAppReporter != null);
            objArr[1] = Boolean.valueOf(this.f27549f != null);
            WxaLiteAppInfo wxaLiteAppInfo2 = this.f27549f;
            objArr[2] = Boolean.valueOf((wxaLiteAppInfo2 == null || wxaLiteAppInfo2.referrerInfo == null) ? false : true);
            WxaLiteAppInfo wxaLiteAppInfo3 = this.f27549f;
            objArr[3] = Boolean.valueOf((wxaLiteAppInfo3 == null || (liteAppReferrerInfo = wxaLiteAppInfo3.referrerInfo) == null || liteAppReferrerInfo.scene == null) ? false : true);
            rc.c.b("WxaLiteAp.WxaLiteAppBaseFragment", String.format("Failed to set scene - reporter: %b, appInfo: %b, referrerInfo: %b, scene: %b", objArr), new Object[0]);
        } else {
            liteAppReporter.setScene(liteAppOpenScene.getValue());
        }
        uf5.a aVar = new uf5.a(this, this.f27554n, WxaLiteAppUI.f27619y1);
        this.f27548e = aVar;
        this.f27554n = aVar.f372716a;
        aVar.e();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewF = this.f27548e.f(null, null, null);
        this.f27550g = viewF;
        return viewF;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f27548e.g(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // uf5.l
    public void onFlutterUiDisplayed() {
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f27548e.i();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i16, strArr, iArr);
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f27548e.l();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.f27548e.m();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f27548e.n();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    @Override // uf5.l
    public PlatformPlugin providePlatformPlugin(Activity activity, FlutterEngine flutterEngine) {
        if (activity == null || flutterEngine == null) {
            return null;
        }
        return new PlatformPlugin(activity, flutterEngine.getPlatformChannel());
    }

    @Override // uf5.l
    public boolean shouldAttachEngineToActivity() {
        return true;
    }

    @Override // sf5.b
    public /* bridge */ /* synthetic */ Object getActivity() {
        return super.getActivity();
    }
}
