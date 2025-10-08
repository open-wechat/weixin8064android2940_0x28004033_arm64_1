package f74;

import com.tencent.pigeon.ting.ImageDownloaderApi;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;

/* loaded from: classes8.dex */
public final class r0 implements ImageDownloaderApi, FlutterPlugin {
    @Override // com.tencent.pigeon.ting.ImageDownloaderApi
    public void downloadImage(String url, di5.l callback) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(callback, "callback");
        r74.j jVar = r74.j.f342983a;
        q0 q0Var = new q0(callback);
        int iAbs = Math.abs(url.hashCode() % 5);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingDownloadHelper", "download threadId=" + iAbs, null);
        rd5.u0 u0Var = rd5.t0.f344539d;
        ((rd5.t0) u0Var).h(new r74.i(url, q0Var), "TingDownload-" + iAbs);
    }

    @Override // com.tencent.pigeon.ting.ImageDownloaderApi
    public String getTingCacheDirectory() {
        r74.j jVar = r74.j.f342983a;
        String str = r74.j.f342984b;
        kotlin.jvm.internal.o.f(str, "<get-saveDir>(...)");
        return str;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        ImageDownloaderApi.Companion companion = ImageDownloaderApi.INSTANCE;
        BinaryMessenger binaryMessenger = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        ImageDownloaderApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        ImageDownloaderApi.Companion companion = ImageDownloaderApi.INSTANCE;
        BinaryMessenger binaryMessenger = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        ImageDownloaderApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }
}
