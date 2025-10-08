package jm1;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.i33;
import wq4.j33;
import wq4.yf5;

/* loaded from: classes4.dex */
public final class o extends s {
    public o(String marchantId, long j16, double d16, double d17, int i16, int i17) {
        kotlin.jvm.internal.o.g(marchantId, "marchantId");
        i33 i33Var = new i33();
        yf5 j33Var = new j33();
        i33Var.f401305d = marchantId;
        i33Var.f401308g = j16;
        i33Var.f401306e = d16;
        i33Var.f401307f = d17;
        i33Var.f401309h = i16;
        i33Var.f401310i = i17;
        p(i33Var, j33Var, 2769, "/cgi-bin/mmpay-bin/mktgetcardpkgmchinfo");
        m2.j("MicroMsg.CgiGetCardPkgMchInfo", "marchantid: %s, lastReceiveTime: %s, lat: %s, long: %s", marchantId, Long.valueOf(j16), Double.valueOf(d16), Double.valueOf(d17));
    }
}
