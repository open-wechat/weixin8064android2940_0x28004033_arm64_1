package s85;

import android.os.Build;
import android.view.Window;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.voipmp.ILinkVoIPDeviceAPI;
import com.tencent.pigeon.voipmp.VoIPMPV2DeviceFlutterApi;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.view.TextureRegistry;

/* loaded from: classes13.dex */
public final class q0 implements FlutterPlugin, ActivityAware {

    /* renamed from: d, reason: collision with root package name */
    public VoIPMPV2DeviceFlutterApi f353969d;

    /* renamed from: e, reason: collision with root package name */
    public final u75.u0 f353970e = new u75.u0();

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        m2.j("MicroMsg.VoIPMP.FlutterPlugin", "onAttachedToActivity: " + binding.getActivity(), null);
        ((s95.o) bv4.n0.c(s95.o.class)).v4(binding);
        binding.getActivity().getWindow().addFlags(6815872);
        binding.getActivity().setRequestedOrientation(7);
        Window window = binding.getActivity().getWindow();
        if (Build.VERSION.SDK_INT >= 30) {
            g4.i2.a(window, false);
        } else {
            g4.h2.a(window, false);
        }
        this.f353970e.f371202a = binding.getActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        m2.j("MicroMsg.VoIPMP.FlutterPlugin", "onAttachedToEngine ", null);
        s95.o oVar = (s95.o) bv4.n0.c(s95.o.class);
        TextureRegistry textureRegistry = binding.getTextureRegistry();
        kotlin.jvm.internal.o.f(textureRegistry, "getTextureRegistry(...)");
        oVar.jb(textureRegistry);
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        this.f353969d = new VoIPMPV2DeviceFlutterApi(binaryMessenger, null, 2, null);
        ILinkVoIPDeviceAPI.Companion companion = ILinkVoIPDeviceAPI.INSTANCE;
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger2, "getBinaryMessenger(...)");
        ILinkVoIPDeviceAPI.Companion.setUp$default(companion, binaryMessenger2, this.f353970e, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        ((s95.o) bv4.n0.c(s95.o.class)).n1();
        this.f353970e.f371202a = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        ((s95.o) bv4.n0.c(s95.o.class)).n1();
        this.f353970e.f371202a = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        m2.j("MicroMsg.VoIPMP.FlutterPlugin", "onDetachedFromEngine ", null);
        ((s95.o) bv4.n0.c(s95.o.class)).B2();
        this.f353969d = null;
        ILinkVoIPDeviceAPI.Companion companion = ILinkVoIPDeviceAPI.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        ILinkVoIPDeviceAPI.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        this.f353970e.f371203b.a();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        ((s95.o) bv4.n0.c(s95.o.class)).v4(binding);
        this.f353970e.f371202a = binding.getActivity();
    }
}
