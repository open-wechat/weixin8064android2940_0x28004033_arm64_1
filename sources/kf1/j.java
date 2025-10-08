package kf1;

import com.tencent.pigeon.ting.TingFinderActionController;
import dz0.w6;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import pp2.f5;

/* loaded from: classes11.dex */
public final class j implements TingFinderActionController, FlutterPlugin {
    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        TingFinderActionController.Companion companion = TingFinderActionController.INSTANCE;
        BinaryMessenger binaryMessenger = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        TingFinderActionController.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        TingFinderActionController.Companion companion = TingFinderActionController.INSTANCE;
        BinaryMessenger binaryMessenger = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        TingFinderActionController.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }

    @Override // com.tencent.pigeon.ting.TingFinderActionController
    public void onFinderFeedLike(String feedId, String nonceId, boolean z16, boolean z17, di5.l callback) {
        kotlin.jvm.internal.o.g(feedId, "feedId");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(callback, "callback");
        ((w6) ((f5) bv4.n0.c(f5.class))).Qb(z16, nonceId, ah0.v.Y(feedId), z17);
    }
}
