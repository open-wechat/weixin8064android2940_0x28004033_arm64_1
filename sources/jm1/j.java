package jm1;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.q90;
import wq4.r90;
import wq4.yf5;

/* loaded from: classes2.dex */
public final class j extends s {
    public j(String cardId) {
        kotlin.jvm.internal.o.g(cardId, "cardId");
        q90 q90Var = new q90();
        yf5 r90Var = new r90();
        q90Var.f408139d = cardId;
        p(q90Var, r90Var, 1739, "/cgi-bin/mmpay-bin/mktdeletecardinticketlist");
        m2.j("MicroMsg.CgiDeleteCardInTicketList", "cardid: %s", cardId);
    }
}
