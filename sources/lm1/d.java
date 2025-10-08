package lm1;

import com.tencent.mm.sdk.platformtools.m2;
import jm1.s;
import wq4.e93;
import wq4.f93;
import wq4.yf5;

/* loaded from: classes2.dex */
public final class d extends s {
    public d(long j16, long j17) {
        e93 e93Var = new e93();
        yf5 f93Var = new f93();
        e93Var.f398048d = j16;
        e93Var.f398049e = j17;
        p(e93Var, f93Var, 4406, "/cgi-bin/mmpay-bin/mktgetmembercardhistory");
        m2.j("MicroMsg.CgiGetMemberCardHistoryRequest", "pageNum: " + j16 + ", pageSize: " + j17, null);
    }
}
