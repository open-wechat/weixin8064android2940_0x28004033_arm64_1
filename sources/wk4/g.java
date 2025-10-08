package wk4;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.pigeon.ext_device.ExtDeviceLoginFlutterAPI;
import com.tencent.pigeon.ext_device.ExtDeviceManageFlutterAPI;
import com.tencent.pigeon.ext_device.ExtDeviceNativeAPI;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import q51.x1;
import rg0.j1;
import vr.v1;

/* loaded from: classes7.dex */
public final class g implements FlutterPlugin, ExtDeviceNativeAPI, ActivityAware {

    /* renamed from: d, reason: collision with root package name */
    public ExtDeviceLoginFlutterAPI f393184d;

    /* renamed from: e, reason: collision with root package name */
    public ExtDeviceManageFlutterAPI f393185e;

    /* renamed from: f, reason: collision with root package name */
    public Activity f393186f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f393187g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.modelbase.u0 f393188h = new f(this);

    @Override // com.tencent.pigeon.ext_device.ExtDeviceNativeAPI
    public void goFileTransfer() {
        Intent intent = new Intent();
        intent.putExtra("Chat_User", "filehelper");
        intent.putExtra("key_show_bottom_app_panel", true);
        ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.h(intent, this.f393186f);
    }

    @Override // com.tencent.pigeon.ext_device.ExtDeviceNativeAPI
    public void goHelpWebview(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", url + "&lang=" + k2.d());
        intent.putExtra("showShare", false);
        intent.putExtra("neverGetA8Key", false);
        oq4.l.j(this.f393186f, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // com.tencent.pigeon.ext_device.ExtDeviceNativeAPI
    public void goSecondVerify(String authURL) {
        kotlin.jvm.internal.o.g(authURL, "authURL");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", authURL);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        intent.putExtra("neverGetA8Key", true);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        this.f393187g = true;
        Activity activity = this.f393186f;
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        oq4.l.w((MMActivity) activity, "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, 101, new d(this));
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f393186f = binding.getActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        ExtDeviceNativeAPI.Companion companion = ExtDeviceNativeAPI.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        ExtDeviceNativeAPI.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        j1.d().a(x1.CTRL_INDEX, this.f393188h);
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger2, "getBinaryMessenger(...)");
        this.f393184d = new ExtDeviceLoginFlutterAPI(binaryMessenger2, null, 2, null);
        BinaryMessenger binaryMessenger3 = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger3, "getBinaryMessenger(...)");
        this.f393185e = new ExtDeviceManageFlutterAPI(binaryMessenger3, null, 2, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.f393186f = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f393186f = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        ExtDeviceNativeAPI.Companion companion = ExtDeviceNativeAPI.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        ExtDeviceNativeAPI.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        j1.d().s(x1.CTRL_INDEX, this.f393188h);
        this.f393184d = null;
        this.f393185e = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f393186f = binding.getActivity();
    }
}
