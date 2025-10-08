package sm1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.v4.HistoryCardListUI;
import tw4.g4;
import tw4.o4;

/* loaded from: classes4.dex */
public final class d1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HistoryCardListUI f357336d;

    public d1(HistoryCardListUI historyCardListUI) {
        this.f357336d = historyCardListUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        HistoryCardListUI historyCardListUI = this.f357336d;
        g4Var.d(1, historyCardListUI.getResources().getColor(R.color.f36314a31), historyCardListUI.getString(R.string.f46338t0));
    }
}
