package rm1;

import com.tencent.mm.plugin.card.ui.v2.CardInvalidTicketListUI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.p90;

/* loaded from: classes4.dex */
public final class e0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardInvalidTicketListUI f346991a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f346992b;

    public e0(CardInvalidTicketListUI cardInvalidTicketListUI, String str) {
        this.f346991a = cardInvalidTicketListUI;
        this.f346992b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.CardInvalidTicketListUI", "errtype: %s, errcode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        int i16 = fVar.f66520a;
        CardInvalidTicketListUI cardInvalidTicketListUI = this.f346991a;
        if (i16 == 0 && fVar.f66521b == 0) {
            p90 p90Var = (p90) fVar.f66523d;
            m2.j("MicroMsg.CardInvalidTicketListUI", "retCode: %s", Integer.valueOf(p90Var.f407192d));
            if (p90Var.f407192d == 0) {
                cardInvalidTicketListUI.P6().x(this.f346992b);
            } else {
                um1.a0.r(cardInvalidTicketListUI, p90Var.f407193e);
            }
        } else {
            um1.a0.q(cardInvalidTicketListUI, "");
        }
        Boolean bool = Boolean.FALSE;
        int i17 = CardInvalidTicketListUI.f89820w;
        cardInvalidTicketListUI.R6(bool);
        return oh5.f0.f319900a;
    }
}
