package rm1;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.card.ui.v2.CardTicketListUI;

/* loaded from: classes.dex */
public final class n1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardTicketListUI f347057d;

    public n1(CardTicketListUI cardTicketListUI) {
        this.f347057d = cardTicketListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        CardTicketListUI cardTicketListUI = this.f347057d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) cardTicketListUI.getContext(), 1, false);
        i1Var.f198461i = new l1(cardTicketListUI);
        i1Var.f198469q = new m1(cardTicketListUI);
        i1Var.u();
        return false;
    }
}
