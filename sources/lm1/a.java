package lm1;

import com.tencent.mm.sdk.platformtools.m2;
import jm1.s;
import kotlin.jvm.internal.o;
import wq4.q90;
import wq4.s90;
import wq4.yf5;

/* loaded from: classes2.dex */
public final class a extends s {
    public a(String cardId) {
        o.g(cardId, "cardId");
        q90 q90Var = new q90();
        yf5 s90Var = new s90();
        q90Var.f408139d = cardId;
        p(q90Var, s90Var, 5027, "/cgi-bin/mmpay-bin/mktdeletecoupon");
        m2.j("MicroMsg.CgiDeleteCouponRequest", "cardid: %s", cardId);
    }
}
