package jv;

import ev.p;
import ev.t;
import gv.v0;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;

/* loaded from: classes8.dex */
public final class b extends b0 {
    @Override // l23.c0
    public String f() {
        return "getFrameSetOffsetInfo";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        String strOptString = data.optString("frameSetName");
        o.d(strOptString);
        if (strOptString.length() == 0) {
            r().invoke(h(1, "empty frameSetName"));
        }
        v0 v0Var = (v0) this.f295323a;
        if (v0Var != null) {
            a aVar = new a(this);
            t tVar = v0Var.f256342x;
            tVar.getClass();
            com.tencent.mm.flutter.plugin.proto.a0 a0VarH = com.tencent.mm.flutter.plugin.proto.b0.h();
            a0VarH.g(strOptString);
            tVar.g("getFrameSetOffsetInfo", a0VarH.build().toByteArray(), new p(aVar));
        }
    }
}
