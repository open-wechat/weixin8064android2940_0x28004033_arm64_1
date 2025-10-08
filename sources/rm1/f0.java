package rm1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.v2.CardInvalidTicketListUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.p93;

/* loaded from: classes4.dex */
public final class f0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardInvalidTicketListUI f346999a;

    public f0(CardInvalidTicketListUI cardInvalidTicketListUI) {
        this.f346999a = cardInvalidTicketListUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.CardInvalidTicketListUI", "errtype: %s, errcode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        CardInvalidTicketListUI cardInvalidTicketListUI = this.f346999a;
        cardInvalidTicketListUI.f89827s = false;
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            if (cardInvalidTicketListUI.f89829u) {
                cardInvalidTicketListUI.f89829u = false;
            }
            um1.a0.q(cardInvalidTicketListUI, "");
            return oh5.f0.f319900a;
        }
        com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
        p93 p93Var = (p93) fVar2;
        m2.j("MicroMsg.CardInvalidTicketListUI", "retCode: %s", Integer.valueOf(p93Var.f407194d));
        if (p93Var.f407194d != 0) {
            if (cardInvalidTicketListUI.f89829u) {
                cardInvalidTicketListUI.f89829u = false;
            }
            um1.a0.r(cardInvalidTicketListUI, p93Var.f407195e);
            return fVar2;
        }
        cardInvalidTicketListUI.f89824p = p93Var.f407196f;
        cardInvalidTicketListUI.f89826r = p93Var.f407197g == 1;
        boolean z16 = p93Var.f407199i == 1;
        cardInvalidTicketListUI.f89828t = z16;
        m2.j("MicroMsg.CardInvalidTicketListUI", "update clear btn: %s", Boolean.valueOf(z16));
        boolean z17 = cardInvalidTicketListUI.f89828t;
        ArrayList arrayList = cardInvalidTicketListUI.f89823o;
        if (z17) {
            cardInvalidTicketListUI.addTextOptionMenu(0, cardInvalidTicketListUI.getString(R.string.arp), new q0(cardInvalidTicketListUI));
            if (arrayList.isEmpty()) {
                cardInvalidTicketListUI.enableOptionMenu(0, false);
            } else {
                cardInvalidTicketListUI.enableOptionMenu(0, true);
            }
        } else {
            cardInvalidTicketListUI.removeOptionMenu(0);
        }
        if (cardInvalidTicketListUI.f89826r) {
            cardInvalidTicketListUI.Q6().k1(false);
        } else {
            cardInvalidTicketListUI.Q6().k1(true);
        }
        if (cardInvalidTicketListUI.f89829u) {
            arrayList.clear();
            cardInvalidTicketListUI.f89829u = false;
        }
        cardInvalidTicketListUI.S6(p93Var.f407198h);
        return fVar2;
    }
}
