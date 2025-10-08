package rm1;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.v2.CardInvalidTicketListUI;

/* loaded from: classes.dex */
public final class q0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardInvalidTicketListUI f347069d;

    public q0(CardInvalidTicketListUI cardInvalidTicketListUI) {
        this.f347069d = cardInvalidTicketListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        CardInvalidTicketListUI cardInvalidTicketListUI = this.f347069d;
        tw4.e1.J(cardInvalidTicketListUI.getContext(), false, cardInvalidTicketListUI.getString(R.string.ata), "", cardInvalidTicketListUI.getString(R.string.f46912bb1), cardInvalidTicketListUI.getString(R.string.baz), new o0(cardInvalidTicketListUI), p0.f347063d);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16322, 10);
        return false;
    }
}
