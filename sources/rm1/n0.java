package rm1;

import android.view.MenuItem;
import com.tencent.mm.plugin.card.ui.v2.CardInvalidTicketListUI;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t4;
import wq4.os4;

/* loaded from: classes.dex */
public final class n0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardInvalidTicketListUI f347055d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ os4 f347056e;

    public n0(CardInvalidTicketListUI cardInvalidTicketListUI, os4 os4Var) {
        this.f347055d = cardInvalidTicketListUI;
        this.f347056e = os4Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            os4 os4Var = this.f347056e;
            kotlin.jvm.internal.o.d(os4Var);
            String user_card_id = os4Var.f406771d;
            kotlin.jvm.internal.o.f(user_card_id, "user_card_id");
            int i17 = CardInvalidTicketListUI.f89820w;
            CardInvalidTicketListUI cardInvalidTicketListUI = this.f347055d;
            cardInvalidTicketListUI.getClass();
            m2.j("MicroMsg.CardInvalidTicketListUI", "do delete ticket: %s", user_card_id);
            cardInvalidTicketListUI.R6(Boolean.TRUE);
            new jm1.i(user_card_id).j().s(new e0(cardInvalidTicketListUI, user_card_id));
        }
    }
}
