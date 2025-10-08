package qu;

import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import mu.r;
import mu.v;
import ou.c0;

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
        c0 c0Var = (c0) this.f295323a;
        if (c0Var != null) {
            a aVar = new a(this);
            v vVar = c0Var.f322371x;
            vVar.getClass();
            com.tencent.mm.flutter.plugin.proto.a0 a0VarH = com.tencent.mm.flutter.plugin.proto.b0.h();
            a0VarH.g(strOptString);
            vVar.g("getFrameSetOffsetInfo", a0VarH.build().toByteArray(), new r(aVar));
        }
    }
}
