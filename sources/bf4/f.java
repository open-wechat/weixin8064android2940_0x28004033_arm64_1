package bf4;

import af4.r;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.pi3;
import wq4.qi3;

/* loaded from: classes2.dex */
public final class f extends i {
    public f() {
        pi3 pi3Var = new pi3();
        pi3Var.f407384d = r.f2940c;
        p(pi3Var, new qi3(), 6633, "/cgi-bin/micromsg-bin/getwecoinpageinfo");
        m2.j("MicroMsg.CommonWeCoinCgi", "CgiGetWecoinPageInfoRequest: ", null);
    }
}
