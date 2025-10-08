package xk3;

import android.view.View;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public class d0 extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BankRemitBankcardInputUI f424464d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(BankRemitBankcardInputUI bankRemitBankcardInputUI) {
        super(false);
        this.f424464d = bankRemitBankcardInputUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws ClassNotFoundException {
        BankRemitBankcardInputUI bankRemitBankcardInputUI = this.f424464d;
        bankRemitBankcardInputUI.hideVKB();
        bankRemitBankcardInputUI.f147173g.e();
        String text = bankRemitBankcardInputUI.f147173g.getText();
        if (!bankRemitBankcardInputUI.P || x8.K0(text)) {
            BankRemitBankcardInputUI.M6(bankRemitBankcardInputUI);
            return;
        }
        String mD5Value = bankRemitBankcardInputUI.f147173g.getMD5Value();
        bankRemitBankcardInputUI.getClass();
        m2.j("MicroMsg.BankRemitBankcardInputUI", "do query bankinfo by cardNo", null);
        if (bankRemitBankcardInputUI.L != null) {
            m2.j("MicroMsg.BankRemitBankcardInputUI", "cancel pre scene", null);
            bankRemitBankcardInputUI.cancelNetScene(bankRemitBankcardInputUI.L);
        }
        bankRemitBankcardInputUI.P = false;
        vk3.f fVar = new vk3.f(text, mD5Value);
        bankRemitBankcardInputUI.L = fVar;
        bankRemitBankcardInputUI.doSceneProgress(fVar, true);
    }
}
