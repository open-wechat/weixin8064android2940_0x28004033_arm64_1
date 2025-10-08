package pv;

import android.app.Activity;
import com.tencent.pigeon.biz.BizTempApi;
import com.tencent.pigeon.biz.BizTempContactInfo;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;

/* loaded from: classes12.dex */
public final class g3 implements FlutterPlugin, ActivityAware, BizTempApi {

    /* renamed from: d, reason: collision with root package name */
    public Activity f330878d;

    @Override // com.tencent.pigeon.biz.BizTempApi
    public BizTempContactInfo getContactInfo(String userName) {
        kotlin.jvm.internal.o.g(userName, "userName");
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(userName, true);
        if (d3VarN != null) {
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            return new BizTempContactInfo(userName, nt0.x1.c(userName), Boolean.valueOf(d3VarN.u2()), Boolean.valueOf(d3VarN.z2()));
        }
        Boolean bool = Boolean.FALSE;
        return new BizTempContactInfo(userName, null, bool, bool, 2, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f330878d = binding.getActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        BizTempApi.Companion companion = BizTempApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        BizTempApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        BizTempApi.Companion companion = BizTempApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        BizTempApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f330878d = binding.getActivity();
    }
}
