package dz0;

import com.tencent.pigeon.mm_foundation.FlutterCgiFinderExtInfo;
import com.tencent.pigeon.mm_foundation.FlutterCgiHost;
import com.tencent.pigeon.mm_foundation.FlutterCgiRequest;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;

/* loaded from: classes7.dex */
public final class ba implements FlutterCgiHost, FlutterPlugin {

    /* renamed from: d, reason: collision with root package name */
    public kotlinx.coroutines.x0 f217089d;

    public ba() {
        kotlinx.coroutines.x0 x0VarB = kotlinx.coroutines.y0.b();
        kotlinx.coroutines.y0.c(x0VarB, null);
        this.f217089d = x0VarB;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f217089d = kotlinx.coroutines.y0.b();
        FlutterCgiHost.Companion companion = FlutterCgiHost.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        FlutterCgiHost.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        kotlinx.coroutines.y0.e(this.f217089d, null, 1, null);
        FlutterCgiHost.Companion companion = FlutterCgiHost.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        FlutterCgiHost.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }

    @Override // com.tencent.pigeon.mm_foundation.FlutterCgiHost
    public void send(FlutterCgiRequest request, di5.l callback) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlinx.coroutines.l.d(this.f217089d, kotlinx.coroutines.p1.f293216c, null, new x9(request, callback, null), 2, null);
    }

    @Override // com.tencent.pigeon.mm_foundation.FlutterCgiHost
    public void sendFinder(FlutterCgiRequest request, FlutterCgiFinderExtInfo extInfo, di5.l callback) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlinx.coroutines.l.d(this.f217089d, kotlinx.coroutines.p1.f293216c, null, new aa(request, extInfo, callback, null), 2, null);
    }
}
