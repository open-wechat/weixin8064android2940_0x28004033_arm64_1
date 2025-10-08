package bf4;

import af4.r;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wq4.sq;
import wq4.tq;

/* loaded from: classes2.dex */
public final class a extends i {
    public a(String billNo) {
        o.g(billNo, "billNo");
        sq sqVar = new sq();
        sqVar.f410090d = billNo;
        sqVar.f410091e = r.f2940c;
        p(sqVar, new tq(), 6233, "/cgi-bin/micromsg-bin/cancelwecoinrecharge");
        m2.j("MicroMsg.CommonWeCoinCgi", "CgiCancelWecoinRechargeRequest: billNo: ".concat(billNo), null);
    }
}
