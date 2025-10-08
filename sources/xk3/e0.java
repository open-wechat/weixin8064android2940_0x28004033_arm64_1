package xk3;

import android.content.Intent;
import android.os.Parcelable;
import android.view.View;
import com.tencent.mm.plugin.remittance.bankcard.model.BankcardElemParcel;
import com.tencent.mm.plugin.remittance.bankcard.model.EnterTimeParcel;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitSelectArriveTimeUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class e0 extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BankRemitBankcardInputUI f424469d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(BankRemitBankcardInputUI bankRemitBankcardInputUI) {
        super(false);
        this.f424469d = bankRemitBankcardInputUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws ClassNotFoundException {
        ArrayList<? extends Parcelable> arrayList;
        m2.j("MicroMsg.BankRemitBankcardInputUI", "click arrive time et", null);
        BankRemitBankcardInputUI bankRemitBankcardInputUI = this.f424469d;
        bankRemitBankcardInputUI.hideVKB();
        bankRemitBankcardInputUI.f147173g.e();
        if (BankRemitBankcardInputUI.N6(bankRemitBankcardInputUI)) {
            return;
        }
        Intent intent = new Intent(bankRemitBankcardInputUI.getContext(), (Class<?>) BankRemitSelectArriveTimeUI.class);
        BankcardElemParcel bankcardElemParcel = bankRemitBankcardInputUI.G;
        if (bankcardElemParcel != null && (arrayList = bankcardElemParcel.f147156o) != null) {
            intent.putParcelableArrayListExtra("key_arrive_time_parcel_list", arrayList);
        }
        EnterTimeParcel enterTimeParcel = bankRemitBankcardInputUI.F;
        if (enterTimeParcel != null) {
            intent.putExtra("key_select_arrive_time", enterTimeParcel.f147159d);
        }
        bankRemitBankcardInputUI.startActivityForResult(intent, 3);
    }
}
