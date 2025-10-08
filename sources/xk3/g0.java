package xk3;

import android.app.Dialog;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.remittance.bankcard.model.BankcardElemParcel;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.sb;

/* loaded from: classes10.dex */
public class g0 extends sb {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BankRemitBankcardInputUI f424474e;

    public g0(BankRemitBankcardInputUI bankRemitBankcardInputUI) {
        this.f424474e = bankRemitBankcardInputUI;
    }

    @Override // com.tencent.mm.ui.sb
    public void a(View view) {
        m2.j("MicroMsg.BankRemitBankcardInputUI", "click next btn", null);
        BankRemitBankcardInputUI bankRemitBankcardInputUI = this.f424474e;
        bankRemitBankcardInputUI.hideVKB();
        bankRemitBankcardInputUI.hideTenpayKB();
        if (BankRemitBankcardInputUI.N6(bankRemitBankcardInputUI)) {
            return;
        }
        String text = bankRemitBankcardInputUI.f147172f.getText();
        String text2 = bankRemitBankcardInputUI.f147173g.getText();
        if (x8.K0(text) || text.trim().isEmpty() || x8.K0(text2) || text2.trim().isEmpty() || bankRemitBankcardInputUI.G == null) {
            m2.s("MicroMsg.BankRemitBankcardInputUI", "args is empty, payeeName: %s, bankCardNo: %s, bankcard: %s", text, text2, bankRemitBankcardInputUI.G);
            return;
        }
        m2.j("MicroMsg.BankRemitBankcardInputUI", "onRealClick() ifGetOperation:%s waitingGetOperation:%s ifAutoNext:%s", Boolean.valueOf(bankRemitBankcardInputUI.S), Boolean.valueOf(bankRemitBankcardInputUI.T), Boolean.valueOf(bankRemitBankcardInputUI.U));
        if (bankRemitBankcardInputUI.S) {
            if (BankRemitBankcardInputUI.O6(bankRemitBankcardInputUI)) {
                if (bankRemitBankcardInputUI.f147171J) {
                    m2.j("MicroMsg.BankRemitBankcardInputUI", "from record goto next direct", null);
                    BankRemitBankcardInputUI.P6(bankRemitBankcardInputUI);
                    return;
                }
                BankcardElemParcel bankcardElemParcel = bankRemitBankcardInputUI.G;
                String str = bankcardElemParcel.f147149e;
                String str2 = bankcardElemParcel.f147148d;
                m2.j("MicroMsg.BankRemitBankcardInputUI", "do check bank bind: %s %s", str, str2);
                bankRemitBankcardInputUI.doSceneProgress(new vk3.d(text, text2, str, str2));
                return;
            }
            return;
        }
        bankRemitBankcardInputUI.U = true;
        bankRemitBankcardInputUI.V = text;
        bankRemitBankcardInputUI.W = text2;
        Dialog dialog = bankRemitBankcardInputUI.E;
        if (dialog != null) {
            dialog.show();
        } else {
            bankRemitBankcardInputUI.E = tw4.e1.P(bankRemitBankcardInputUI, bankRemitBankcardInputUI.getString(R.string.f46357tj), bankRemitBankcardInputUI.getString(R.string.kvq), true, true, new f0(this));
        }
        if (bankRemitBankcardInputUI.T) {
            return;
        }
        m2.j("MicroMsg.BankRemitBankcardInputUI", "do operation", null);
        bankRemitBankcardInputUI.T = true;
        bankRemitBankcardInputUI.doSceneProgress(new vk3.i(), false);
    }
}
