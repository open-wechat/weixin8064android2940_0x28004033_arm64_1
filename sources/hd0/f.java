package hd0;

import com.tencent.mm.modelbase.s1;
import com.tencent.mm.plugin.sns.model.n3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.flutter_voip_status.GetSnsImageFileRequest;
import com.tencent.pigeon.flutter_voip_status.GetSnsRequest;
import com.tencent.pigeon.flutter_voip_status.SnsDataSource;
import di5.l;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import rg0.j1;

/* loaded from: classes4.dex */
public final class f implements FlutterPlugin, SnsDataSource {

    /* renamed from: d */
    public final x0 f260610d = y0.b();

    @Override // com.tencent.pigeon.flutter_voip_status.SnsDataSource
    public void getImageFile(GetSnsImageFileRequest request, l callback) {
        o.g(request, "request");
        o.g(callback, "callback");
        kotlinx.coroutines.l.d(this.f260610d, null, null, new d(request, callback, null), 3, null);
    }

    @Override // com.tencent.pigeon.flutter_voip_status.SnsDataSource
    public void getLatestSns(GetSnsRequest request, l callback) {
        o.g(request, "request");
        o.g(callback, "callback");
        String username = request.getUsername();
        long timeLimit = request.getTimeLimit();
        m2.j("MicroMsg.FlutterPluginSnsDataSource", "getLatestSns(" + username + "), timeLimit:" + timeLimit, null);
        id0.f fVar = new id0.f(username);
        e eVar = new e(callback);
        fVar.f269295f = timeLimit;
        fVar.f269296g = eVar;
        StringBuilder sb6 = new StringBuilder("getLatestSnsInfo username:");
        String str = fVar.f269293d;
        sb6.append(str);
        sb6.append(", timeLimit:");
        sb6.append(timeLimit);
        m2.j("MicroMsg.SnsDataSource", sb6.toString(), null);
        if (fd0.a.a(str)) {
            l lVar = fVar.f269296g;
            if (lVar != null) {
                lVar.invoke(new com.tencent.mm.flutter.plugin.proto.e());
            }
            m2.j("MicroMsg.SnsDataSource", "do not show sns cause in black list!", null);
            return;
        }
        j1.n().f345592b.a(212, fVar);
        s1 s1Var = j1.n().f345592b;
        String str2 = fVar.f269293d;
        boolean z16 = fVar.f269294e;
        s1Var.g(new n3(str2, 0L, z16, 0, -1, 0, z16 ? 4 : 8, 2));
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        SnsDataSource.Companion companion = SnsDataSource.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        SnsDataSource.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        y0.e(this.f260610d, null, 1, null);
    }
}
