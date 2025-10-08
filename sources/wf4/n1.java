package wf4;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerPersonUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class n1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WalletLedgerPersonUI f391698d;

    public n1(WalletLedgerPersonUI walletLedgerPersonUI) {
        this.f391698d = walletLedgerPersonUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WalletLedgerPersonUI walletLedgerPersonUI = this.f391698d;
        AppCompatActivity context = walletLedgerPersonUI.getContext();
        TextView textView = walletLedgerPersonUI.f170445t;
        if (textView == null) {
            kotlin.jvm.internal.o.o("allTradeBtn");
            throw null;
        }
        int iC = is4.a.c(context, textView.getTop());
        AppCompatActivity context2 = walletLedgerPersonUI.getContext();
        RecyclerView recyclerView = walletLedgerPersonUI.f170443r;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("detailListView");
            throw null;
        }
        int iC2 = is4.a.c(context2, recyclerView.getBottom());
        m2.j("MicroMsg.WalletLedgerPersonUI", "detailListView.post textTop:" + iC + " listBottom:" + iC2, null);
        RecyclerView recyclerView2 = walletLedgerPersonUI.f170443r;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("detailListView");
            throw null;
        }
        c2 adapter = recyclerView2.getAdapter();
        kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerPersonAdapter");
        r0 r0Var = (r0) adapter;
        if ((iC2 - 30) + 16 <= iC) {
            TextView textView2 = walletLedgerPersonUI.f170445t;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("allTradeBtn");
                throw null;
            }
            textView2.setVisibility(0);
            View view = r0Var.f391725p;
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerPersonUI$initView$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerPersonUI$initView$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        TextView textView3 = walletLedgerPersonUI.f170445t;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("allTradeBtn");
            throw null;
        }
        textView3.setVisibility(8);
        View view2 = r0Var.f391725p;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerPersonUI$initView$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerPersonUI$initView$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        m1 m1Var = new m1(walletLedgerPersonUI);
        r0Var.f391727r = m1Var;
        View view3 = r0Var.f391725p;
        if (view3 != null) {
            view3.setOnClickListener(m1Var);
        }
    }
}
