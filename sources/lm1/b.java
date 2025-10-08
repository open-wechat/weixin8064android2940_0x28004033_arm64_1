package lm1;

import com.tencent.mm.sdk.platformtools.m2;
import jm1.s;
import wq4.o43;
import wq4.p43;
import wq4.yf5;

/* loaded from: classes4.dex */
public final class b extends s {
    public b(long j16, long j17, int i16) {
        o43 o43Var = new o43();
        yf5 p43Var = new p43();
        o43Var.f406262d = j16;
        o43Var.f406263e = j17;
        o43Var.f406264f = i16;
        p(o43Var, p43Var, 4735, "/cgi-bin/mmpay-bin/mktgetcouponandgifthistory");
        m2.j("MicroMsg.CgiGetMemberCardHistoryRequest", "pageNum: " + j16 + ", pageSize: " + j17, null);
    }
}
