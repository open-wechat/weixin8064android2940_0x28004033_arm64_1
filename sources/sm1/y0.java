package sm1;

import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.plugin.card.ui.v4.HistoryCardListUI;

/* loaded from: classes4.dex */
public final class y0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HistoryCardListUI f357433d;

    public y0(HistoryCardListUI historyCardListUI) {
        this.f357433d = historyCardListUI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        o0 o0Var = (o0) obj;
        int i16 = HistoryCardListUI.f90041s;
        HistoryCardListUI historyCardListUI = this.f357433d;
        historyCardListUI.getClass();
        if (o0Var != null) {
            int iOrdinal = o0Var.ordinal();
            boolean z16 = true;
            if (iOrdinal == 3) {
                LoadMoreRecyclerView loadMoreRecyclerView = historyCardListUI.f90042m;
                if (loadMoreRecyclerView != null) {
                    loadMoreRecyclerView.k1(true);
                    return;
                } else {
                    kotlin.jvm.internal.o.o("mHistoryCardListRv");
                    throw null;
                }
            }
            if (iOrdinal == 4) {
                LoadMoreRecyclerView loadMoreRecyclerView2 = historyCardListUI.f90042m;
                if (loadMoreRecyclerView2 != null) {
                    loadMoreRecyclerView2.k1(false);
                    return;
                } else {
                    kotlin.jvm.internal.o.o("mHistoryCardListRv");
                    throw null;
                }
            }
            if (iOrdinal != 5) {
                return;
            }
            String str = o0Var.f357411d;
            if (str != null && str.length() != 0) {
                z16 = false;
            }
            if (z16) {
                um1.a0.q(historyCardListUI.getContext(), "");
            } else {
                um1.a0.r(historyCardListUI.getContext(), o0Var.f357411d);
            }
        }
    }
}
