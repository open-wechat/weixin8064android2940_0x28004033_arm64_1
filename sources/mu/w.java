package mu;

import bv4.n0;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import nk0.x;
import org.json.JSONObject;
import ou.d1;

/* loaded from: classes8.dex */
public final class w extends v {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(lk0.p mbPlugin) {
        super(mbPlugin);
        kotlin.jvm.internal.o.g(mbPlugin, "mbPlugin");
    }

    @Override // lk0.a0
    public void o(x frameSet) {
        kotlin.jvm.internal.o.g(frameSet, "frameSet");
    }

    @Override // mu.v, lk0.a0, io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        super.onDetachedFromEngine(binding);
        ((d1) ((ey.n) n0.c(ey.n.class))).ma(1);
        this.f306918q = null;
    }

    @Override // lk0.a0
    public void p(x frameSet, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(frameSet, "frameSet");
        super.p(frameSet, jSONObject);
    }
}
