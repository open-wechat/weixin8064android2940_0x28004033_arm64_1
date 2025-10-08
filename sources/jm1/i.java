package jm1;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.o90;
import wq4.p90;
import wq4.yf5;

/* loaded from: classes2.dex */
public final class i extends s {
    public i(String cardId) {
        kotlin.jvm.internal.o.g(cardId, "cardId");
        o90 o90Var = new o90();
        yf5 p90Var = new p90();
        o90Var.f406381d = cardId;
        p(o90Var, p90Var, 2707, "/cgi-bin/mmpay-bin/mktdeletecardininvalidlist");
        m2.j("MicroMsg.CgiDeleteCardInInvalidList", "cardid: %s", cardId);
    }
}
