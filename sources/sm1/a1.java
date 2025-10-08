package sm1;

import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.plugin.card.ui.v4.HistoryCardListUI;

/* loaded from: classes4.dex */
public final class a1 implements me1.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HistoryCardListUI f357322a;

    public a1(HistoryCardListUI historyCardListUI) {
        this.f357322a = historyCardListUI;
    }

    @Override // me1.j
    public final void a(LoadMoreRecyclerView loadMoreRecyclerView, c2 c2Var) {
        HistoryCardListUI historyCardListUI = this.f357322a;
        k kVar = historyCardListUI.f90044o;
        if (kVar != null) {
            kVar.D3(historyCardListUI);
        } else {
            kotlin.jvm.internal.o.o("mViewModel");
            throw null;
        }
    }
}
