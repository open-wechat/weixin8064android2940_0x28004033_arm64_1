package km1;

import com.tencent.mm.sdk.platformtools.m2;
import jm1.s;
import kotlin.jvm.internal.o;
import wq4.oc5;
import wq4.pc5;
import wq4.yf5;

/* loaded from: classes2.dex */
public final class d extends s {
    public d(String cardId, String userCardId) {
        o.g(cardId, "cardId");
        o.g(userCardId, "userCardId");
        oc5 oc5Var = new oc5();
        yf5 pc5Var = new pc5();
        oc5Var.f406469d = cardId;
        oc5Var.f406470e = userCardId;
        p(oc5Var, pc5Var, 2986, "/cgi-bin/mmpay-bin/mktremovecardinrecentlyusedlist");
        m2.j("MicroMsg.CgiRemoveCardInRecentlyUsedList", "card_id: " + cardId + ", code: " + userCardId, null);
    }
}
