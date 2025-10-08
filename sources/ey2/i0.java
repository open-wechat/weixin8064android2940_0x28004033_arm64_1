package ey2;

import com.tencent.mm.plugin.honey_pay.ui.HoneyPayGiveCardUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class i0 implements com.tencent.mm.wallet_core.ui.m {

    /* renamed from: a */
    public final /* synthetic */ HoneyPayGiveCardUI f224544a;

    public i0(HoneyPayGiveCardUI honeyPayGiveCardUI) {
        this.f224544a = honeyPayGiveCardUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.m
    public void onVisibleStateChange(boolean z16) {
        HoneyPayGiveCardUI honeyPayGiveCardUI = this.f224544a;
        if (z16) {
            honeyPayGiveCardUI.scrollToFormEditPosAfterShowTenPay(honeyPayGiveCardUI.f133849g, honeyPayGiveCardUI.f133854o, 10);
            return;
        }
        honeyPayGiveCardUI.f133849g.scrollTo(0, 0);
        honeyPayGiveCardUI.f133850h.e();
        if (x8.K0(honeyPayGiveCardUI.f133850h.getText())) {
            honeyPayGiveCardUI.f133850h.setVisibility(8);
            honeyPayGiveCardUI.f133855p.setVisibility(0);
            honeyPayGiveCardUI.N6(false);
            honeyPayGiveCardUI.O6(false);
        }
    }
}
