package com.tencent.mm.plugin.remittance.mobile.ui;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class g implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ BankMobileRemittanceChooseUI f147359d;

    public g(BankMobileRemittanceChooseUI bankMobileRemittanceChooseUI) {
        this.f147359d = bankMobileRemittanceChooseUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        BankMobileRemittanceChooseUI bankMobileRemittanceChooseUI = this.f147359d;
        Dialog dialog = bankMobileRemittanceChooseUI.f147252h;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        bankMobileRemittanceChooseUI.f147252h.dismiss();
    }
}
