package n52;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.live_multiplatform.LiveSelectNoticeAction;
import com.tencent.pigeon.live_multiplatform.LiveSelectNoticeNativeApi;
import di5.q;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import kotlin.jvm.internal.o;
import wq4.rv1;

/* loaded from: classes11.dex */
public final class g implements FlutterPlugin, ActivityAware, LiveSelectNoticeNativeApi {

    /* renamed from: d, reason: collision with root package name */
    public final Context f308933d;

    /* renamed from: e, reason: collision with root package name */
    public final q f308934e;

    /* renamed from: f, reason: collision with root package name */
    public Activity f308935f;

    /* renamed from: g, reason: collision with root package name */
    public final String f308936g;

    public g(Context context, tb2.e buContext, q completion) {
        o.g(context, "context");
        o.g(buContext, "buContext");
        o.g(completion, "completion");
        this.f308933d = context;
        this.f308934e = completion;
        this.f308936g = "LiveSelectNoticeFlutterPlugin";
    }

    @Override // com.tencent.pigeon.live_multiplatform.LiveSelectNoticeNativeApi
    public void handleSelectNoticeResult(LiveSelectNoticeAction action, byte[] bArr) {
        rv1 rv1Var;
        o.g(action, "action");
        if (bArr != null) {
            z = !(bArr.length == 0);
        }
        if (z) {
            rv1Var = new rv1();
            rv1Var.fromProtobuf(bArr);
        } else {
            rv1Var = null;
        }
        Activity activity = this.f308935f;
        o.d(activity);
        this.f308934e.invoke(activity, action, rv1Var);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        o.g(binding, "binding");
        this.f308935f = binding.getActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        m2.j(this.f308936g, "onAttachedToEngine", null);
        LiveSelectNoticeNativeApi.Companion companion = LiveSelectNoticeNativeApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        LiveSelectNoticeNativeApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.f308935f = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f308935f = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        m2.j(this.f308936g, "onDetachedFromEngine", null);
        LiveSelectNoticeNativeApi.Companion companion = LiveSelectNoticeNativeApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        LiveSelectNoticeNativeApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        o.g(binding, "binding");
        this.f308935f = binding.getActivity();
    }
}
