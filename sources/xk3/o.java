package xk3;

import android.app.Dialog;
import com.tencent.mm.plugin.remittance.bankcard.model.BankcardElemParcel;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.kq4;

/* loaded from: classes10.dex */
public class o implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vk3.i f424498a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankRemitBankcardInputUI f424499b;

    public o(BankRemitBankcardInputUI bankRemitBankcardInputUI, vk3.i iVar) {
        this.f424499b = bankRemitBankcardInputUI;
        this.f424498a = iVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        BankRemitBankcardInputUI bankRemitBankcardInputUI = this.f424499b;
        Dialog dialog = bankRemitBankcardInputUI.E;
        if (dialog != null && dialog.isShowing()) {
            bankRemitBankcardInputUI.E.dismiss();
        }
        bankRemitBankcardInputUI.S = true;
        bankRemitBankcardInputUI.T = false;
        vk3.i iVar = this.f424498a;
        kq4 kq4Var = iVar.f383957s;
        bankRemitBankcardInputUI.D = kq4Var.f403361m;
        String str2 = kq4Var.f403362n;
        bankRemitBankcardInputUI.f147185v = str2;
        m2.j("MicroMsg.BankRemitBankcardInputUI", "set uniqueId:%s", str2);
        kq4 kq4Var2 = iVar.f383957s;
        bankRemitBankcardInputUI.f147186w = kq4Var2.f403363o;
        bankRemitBankcardInputUI.f147187x = kq4Var2.f403364p;
        bankRemitBankcardInputUI.f147179p.setBannerData(kq4Var2.f403365q);
        if (!BankRemitBankcardInputUI.O6(bankRemitBankcardInputUI)) {
            bankRemitBankcardInputUI.V6();
            return;
        }
        if (bankRemitBankcardInputUI.U) {
            if (bankRemitBankcardInputUI.f147171J) {
                m2.j("MicroMsg.BankRemitBankcardInputUI", "NetSceneBankRemitOperation: from record goto next direct", null);
                BankRemitBankcardInputUI.P6(bankRemitBankcardInputUI);
            } else {
                BankcardElemParcel bankcardElemParcel = bankRemitBankcardInputUI.G;
                String str3 = bankcardElemParcel.f147149e;
                m2.j("MicroMsg.BankRemitBankcardInputUI", "doCheckBankBind()", null);
                String str4 = bankRemitBankcardInputUI.V;
                String str5 = bankRemitBankcardInputUI.W;
                String str6 = bankcardElemParcel.f147148d;
                m2.j("MicroMsg.BankRemitBankcardInputUI", "do check bank bind: %s %s", str3, str6);
                bankRemitBankcardInputUI.doSceneProgress(new vk3.d(str4, str5, str3, str6));
            }
            bankRemitBankcardInputUI.U = false;
        }
    }
}
