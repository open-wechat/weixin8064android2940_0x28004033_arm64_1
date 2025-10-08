package ev;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import cv.m0;
import gv.f0;
import gv.v0;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import nk0.x;
import org.json.JSONObject;
import tk0.l0;

/* loaded from: classes8.dex */
public final class a extends t {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(lk0.p mbPlugin) {
        super(mbPlugin);
        kotlin.jvm.internal.o.g(mbPlugin, "mbPlugin");
    }

    @Override // lk0.a0
    public void o(x frameSet) {
        kotlin.jvm.internal.o.g(frameSet, "frameSet");
        l0 l0Var = l0.f365117a;
        v0 v0VarN = n();
        l0Var.d(frameSet, "MagicAdBrandService", v0VarN != null ? v0VarN.C : false);
    }

    @Override // ev.t, lk0.a0, io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        super.onDetachedFromEngine(binding);
        l0 l0Var = l0.f365117a;
        l0.f365121e.clear();
        m2.j("MicroMsg.MagicSclBrandReporter", "resetInBoxData", null);
        ((f0) ((fv.r) n0.c(fv.r.class))).sa(1);
        this.f224086q = null;
    }

    @Override // lk0.a0
    public void p(x frameSet, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(frameSet, "frameSet");
        super.p(frameSet, jSONObject);
        l0 l0Var = l0.f365117a;
        v0 v0VarN = n();
        l0Var.e(frameSet, "MagicAdBrandService", v0VarN != null ? v0VarN.C : false, m0.f206268a.a(), jSONObject);
    }
}
