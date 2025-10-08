package wf4;

import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerPersonDetailUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class g1 extends t2 {

    /* renamed from: d */
    public final /* synthetic */ WalletLedgerPersonDetailUI f391653d;

    public g1(WalletLedgerPersonDetailUI walletLedgerPersonDetailUI) {
        this.f391653d = walletLedgerPersonDetailUI;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerPersonDetailUI$updateRecyclerView$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerPersonDetailUI$updateRecyclerView$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerPersonDetailUI$updateRecyclerView$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            int iW = ((LinearLayoutManager) layoutManager).w();
            WalletLedgerPersonDetailUI walletLedgerPersonDetailUI = this.f391653d;
            if (iW > 0) {
                LinearLayout linearLayout = walletLedgerPersonDetailUI.f170426t;
                if (linearLayout == null) {
                    kotlin.jvm.internal.o.o("toolBarLayout");
                    throw null;
                }
                linearLayout.setVisibility(0);
            } else {
                LinearLayout linearLayout2 = walletLedgerPersonDetailUI.f170426t;
                if (linearLayout2 == null) {
                    kotlin.jvm.internal.o.o("toolBarLayout");
                    throw null;
                }
                linearLayout2.setVisibility(8);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerPersonDetailUI$updateRecyclerView$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
