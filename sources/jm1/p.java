package jm1;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.k93;
import wq4.l93;
import wq4.yf5;

/* loaded from: classes4.dex */
public final class p extends s {
    public p(int i16, int i17, double d16, double d17, int i18, int i19) {
        k93 k93Var = new k93();
        yf5 l93Var = new l93();
        k93Var.f402989d = i16;
        k93Var.f402990e = i17;
        k93Var.f402991f = d16;
        k93Var.f402992g = d17;
        k93Var.f402993h = i18;
        k93Var.f402994i = i19;
        p(k93Var, l93Var, 2619, "/cgi-bin/mmpay-bin/mktgetmktcardhomepage");
        m2.j("MicroMsg.CgiGetMktCardHomePage", "offset: %s, reqnum: %s, scene: %s, sortRule: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19));
    }
}
