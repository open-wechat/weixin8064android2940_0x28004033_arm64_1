package d33;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import l23.a0;
import l23.b0;
import nx.u0;
import ox.b2;

/* loaded from: classes.dex */
public final class e extends b0 {
    @Override // l23.c0
    public String f() {
        return com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.o.NAME;
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.b0
    public void s(a0 data) {
        Context contextB;
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("MBJsApiHandleEcsAction", "MBJsApiHandleEcsAction: " + data, null);
        b2 b2Var = (b2) n0.c(b2.class);
        l23.e eVar = this.f295323a;
        if (eVar == null || (contextB = eVar.B()) == null) {
            contextB = a3.f181960a;
        }
        ((u0) b2Var).fa(3, contextB, data, new d(this), null);
    }
}
