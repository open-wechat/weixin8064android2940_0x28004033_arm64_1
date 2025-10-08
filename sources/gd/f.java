package gd;

import com.tencent.mm.plugin.appbrand.jsapi.file.v;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t8 f237494d;

    /* renamed from: e */
    public final /* synthetic */ int f237495e;

    /* renamed from: f */
    public final /* synthetic */ JSONObject f237496f;

    /* renamed from: g */
    public final /* synthetic */ g f237497g;

    public f(g gVar, t8 t8Var, int i16, JSONObject jSONObject) {
        this.f237497g = gVar;
        this.f237494d = t8Var;
        this.f237495e = i16;
        this.f237496f = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        t8 t8Var = this.f237494d;
        boolean zIsRunning = t8Var.isRunning();
        g gVar = this.f237497g;
        int i16 = this.f237495e;
        if (!zIsRunning) {
            m2.s("MicroMsg.WAGameJsApiCanvasToTempFilePath", "invoke JsApi insertView failed, current page view is null.", null);
            t8Var.a(i16, gVar.o("fail"));
            return;
        }
        p5 p5VarL0 = t8Var.l0();
        if (((jd.g) p5VarL0.P0(jd.g.class)) == null) {
            t8Var.a(i16, gVar.o("fail"));
            return;
        }
        v vVarD = g.D(p5VarL0, this.f237496f, false);
        t8Var.a(i16, gVar.r(vVarD.f76511b, vVarD.f76510a));
    }
}
