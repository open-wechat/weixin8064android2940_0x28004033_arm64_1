package rm1;

import com.tencent.mm.plugin.card.ui.v2.CardTicketListUI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.r90;

/* loaded from: classes4.dex */
public final class b1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardTicketListUI f346971a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f346972b;

    public b1(CardTicketListUI cardTicketListUI, String str) {
        this.f346971a = cardTicketListUI;
        this.f346972b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.CardTicketListUI", "errtype: %s, errcode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        int i16 = fVar.f66520a;
        CardTicketListUI cardTicketListUI = this.f346971a;
        if (i16 == 0 && fVar.f66521b == 0) {
            r90 r90Var = (r90) fVar.f66523d;
            m2.j("MicroMsg.CardTicketListUI", "retCode: %s", Integer.valueOf(r90Var.f408884d));
            if (r90Var.f408884d == 0) {
                v0 v0Var = cardTicketListUI.f89840n;
                if (v0Var == null) {
                    kotlin.jvm.internal.o.o("mTicketAdapter");
                    throw null;
                }
                v0Var.x(this.f346972b);
            } else {
                um1.a0.r(cardTicketListUI, r90Var.f408885e);
            }
        } else {
            um1.a0.q(cardTicketListUI, "");
        }
        Boolean bool = Boolean.FALSE;
        int i17 = CardTicketListUI.C;
        cardTicketListUI.Q6(bool);
        return oh5.f0.f319900a;
    }
}
