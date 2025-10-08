package xk3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitSelectPayeeUI;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes8.dex */
public class q1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BankRemitSelectPayeeUI f424509d;

    public q1(BankRemitSelectPayeeUI bankRemitSelectPayeeUI) {
        this.f424509d = bankRemitSelectPayeeUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        x3.i(new p1(this), 500L);
    }
}
