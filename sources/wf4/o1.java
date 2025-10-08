package wf4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class o1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u1 f391708d;

    public o1(u1 u1Var) {
        this.f391708d = u1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerTypeDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f391708d.z();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerTypeDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
