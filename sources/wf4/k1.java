package wf4;

import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerPersonUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class k1 extends t2 {

    /* renamed from: d */
    public final /* synthetic */ WalletLedgerPersonUI f391680d;

    public k1(WalletLedgerPersonUI walletLedgerPersonUI) {
        this.f391680d = walletLedgerPersonUI;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerPersonUI$initData$3", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerPersonUI$initData$3", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerPersonUI$initData$3", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            int iW = ((LinearLayoutManager) layoutManager).w();
            WalletLedgerPersonUI walletLedgerPersonUI = this.f391680d;
            if (iW > 0) {
                TextView textView = walletLedgerPersonUI.f170444s;
                if (textView == null) {
                    kotlin.jvm.internal.o.o("headerBkDescView");
                    throw null;
                }
                textView.setVisibility(0);
            } else {
                TextView textView2 = walletLedgerPersonUI.f170444s;
                if (textView2 == null) {
                    kotlin.jvm.internal.o.o("headerBkDescView");
                    throw null;
                }
                textView2.setVisibility(8);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerPersonUI$initData$3", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
