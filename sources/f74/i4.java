package f74;

import com.tencent.pigeon.ting.TingFinderSourceApi;
import gf5.sy;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;

/* loaded from: classes9.dex */
public final class i4 implements TingFinderSourceApi, FlutterPlugin {
    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        TingFinderSourceApi.Companion companion = TingFinderSourceApi.INSTANCE;
        BinaryMessenger binaryMessenger = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        TingFinderSourceApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        TingFinderSourceApi.Companion companion = TingFinderSourceApi.INSTANCE;
        BinaryMessenger binaryMessenger = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        TingFinderSourceApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }

    @Override // com.tencent.pigeon.ting.TingFinderSourceApi
    public void requestMediaInfo(byte[] finderInfo, di5.l callback) {
        kotlin.jvm.internal.o.g(finderInfo, "finderInfo");
        kotlin.jvm.internal.o.g(callback, "callback");
        v4.g("requestMediaInfo", "TingFinderSourcePlugin");
        sy from = new sy().parseFrom(finderInfo);
        pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
        String tid = from.getTid();
        kotlin.jvm.internal.o.d(tid);
        ((dz0.w6) f5Var).Yg(wk5.q0.c(tid), from.b(), 0, true, false, "", new h4(from, callback));
    }
}
