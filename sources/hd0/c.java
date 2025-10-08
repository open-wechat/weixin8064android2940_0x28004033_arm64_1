package hd0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.flutter_voip_status.FinderDataSource;
import com.tencent.pigeon.flutter_voip_status.GetFinderImageFileRequest;
import com.tencent.pigeon.flutter_voip_status.GetFindersRequest;
import di5.l;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes12.dex */
public final class c implements FlutterPlugin, FinderDataSource {

    /* renamed from: d */
    public final x0 f260605d = y0.b();

    @Override // com.tencent.pigeon.flutter_voip_status.FinderDataSource
    public void getImageFile(GetFinderImageFileRequest request, l callback) {
        o.g(request, "request");
        o.g(callback, "callback");
        kotlinx.coroutines.l.d(this.f260605d, null, null, new a(request, callback, null), 3, null);
    }

    @Override // com.tencent.pigeon.flutter_voip_status.FinderDataSource
    public void getLatestFinders(GetFindersRequest request, l callback) {
        o.g(request, "request");
        o.g(callback, "callback");
        String username = request.getUsername();
        long timeLimit = request.getTimeLimit();
        m2.j("MicroMsg.FlutterPluginFinderDataSource", "getLatestFinders(" + username + ", " + timeLimit + ')', null);
        kotlinx.coroutines.l.d(this.f260605d, null, null, new b(username, timeLimit, callback, null), 3, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        m2.j("MicroMsg.FlutterPluginFinderDataSource", "onAttachedToEngine", null);
        FinderDataSource.Companion companion = FinderDataSource.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        FinderDataSource.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        m2.j("MicroMsg.FlutterPluginFinderDataSource", "onDetachedFromEngine", null);
        y0.e(this.f260605d, null, 1, null);
    }
}
