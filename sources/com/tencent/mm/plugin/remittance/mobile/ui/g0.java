package com.tencent.mm.plugin.remittance.mobile.ui;

import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class g0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WeakReference f147360d;

    /* renamed from: e */
    public final /* synthetic */ MobileRemitNumberInputUI f147361e;

    public g0(MobileRemitNumberInputUI mobileRemitNumberInputUI, WeakReference weakReference) {
        this.f147361e = mobileRemitNumberInputUI;
        this.f147360d = weakReference;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletFormView walletFormView = (WalletFormView) this.f147360d.get();
        if (walletFormView != null) {
            walletFormView.getContentEt().requestFocus();
            this.f147361e.showVKB();
        }
    }
}
