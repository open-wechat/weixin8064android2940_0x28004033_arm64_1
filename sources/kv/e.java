package kv;

import ev.t;
import gv.v0;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;

/* loaded from: classes8.dex */
public final class e extends b0 {
    @Override // l23.c0
    public String f() {
        return "getBrandServiceInfo";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        v0 v0Var = (v0) this.f295323a;
        if (v0Var != null) {
            d dVar = new d(this);
            t tVar = v0Var.f256342x;
            tVar.getClass();
            tVar.g("getBrandServiceSessionId", null, new ev.o(dVar));
        }
    }
}
