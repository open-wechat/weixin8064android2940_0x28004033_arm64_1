package hd0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.flutter_voip_status.GetTextStatusImageFileRequest;
import com.tencent.pigeon.flutter_voip_status.GetTextStatusRequest;
import com.tencent.pigeon.flutter_voip_status.TextStatusDataSource;
import di5.l;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes7.dex */
public final class i implements FlutterPlugin, TextStatusDataSource {

    /* renamed from: d */
    public final x0 f260617d = y0.b();

    @Override // com.tencent.pigeon.flutter_voip_status.TextStatusDataSource
    public void getImageFile(GetTextStatusImageFileRequest request, l callback) {
        o.g(request, "request");
        o.g(callback, "callback");
        kotlinx.coroutines.l.d(this.f260617d, null, null, new g(request, callback, null), 3, null);
    }

    @Override // com.tencent.pigeon.flutter_voip_status.TextStatusDataSource
    public void getTextStatus(GetTextStatusRequest request, l callback) {
        o.g(request, "request");
        o.g(callback, "callback");
        String username = request.getUsername();
        m2.j("MicroMsg.FlutterPluginTextStatusDataSource", "getTextStatus(" + username + ')', null);
        kotlinx.coroutines.l.d(this.f260617d, null, null, new h(username, callback, null), 3, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        TextStatusDataSource.Companion companion = TextStatusDataSource.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        TextStatusDataSource.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        y0.e(this.f260617d, null, 1, null);
    }
}
