package j61;

import com.tencent.mm.plugin.appbrand.page.p5;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class c0 extends com.tencent.mm.plugin.appbrand.jsapi.f {

    /* renamed from: g */
    public final Class f277484g;

    public c0(Class cls) {
        this.f277484g = cls;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        b0 b0Var = new b0(this, yVar, i16, jSONObject);
        if ((yVar instanceof p5) || !yVar.getRuntime().o1()) {
            b0Var.run();
        } else {
            yVar.getRuntime().e1(b0Var);
        }
    }

    public abstract void C(com.tencent.mm.plugin.appbrand.y yVar, JSONObject jSONObject, int i16, Object obj);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}
