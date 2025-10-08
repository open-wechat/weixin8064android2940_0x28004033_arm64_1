package lm1;

import com.tencent.mm.sdk.platformtools.m2;
import jm1.s;
import wq4.q43;
import wq4.r43;
import wq4.yf5;

/* loaded from: classes4.dex */
public final class c extends s {
    public c(long j16, long j17, int i16) {
        q43 q43Var = new q43();
        yf5 r43Var = new r43();
        q43Var.f407994d = j16;
        q43Var.f407995e = j17;
        q43Var.f407996f = i16;
        p(q43Var, r43Var, 4796, "/cgi-bin/mmpay-bin/mktgetcouponandgiftlist");
        m2.j("MicroMsg.CgiGetCouponAndGiftList", "pageNum: " + j16 + ", pageSize: " + j17, null);
    }
}
