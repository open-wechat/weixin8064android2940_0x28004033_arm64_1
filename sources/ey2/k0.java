package ey2;

import android.view.View;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayGiveCardUI;
import com.tencent.mm.plugin.wallet_core.ui.c7;

/* loaded from: classes10.dex */
public class k0 implements c7 {

    /* renamed from: a */
    public final /* synthetic */ HoneyPayGiveCardUI f224551a;

    public k0(HoneyPayGiveCardUI honeyPayGiveCardUI) {
        this.f224551a = honeyPayGiveCardUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) {
        HoneyPayGiveCardUI honeyPayGiveCardUI = this.f224551a;
        honeyPayGiveCardUI.hideTenpayKB();
        honeyPayGiveCardUI.f133856q.setVisibility(8);
        honeyPayGiveCardUI.f133858s.setVisibility(0);
        honeyPayGiveCardUI.f133858s.requestFocus();
        honeyPayGiveCardUI.showVKB();
    }
}
