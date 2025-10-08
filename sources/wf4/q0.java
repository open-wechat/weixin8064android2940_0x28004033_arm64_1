package wf4;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerPersonUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public final class q0 extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f391713d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f391714e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(h3 h3Var, r0 r0Var) {
        super(false);
        this.f391713d = h3Var;
        this.f391714e = r0Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        h3 h3Var = this.f391713d;
        int adapterPosition = ((o0) h3Var).getAdapterPosition() - 2;
        r0 r0Var = this.f391714e;
        if (adapterPosition >= r0Var.f391717e.size() || ((o0) h3Var).getAdapterPosition() - 2 < 0) {
            m2.e("MicroMsg.WalletLedgerPersonAdapter", "adapterPosition:" + ((o0) h3Var).getAdapterPosition() + "-2 is >=  " + r0Var.f391717e.size() + " || < 0", null);
            return;
        }
        uf4.u itemData = (uf4.u) r0Var.f391717e.get(((o0) h3Var).getAdapterPosition() - 2);
        l0 l0Var = r0Var.f391726q;
        if (l0Var != null) {
            int adapterPosition2 = ((o0) h3Var).getAdapterPosition() - 2;
            kotlin.jvm.internal.o.g(itemData, "itemData");
            m2.j("MicroMsg.WalletLedgerPersonUI", "ClickItem index:" + adapterPosition2 + " msgId:" + itemData.f372703f, null);
            uf4.h hVar = uf4.p.f372672f;
            WalletLedgerPersonUI walletLedgerPersonUI = ((j1) l0Var).f391671a;
            AppCompatActivity context = walletLedgerPersonUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            hVar.b(context, walletLedgerPersonUI.f170433e, itemData);
        }
    }
}
