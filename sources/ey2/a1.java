package ey2;

import android.view.View;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayModifyQuotaUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public class a1 extends z1 {

    /* renamed from: d */
    public final /* synthetic */ HoneyPayModifyQuotaUI f224516d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(HoneyPayModifyQuotaUI honeyPayModifyQuotaUI) {
        super(false);
        this.f224516d = honeyPayModifyQuotaUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        HoneyPayModifyQuotaUI honeyPayModifyQuotaUI = this.f224516d;
        if (HoneyPayModifyQuotaUI.M6(honeyPayModifyQuotaUI)) {
            long jL0 = com.tencent.mm.wallet_core.ui.r1.l0(honeyPayModifyQuotaUI.f133880g.getText(), "100");
            m2.j(honeyPayModifyQuotaUI.f133794e, "modify credit line token sign", null);
            honeyPayModifyQuotaUI.showSafeProgress();
            ay2.g gVar = new ay2.g(honeyPayModifyQuotaUI.f133887q, jL0, honeyPayModifyQuotaUI.f133888r);
            gVar.N(honeyPayModifyQuotaUI);
            honeyPayModifyQuotaUI.doSceneProgress(gVar, true);
            honeyPayModifyQuotaUI.hideTenpayKB();
        }
    }
}
