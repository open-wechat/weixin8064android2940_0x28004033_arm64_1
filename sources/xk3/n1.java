package xk3;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitSelectPayeeUI;

/* loaded from: classes8.dex */
public class n1 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BankRemitSelectPayeeUI f424497d;

    public n1(BankRemitSelectPayeeUI bankRemitSelectPayeeUI) {
        this.f424497d = bankRemitSelectPayeeUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        BankRemitSelectPayeeUI bankRemitSelectPayeeUI = this.f424497d;
        bankRemitSelectPayeeUI.f147232g.b(view, i16, j16, bankRemitSelectPayeeUI, bankRemitSelectPayeeUI);
        return true;
    }
}
