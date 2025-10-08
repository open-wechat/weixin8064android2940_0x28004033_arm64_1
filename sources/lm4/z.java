package lm4;

import android.widget.CompoundButton;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditOpenUI;

/* loaded from: classes10.dex */
public class z implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ WalletWXCreditOpenUI f298795a;

    public z(WalletWXCreditOpenUI walletWXCreditOpenUI) {
        this.f298795a = walletWXCreditOpenUI;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        this.f298795a.f178338e.setEnabled(z16);
    }
}
