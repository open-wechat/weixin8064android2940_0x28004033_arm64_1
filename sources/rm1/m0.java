package rm1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.v2.CardInvalidTicketListUI;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class m0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardInvalidTicketListUI f347051d;

    public m0(CardInvalidTicketListUI cardInvalidTicketListUI) {
        this.f347051d = cardInvalidTicketListUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        CardInvalidTicketListUI cardInvalidTicketListUI = this.f347051d;
        g4Var.d(1, cardInvalidTicketListUI.getResources().getColor(R.color.f36314a31), cardInvalidTicketListUI.getString(R.string.f46338t0));
    }
}
