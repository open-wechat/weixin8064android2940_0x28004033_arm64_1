package wf4;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerPersonDetailUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public final class x0 extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f391763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f391764e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(h3 h3Var, y0 y0Var) {
        super(false);
        this.f391763d = h3Var;
        this.f391764e = y0Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        h3 h3Var = this.f391763d;
        int adapterPosition = ((v0) h3Var).getAdapterPosition() - 2;
        y0 y0Var = this.f391764e;
        if (adapterPosition >= y0Var.f391767e.size() || ((v0) h3Var).getAdapterPosition() - 2 < 0) {
            m2.e("MicroMsg.WalletLedgerPersonDetailAdapter", "adapterPosition:" + ((v0) h3Var).getAdapterPosition() + "-2 is >=  " + y0Var.f391767e.size() + " || < 0", null);
            return;
        }
        uf4.u itemData = (uf4.u) y0Var.f391767e.get(((v0) h3Var).getAdapterPosition() - 2);
        s0 s0Var = y0Var.f391778s;
        if (s0Var != null) {
            int adapterPosition2 = ((v0) h3Var).getAdapterPosition() - 2;
            kotlin.jvm.internal.o.g(itemData, "itemData");
            m2.j("MicroMsg.WalletLedgerPersonDetailUI", "ClickItem index:" + adapterPosition2 + " msgId:" + itemData.f372703f, null);
            uf4.h hVar = uf4.p.f372672f;
            WalletLedgerPersonDetailUI walletLedgerPersonDetailUI = ((f1) s0Var).f391648a;
            AppCompatActivity context = walletLedgerPersonDetailUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            hVar.b(context, walletLedgerPersonDetailUI.f170414e, itemData);
        }
    }
}
