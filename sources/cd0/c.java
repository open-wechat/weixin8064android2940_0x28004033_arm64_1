package cd0;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import bd0.q;
import bd0.r0;
import com.tencent.pigeon.mm_foundation.FlutterNavigatorCallback;
import com.tencent.pigeon.mm_foundation.FlutterNavigatorHost;
import di5.l;
import io.flutter.Log;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.StandardMessageCodec;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes11.dex */
public final class c implements FlutterNavigatorHost, FlutterPlugin, ActivityAware {

    /* renamed from: d, reason: collision with root package name */
    public Activity f22939d;

    /* renamed from: e, reason: collision with root package name */
    public FlutterNavigatorCallback f22940e;

    /* renamed from: f, reason: collision with root package name */
    public final x0 f22941f = y0.i(y0.b(), r3.a(null, 1, null));

    /* renamed from: g, reason: collision with root package name */
    public h f22942g;

    /* renamed from: h, reason: collision with root package name */
    public Boolean f22943h;

    /* renamed from: i, reason: collision with root package name */
    public List f22944i;

    /* renamed from: m, reason: collision with root package name */
    public q f22945m;

    @Override // com.tencent.pigeon.mm_foundation.FlutterNavigatorHost
    public void disableSwipeBack() {
        Log.i("MicroMsg.FlutterNavigatorPlugin", "disableSwipeBack");
        this.f22943h = Boolean.FALSE;
        ComponentCallbacks2 componentCallbacks2 = this.f22939d;
        r0 r0Var = componentCallbacks2 instanceof r0 ? (r0) componentCallbacks2 : null;
        if (r0Var != null) {
            r0Var.L5(false);
        }
    }

    @Override // com.tencent.pigeon.mm_foundation.FlutterNavigatorHost
    public void enableSwipeBack() {
        Log.i("MicroMsg.FlutterNavigatorPlugin", "enableSwipeBack");
        this.f22943h = Boolean.TRUE;
        ComponentCallbacks2 componentCallbacks2 = this.f22939d;
        r0 r0Var = componentCallbacks2 instanceof r0 ? (r0) componentCallbacks2 : null;
        if (r0Var != null) {
            r0Var.L5(true);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        o.g(binding, "binding");
        Activity activity = binding.getActivity();
        if (!(activity instanceof Activity)) {
            activity = null;
        }
        this.f22939d = activity;
        Boolean bool = this.f22943h;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            ComponentCallbacks2 componentCallbacks2 = this.f22939d;
            r0 r0Var = componentCallbacks2 instanceof r0 ? (r0) componentCallbacks2 : null;
            if (r0Var != null) {
                r0Var.L5(zBooleanValue);
            }
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        Log.i("MicroMsg.FlutterNavigatorPlugin", "onAttachedToEngine");
        FlutterNavigatorHost.Companion companion = FlutterNavigatorHost.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        FlutterNavigatorHost.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        o.f(binaryMessenger2, "getBinaryMessenger(...)");
        this.f22940e = new FlutterNavigatorCallback(binaryMessenger2, null, 2, 0 == true ? 1 : 0);
        new BasicMessageChannel(binding.getBinaryMessenger(), "dev.flutter.pigeon.mm_auto_gen.FlutterNavigatorCallback.onNewRoute", StandardMessageCodec.INSTANCE).resizeChannelBuffer(5);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.f22939d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f22939d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        FlutterNavigatorHost.Companion companion = FlutterNavigatorHost.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        FlutterNavigatorHost.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        this.f22940e = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        o.g(binding, "binding");
        Activity activity = binding.getActivity();
        if (!(activity instanceof Activity)) {
            activity = null;
        }
        this.f22939d = activity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.pigeon.mm_foundation.FlutterNavigatorHost
    public void pop(String plugin, String route) {
        o.g(plugin, "plugin");
        o.g(route, "route");
        Activity activity = this.f22939d;
        if (activity != null) {
            activity.setResult(-1);
        }
        Activity activity2 = this.f22939d;
        if (activity2 instanceof r0) {
            o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.flutter.base.IFlutterPageContainer");
            ((r0) activity2).pop();
        } else if (activity2 != 0) {
            activity2.finish();
        }
    }

    @Override // com.tencent.pigeon.mm_foundation.FlutterNavigatorHost
    public void push(String plugin, String route, Map arguments, l callback) {
        o.g(plugin, "plugin");
        o.g(route, "route");
        o.g(arguments, "arguments");
        o.g(callback, "callback");
        kotlinx.coroutines.l.d(this.f22941f, null, null, new b(arguments, this, plugin, route, callback, null), 3, null);
    }
}
