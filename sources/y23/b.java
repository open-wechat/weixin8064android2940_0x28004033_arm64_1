package y23;

import com.tencent.mm.plugin.appbrand.jsapi.mc;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import q23.b1;

/* loaded from: classes8.dex */
public final class b extends b0 {
    @Override // l23.c0
    public String f() {
        return mc.NAME;
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        boolean zOptBoolean = data.optBoolean("enable");
        l23.e eVar = this.f295323a;
        b1 b1Var = eVar instanceof b1 ? (b1) eVar : null;
        if (b1Var != null) {
            b1Var.f332559g.g(zOptBoolean);
        }
        r().invoke(k());
    }
}
