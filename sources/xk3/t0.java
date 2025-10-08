package xk3;

import android.widget.RelativeLayout;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitMoneyInputUI;

/* loaded from: classes10.dex */
public class t0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BankRemitMoneyInputUI f424523d;

    public t0(BankRemitMoneyInputUI bankRemitMoneyInputUI) {
        this.f424523d = bankRemitMoneyInputUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        BankRemitMoneyInputUI bankRemitMoneyInputUI = this.f424523d;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) bankRemitMoneyInputUI.f147220v.getLayoutParams();
        if (bankRemitMoneyInputUI.f147223y.isShown()) {
            layoutParams.width = bankRemitMoneyInputUI.f147223y.getRight() + is4.a.b(bankRemitMoneyInputUI.getContext(), 8);
        } else {
            layoutParams.width = bankRemitMoneyInputUI.f147221w.getRight() + is4.a.b(bankRemitMoneyInputUI.getContext(), 8);
        }
        layoutParams.height = is4.a.b(bankRemitMoneyInputUI.getContext(), 36);
        bankRemitMoneyInputUI.f147220v.setLayoutParams(layoutParams);
        if (bankRemitMoneyInputUI.f147223y.isShown()) {
            bankRemitMoneyInputUI.f147221w.setMaxWidth((((bankRemitMoneyInputUI.f147219u.getWidth() - is4.a.b(bankRemitMoneyInputUI.getContext(), 20)) - is4.a.b(bankRemitMoneyInputUI.getContext(), 8)) - is4.a.b(bankRemitMoneyInputUI.getContext(), 12)) - is4.a.b(bankRemitMoneyInputUI.getContext(), 16));
        } else {
            bankRemitMoneyInputUI.f147221w.setMaxWidth(((bankRemitMoneyInputUI.f147219u.getWidth() - is4.a.b(bankRemitMoneyInputUI.getContext(), 20)) - is4.a.b(bankRemitMoneyInputUI.getContext(), 8)) - is4.a.b(bankRemitMoneyInputUI.getContext(), 12));
        }
    }
}
