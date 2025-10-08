package n81;

import bf.e2;
import bf.f2;
import bf.g2;
import bf.o1;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class h implements bf.h {

    /* renamed from: e, reason: collision with root package name */
    public static final b f309388e = new b(null);

    /* renamed from: d, reason: collision with root package name */
    public final bf.f f309389d;

    public h(bf.f fVar, i iVar) {
        this.f309389d = fVar;
    }

    @Override // bf.j
    public void a() {
        d dVar = new d();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("viewId", ((o1) this.f309389d).f14955d);
        jSONObject.put("type", "DLNA");
        d(dVar, jSONObject);
    }

    @Override // bf.j
    public void b() {
        c cVar = new c();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("viewId", ((o1) this.f309389d).f14955d);
        jSONObject.put("type", "DLNA");
        d(cVar, jSONObject);
    }

    @Override // bf.j
    public void c(int i16) {
    }

    public final void d(m5 m5Var, JSONObject jSONObject) {
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        m2.j("MicroMsg.LivePlayerCastEventHandler", "dispatchJsEvent, event: " + m5Var.k() + ", data: " + string, null);
        l lVarL = ((o1) this.f309389d).f14956e.l();
        if (lVarL == null) {
            return;
        }
        m5Var.r(string);
        if (lVarL instanceof t8) {
            lVarL.j(m5Var, null);
            p5 p5VarL0 = ((t8) lVarL).l0();
            if (p5VarL0 != null) {
                p5VarL0.j(m5Var, null);
                return;
            }
            return;
        }
        if (!(lVarL instanceof p5)) {
            lVarL.j(m5Var, null);
            return;
        }
        lVarL.j(m5Var, null);
        t8 t8VarC1 = ((p5) lVarL).c1();
        if (t8VarC1 != null) {
            t8VarC1.j(m5Var, null);
        }
    }

    @Override // bf.j
    public void g() {
        f fVar = new f();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("viewId", ((o1) this.f309389d).f14955d);
        jSONObject.put("type", "DLNA");
        d(fVar, jSONObject);
    }

    @Override // bf.j
    public void h(boolean z16) {
        g2 g2Var = new g2();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("viewId", ((o1) this.f309389d).f14955d);
        jSONObject.put("state", z16 ? oa.b.SUCCESS : "fail");
        d(g2Var, jSONObject);
    }

    @Override // bf.j
    public void i() {
        e2 e2Var = new e2();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("viewId", ((o1) this.f309389d).f14955d);
        d(e2Var, jSONObject);
    }

    @Override // bf.j
    public void j(boolean z16) {
        f2 f2Var = new f2();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("viewId", ((o1) this.f309389d).f14955d);
        jSONObject.put("type", "DLNA");
        jSONObject.put("state", z16 ? oa.b.SUCCESS : "fail");
        d(f2Var, jSONObject);
    }

    @Override // bf.j
    public void l(int i16, int i17) {
    }

    @Override // bf.j
    public void m() {
        g gVar = new g();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("viewId", ((o1) this.f309389d).f14955d);
        jSONObject.put("type", "DLNA");
        d(gVar, jSONObject);
    }

    @Override // bf.j
    public void onPause() {
        e eVar = new e();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("viewId", ((o1) this.f309389d).f14955d);
        jSONObject.put("type", "DLNA");
        d(eVar, jSONObject);
    }
}
