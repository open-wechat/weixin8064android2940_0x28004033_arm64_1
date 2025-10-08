package kf1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.ting.TingFinderSourceApi;
import dz0.w6;
import gf5.sy;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import pp2.f5;

/* loaded from: classes9.dex */
public final class p implements TingFinderSourceApi, FlutterPlugin {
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
        m2.j("MicroMsg.FlutterBizAudioFinderSourcePlugin", "requestMediaInfo", null);
        sy from = new sy().parseFrom(finderInfo);
        f5 f5Var = (f5) bv4.n0.c(f5.class);
        String tid = from.getTid();
        kotlin.jvm.internal.o.d(tid);
        ((w6) f5Var).Yg(wk5.q0.c(tid), from.b(), 0, true, false, "", new o(from, callback));
    }
}
