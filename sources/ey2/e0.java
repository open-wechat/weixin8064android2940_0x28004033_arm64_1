package ey2;

import android.view.View;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayGiveCardUI;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public class e0 extends z1 {

    /* renamed from: d */
    public final /* synthetic */ HoneyPayGiveCardUI f224529d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(HoneyPayGiveCardUI honeyPayGiveCardUI) {
        super(false);
        this.f224529d = honeyPayGiveCardUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        HoneyPayGiveCardUI honeyPayGiveCardUI = this.f224529d;
        honeyPayGiveCardUI.f133855p.setVisibility(8);
        honeyPayGiveCardUI.f133850h.setVisibility(0);
        honeyPayGiveCardUI.f133850h.q(honeyPayGiveCardUI);
    }
}
