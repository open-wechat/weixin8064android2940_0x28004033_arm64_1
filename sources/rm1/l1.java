package rm1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.v2.CardTicketListUI;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class l1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardTicketListUI f347030d;

    public l1(CardTicketListUI cardTicketListUI) {
        this.f347030d = cardTicketListUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.add(0, 0, 1, this.f347030d.getString(R.string.jxt));
    }
}
