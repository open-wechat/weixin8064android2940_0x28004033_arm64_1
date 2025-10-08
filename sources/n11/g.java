package n11;

import com.tencent.mm.plugin.appbrand.app.h9;
import h21.a3;
import h21.d3;
import wq4.s27;
import wq4.x27;

/* loaded from: classes4.dex */
public final class g extends a {
    @Override // n11.a
    public Object b(String str, String str2, Object obj) {
        x27 x27Var = (x27) obj;
        if (str2 == null || str2.length() == 0) {
            return Boolean.FALSE;
        }
        String str3 = x27Var != null ? x27Var.f413963e : null;
        if (str3 == null) {
            return Boolean.FALSE;
        }
        o11.f.INSTANCE.b(x27Var.f413962d.f409550f, 215);
        return Boolean.valueOf(((d3) h9.Ma(d3.class)).R0(str2, str3, a3.f258108h));
    }

    @Override // n11.a
    public s27 d(Object obj) {
        x27 x27Var = (x27) obj;
        if (x27Var != null) {
            return x27Var.f413962d;
        }
        return null;
    }

    @Override // n11.a
    public String e() {
        return "CmdGetExptInfo";
    }
}
