package q51;

import com.tencent.mm.sdk.platformtools.m2;
import r51.y2;

/* loaded from: classes11.dex */
public class m0 implements com.tencent.mm.plugin.appbrand.jsapi.v {

    /* renamed from: d */
    public final /* synthetic */ y2 f333163d;

    public m0(i1 i1Var, y2 y2Var) {
        this.f333163d = y2Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.v
    public void c() {
        m2.j("MicroMsg.JsApiInsertMap", "onBackground", null);
        y2 y2Var = this.f333163d;
        if (y2Var != null) {
            ((r51.n1) y2Var).F();
        }
    }
}
