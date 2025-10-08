package bf4;

import af4.r;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ni3;
import wq4.oi3;

/* loaded from: classes2.dex */
public final class e extends i {
    public e() {
        ni3 ni3Var = new ni3();
        ni3Var.f405667d = r.f2940c;
        p(ni3Var, new oi3(), 6401, "/cgi-bin/micromsg-bin/getwecoinbalance");
        m2.j("MicroMsg.CommonWeCoinCgi", "CgiGetWecoinBalanceRequest: ", null);
    }
}
