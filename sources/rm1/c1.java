package rm1;

import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.plugin.card.ui.v2.CardTicketListUI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.r93;

/* loaded from: classes4.dex */
public final class c1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardTicketListUI f346975a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f346976b;

    public c1(CardTicketListUI cardTicketListUI, boolean z16) {
        this.f346975a = cardTicketListUI;
        this.f346976b = z16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.CardTicketListUI", "errtype: %s, errcode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        CardTicketListUI cardTicketListUI = this.f346975a;
        cardTicketListUI.f89844r = false;
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            if (cardTicketListUI.f89845s) {
                cardTicketListUI.f89845s = false;
            }
            um1.a0.q(cardTicketListUI, "");
            return oh5.f0.f319900a;
        }
        com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
        r93 r93Var = (r93) fVar2;
        m2.j("MicroMsg.CardTicketListUI", "retCode: %s", Integer.valueOf(r93Var.f408886d));
        if (r93Var.f408886d != 0) {
            um1.a0.r(cardTicketListUI, r93Var.f408887e);
            if (!cardTicketListUI.f89845s) {
                return fVar2;
            }
            cardTicketListUI.f89845s = false;
            return fVar2;
        }
        cardTicketListUI.f89841o = r93Var.f408888f;
        boolean z16 = r93Var.f408889g == 1;
        cardTicketListUI.f89843q = z16;
        if (z16) {
            LoadMoreRecyclerView loadMoreRecyclerView = cardTicketListUI.f89839m;
            if (loadMoreRecyclerView == null) {
                kotlin.jvm.internal.o.o("mTicketRv");
                throw null;
            }
            loadMoreRecyclerView.k1(false);
        } else {
            LoadMoreRecyclerView loadMoreRecyclerView2 = cardTicketListUI.f89839m;
            if (loadMoreRecyclerView2 == null) {
                kotlin.jvm.internal.o.o("mTicketRv");
                throw null;
            }
            loadMoreRecyclerView2.k1(true);
        }
        if (cardTicketListUI.f89845s || this.f346976b) {
            cardTicketListUI.f89849w.clear();
            cardTicketListUI.f89847u.clear();
            cardTicketListUI.f89848v.clear();
            cardTicketListUI.f89850x = null;
            cardTicketListUI.f89845s = false;
        }
        cardTicketListUI.R6(r93Var.f408890h, r93Var.f408891i, r93Var.f408892m, r93Var.f408893n);
        return fVar2;
    }
}
