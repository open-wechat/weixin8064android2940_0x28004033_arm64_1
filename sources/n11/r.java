package n11;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.f37;
import wq4.s27;

/* loaded from: classes4.dex */
public final class r extends a {
    @Override // n11.a
    public Object b(String str, String str2, Object obj) {
        m2.j("MicroMsg.AppBrand.CmdPullGlobalConf", "call", null);
        ((qw.a) ((rw.r) n0.c(rw.r.class))).ya(38, 1, -1, false);
        ((qw.a) ((rw.r) n0.c(rw.r.class))).aa(38);
        return Boolean.TRUE;
    }

    @Override // n11.a
    public s27 d(Object obj) {
        f37 f37Var = (f37) obj;
        if (f37Var != null) {
            return f37Var.f398753d;
        }
        return null;
    }

    @Override // n11.a
    public String e() {
        return "CmdPullGlobalConf";
    }
}
