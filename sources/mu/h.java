package mu;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.r4;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import nk0.x;
import org.json.JSONObject;
import ou.v0;

/* loaded from: classes8.dex */
public final class h extends v {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(lk0.p mbPlugin) {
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
        ((v0) ((nu.i) n0.c(nu.i.class))).ma(1);
        this.f306918q = null;
    }

    @Override // lk0.a0
    public void p(x frameSet, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(frameSet, "frameSet");
        super.p(frameSet, jSONObject);
    }

    @Override // mu.v
    public int r(String frameSetName) {
        kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
        b bVar = (b) ((ju.e) n0.c(ju.e.class));
        bVar.getClass();
        return ((r4) ((oh5.n) bVar.f306906d).getValue()).getInt(frameSetName, 0);
    }

    @Override // mu.v
    public void t(String frameSetName, int i16) {
        kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
        b bVar = (b) ((ju.e) n0.c(ju.e.class));
        bVar.getClass();
        oh5.g gVar = bVar.f306906d;
        if (i16 <= 0) {
            ((r4) ((oh5.n) gVar).getValue()).remove(frameSetName);
        } else {
            ((r4) ((oh5.n) gVar).getValue()).putInt(frameSetName, i16);
        }
    }
}
