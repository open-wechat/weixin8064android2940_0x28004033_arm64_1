package lm1;

import com.tencent.mm.sdk.platformtools.m2;
import jm1.s;
import kotlin.jvm.internal.o;
import wq4.qc5;
import wq4.rc5;
import wq4.yf5;

/* loaded from: classes2.dex */
public final class e extends s {
    public e(String cardId) {
        o.g(cardId, "cardId");
        qc5 qc5Var = new qc5();
        yf5 rc5Var = new rc5();
        qc5Var.f408202d = cardId;
        p(qc5Var, rc5Var, 5170, "/cgi-bin/mmpay-bin/mktremovecoupon");
        m2.j("MicroMsg.CgiRemoveCouponRequest", "cardid: %s", cardId);
    }
}
