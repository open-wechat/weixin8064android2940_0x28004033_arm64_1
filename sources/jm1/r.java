package jm1;

import com.tencent.mm.boot.BuildConfig;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.q93;
import wq4.r93;
import wq4.yf5;

/* loaded from: classes4.dex */
public final class r extends s {
    public r(int i16, int i17, double d16, double d17) {
        q93 q93Var = new q93();
        yf5 r93Var = new r93();
        q93Var.f408140d = i16;
        q93Var.f408141e = i17;
        q93Var.f408142f = d16;
        q93Var.f408143g = d17;
        p(q93Var, r93Var, BuildConfig.VERSION_CODE, "/cgi-bin/mmpay-bin/mktgetmkttickethomepage");
        m2.j("MicroMsg.CgiGetMktTicketHomePage", "offset: %s, reqnum: %s", Integer.valueOf(i16), Integer.valueOf(i17));
    }
}
