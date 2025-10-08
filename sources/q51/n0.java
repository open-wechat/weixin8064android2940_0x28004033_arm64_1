package q51;

import com.tencent.mm.sdk.platformtools.m2;
import r51.y2;

/* loaded from: classes11.dex */
public class n0 implements com.tencent.mm.plugin.appbrand.jsapi.x {

    /* renamed from: d */
    public final /* synthetic */ y2 f333164d;

    public n0(i1 i1Var, y2 y2Var) {
        this.f333164d = y2Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.x
    public void b() {
        m2.j("MicroMsg.JsApiInsertMap", "onForeground", null);
        y2 y2Var = this.f333164d;
        if (y2Var != null) {
            ((r51.n1) y2Var).G();
        }
    }
}
