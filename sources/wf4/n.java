package wf4;

import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public final class n extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f391691d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h3 f391692e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f391693f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, h3 h3Var, int i16) {
        super(false);
        this.f391691d = oVar;
        this.f391692e = h3Var;
        this.f391693f = i16;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        o oVar = this.f391691d;
        int size = oVar.f391700e.size();
        h3 h3Var = this.f391692e;
        if (size <= ((m) h3Var).getAdapterPosition()) {
            m2.e("MicroMsg.WalletLedgerDayCellAdapter", "onRealClick data.size:" + oVar.f391700e.size() + " is small than " + this.f391693f, null);
            return;
        }
        uf4.u uVar = (uf4.u) oVar.f391700e.get(((m) h3Var).getAdapterPosition());
        l lVar = oVar.f391702g;
        if (lVar != null) {
            lVar.a(uVar);
        }
    }
}
