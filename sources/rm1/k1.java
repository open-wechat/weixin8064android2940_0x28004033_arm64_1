package rm1;

import android.view.MenuItem;
import com.tencent.mm.plugin.card.ui.v2.CardTicketListUI;
import tw4.t4;
import wq4.os4;

/* loaded from: classes4.dex */
public final class k1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardTicketListUI f347022d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ os4 f347023e;

    public k1(CardTicketListUI cardTicketListUI, os4 os4Var) {
        this.f347022d = cardTicketListUI;
        this.f347023e = os4Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            os4 os4Var = this.f347023e;
            kotlin.jvm.internal.o.d(os4Var);
            String user_card_id = os4Var.f406771d;
            kotlin.jvm.internal.o.f(user_card_id, "user_card_id");
            int i17 = CardTicketListUI.C;
            CardTicketListUI cardTicketListUI = this.f347022d;
            cardTicketListUI.O6(user_card_id);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[5];
            kotlin.jvm.internal.o.d(os4Var);
            objArr[0] = Integer.valueOf(os4Var.f406775h);
            kotlin.jvm.internal.o.d(os4Var);
            objArr[1] = os4Var.f406771d;
            v0 v0Var = cardTicketListUI.f89840n;
            if (v0Var == null) {
                kotlin.jvm.internal.o.o("mTicketAdapter");
                throw null;
            }
            kotlin.jvm.internal.o.d(os4Var);
            String user_card_id2 = os4Var.f406771d;
            kotlin.jvm.internal.o.f(user_card_id2, "user_card_id");
            kotlin.jvm.internal.o.d(os4Var);
            objArr[2] = Integer.valueOf(v0Var.w(user_card_id2, os4Var.f406775h));
            objArr[3] = 4;
            objArr[4] = Integer.valueOf(cardTicketListUI.f89846t);
            g0Var.c(16326, objArr);
        }
    }
}
