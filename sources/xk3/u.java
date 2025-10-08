package xk3;

import android.content.Intent;
import android.os.Parcelable;
import android.view.View;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitSelectPayeeUI;
import com.tencent.mm.wallet_core.ui.z1;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class u extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BankRemitBankcardInputUI f424525d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(BankRemitBankcardInputUI bankRemitBankcardInputUI) {
        super(false);
        this.f424525d = bankRemitBankcardInputUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws ClassNotFoundException {
        BankRemitBankcardInputUI bankRemitBankcardInputUI = this.f424525d;
        if (bankRemitBankcardInputUI.M || !bankRemitBankcardInputUI.N) {
            bankRemitBankcardInputUI.R6(true);
        } else {
            Intent intent = new Intent(bankRemitBankcardInputUI.getContext(), (Class<?>) BankRemitSelectPayeeUI.class);
            ArrayList<? extends Parcelable> arrayList = bankRemitBankcardInputUI.f147183t;
            if (arrayList != null) {
                intent.putParcelableArrayListExtra("key_self_transfer_record_list", arrayList);
            }
            ArrayList<? extends Parcelable> arrayList2 = bankRemitBankcardInputUI.f147184u;
            if (arrayList2 != null) {
                intent.putParcelableArrayListExtra("key_freq_transfer_record_list", arrayList2);
            }
            bankRemitBankcardInputUI.startActivityForResult(intent, 1);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14673, 3);
    }
}
