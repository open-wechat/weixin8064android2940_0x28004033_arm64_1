package rm1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.v2.CardTicketListUI;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class j1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardTicketListUI f347016d;

    public j1(CardTicketListUI cardTicketListUI) {
        this.f347016d = cardTicketListUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        CardTicketListUI cardTicketListUI = this.f347016d;
        g4Var.d(1, cardTicketListUI.getResources().getColor(R.color.f36314a31), cardTicketListUI.getString(R.string.f46338t0));
    }
}
