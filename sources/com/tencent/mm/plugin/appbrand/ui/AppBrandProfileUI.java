package com.tencent.mm.plugin.appbrand.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.luggage.sdk.launching.ActivityStarterIpcDelegate;
import com.tencent.mm.plugin.appbrand.config.WxaExposedParams;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class AppBrandProfileUI extends MMActivity {

    /* renamed from: e */
    public String f84177e;

    /* renamed from: f */
    public WxaExposedParams f84178f;

    /* renamed from: g */
    public int f84179g;

    /* renamed from: h */
    public int f84180h;

    public static void L6(Context context, String str, int i16, int i17, String str2, boolean z16, WxaExposedParams wxaExposedParams, Bundle bundle, ActivityStarterIpcDelegate activityStarterIpcDelegate, int i18) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        Context context2 = context == null ? com.tencent.mm.sdk.platformtools.a3.f181960a : context;
        Intent intentPutExtra = new Intent(context2, (Class<?>) AppBrandProfileUI.class).putExtra("key_username", str).putExtra("key_from_scene", i16).putExtra("key_scene_note", str2).putExtra("key_can_swipe_back", z16).putExtra("key_scene_exposed_params", wxaExposedParams).putExtra("key_extra_bundle", bundle).putExtra("key_wxapp_scene", i17);
        if (wxaExposedParams != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("stat_scene", 6);
            bundle2.putString("stat_app_id", wxaExposedParams.f73056d);
            bundle2.putString("stat_url", wxaExposedParams.f73066q);
            intentPutExtra.putExtra("_stat_obj", bundle2);
        }
        intentPutExtra.putExtra("KEY_DELEGATED_ACTIVITY_STARTER", activityStarterIpcDelegate);
        boolean z17 = context2 instanceof Activity;
        if (!z17) {
            intentPutExtra.addFlags(268435456);
        }
        if (!z17 || i18 < 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intentPutExtra);
            Collections.reverse(arrayList);
            ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandProfileUI", "show", "(Landroid/content/Context;Ljava/lang/String;IILjava/lang/String;ZLcom/tencent/mm/plugin/appbrand/config/WxaExposedParams;Landroid/os/Bundle;Lcom/tencent/luggage/sdk/launching/ActivityStarterIpcDelegate;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context2, "com/tencent/mm/plugin/appbrand/ui/AppBrandProfileUI", "show", "(Landroid/content/Context;Ljava/lang/String;IILjava/lang/String;ZLcom/tencent/mm/plugin/appbrand/config/WxaExposedParams;Landroid/os/Bundle;Lcom/tencent/luggage/sdk/launching/ActivityStarterIpcDelegate;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        Activity activity = (Activity) context2;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i18));
        arrayList2.add(intentPutExtra);
        Collections.reverse(arrayList2);
        ie0.a.k(activity, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandProfileUI", "show", "(Landroid/content/Context;Ljava/lang/String;IILjava/lang/String;ZLcom/tencent/mm/plugin/appbrand/config/WxaExposedParams;Landroid/os/Bundle;Lcom/tencent/luggage/sdk/launching/ActivityStarterIpcDelegate;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public static void M6(Context context, String str, int i16, String str2, boolean z16, WxaExposedParams wxaExposedParams, Bundle bundle, ActivityStarterIpcDelegate activityStarterIpcDelegate) {
        L6(context, str, i16, 1236, str2, z16, wxaExposedParams, bundle, activityStarterIpcDelegate, -1);
    }

    public final void K6(String str) {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        if (extras.containsKey("key_from_scene")) {
            this.f84179g = extras.getInt("key_from_scene");
        }
        this.f84180h = extras.getInt("key_wxapp_scene", 1236);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.Profile.AppBrandProfileUI", "%s, fromScene: %d", str, Integer.valueOf(this.f84179g));
    }

    public final void N6() {
        qe.q.f335827a.b("wx27a2b9eea2cf1a62", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_appbrand_fake_native_profile_render, 0));
        String str = this.f84177e;
        int i16 = this.f84179g;
        String stringExtra = getIntent().getStringExtra("key_scene_note");
        int i17 = this.f84180h;
        WxaExposedParams wxaExposedParams = this.f84178f;
        Bundle bundleExtra = getIntent().getBundleExtra("key_extra_bundle");
        ActivityStarterIpcDelegate activityStarterIpcDelegate = (ActivityStarterIpcDelegate) getIntent().getParcelableExtra("KEY_DELEGATED_ACTIVITY_STARTER");
        LaunchParcel launchParcel = new LaunchParcel();
        launchParcel.f80016e = "wx27a2b9eea2cf1a62";
        HashMap map = new HashMap();
        map.put("userName", str);
        map.put("enterScene", Integer.valueOf(i16));
        map.put("sceneNote", stringExtra);
        map.put("needShowBottomFeedback", Boolean.valueOf(bundleExtra != null && bundleExtra.getBoolean("key_is_embed_wxa", false)));
        if (wxaExposedParams != null) {
            map.put("hostAppid", wxaExposedParams.f73058f);
            map.put("snapShotLocalId", wxaExposedParams.f73068s);
        }
        String str2 = String.format("pages/index/index.html?enterQuery=%s", URLEncoder.encode(new JSONObject(map).toString()), ProtocolPackage.ServerEncoding);
        launchParcel.f80020i = str2;
        launchParcel.f80018g = 0;
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        appBrandStatObject.f82713f = i17;
        launchParcel.f80024o = appBrandStatObject;
        launchParcel.f80038x = activityStarterIpcDelegate;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.Profile.AppBrandProfileUI", "launchFakeNativeProfile, appId=%s, username=%s, enterPath=%s", "wx27a2b9eea2cf1a62", str, str2);
        ((com.tencent.mm.plugin.appbrand.launching.a) com.tencent.mm.plugin.appbrand.launching.precondition.x.f80161a).a(this, launchParcel);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean convertActivityFromTranslucent() {
        return getIntent().getBooleanExtra("key_can_swipe_back", true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.finishAfterTransition();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        K6("onCreate");
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("key_username");
        this.f84177e = stringExtra;
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            finish();
            return;
        }
        if (getIntent().getExtras() != null && !getIntent().getExtras().containsKey("key_extra_bundle")) {
            getIntent().getExtras().putBundle("key_extra_bundle", Bundle.EMPTY);
        }
        getIntent().setExtrasClassLoader(getClassLoader());
        this.f84178f = (WxaExposedParams) getIntent().getParcelableExtra("key_scene_exposed_params");
        N6();
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        String stringExtra = getIntent().getStringExtra("key_username");
        this.f84177e = stringExtra;
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            finish();
            return;
        }
        K6("onNewIntent");
        N6();
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        SwipeBackLayout swipeBackLayout = getSwipeBackLayout();
        View targetContentView = swipeBackLayout != null ? swipeBackLayout.getTargetContentView() : null;
        s35.h hVar = targetContentView instanceof s35.h ? (s35.h) targetContentView : null;
        if (hVar != null) {
            hVar.setLayoutFrozen(true);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (getSwipeBackLayout() != null) {
            getSwipeBackLayout().setEnableGesture(getIntent().getBooleanExtra("key_can_swipe_back", true));
        }
        SwipeBackLayout swipeBackLayout = getSwipeBackLayout();
        View targetContentView = swipeBackLayout != null ? swipeBackLayout.getTargetContentView() : null;
        s35.h hVar = targetContentView instanceof s35.h ? (s35.h) targetContentView : null;
        if (hVar != null) {
            hVar.setLayoutFrozen(false);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean onSwipeBackFinish() {
        return true;
    }
}
