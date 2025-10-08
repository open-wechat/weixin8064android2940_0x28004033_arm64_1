package hp1;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.collect.ui.CollectCreateQRCodeNewUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class e0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ CollectCreateQRCodeNewUI f263910d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(CollectCreateQRCodeNewUI collectCreateQRCodeNewUI) {
        super(false);
        this.f263910d = collectCreateQRCodeNewUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        CollectCreateQRCodeNewUI collectCreateQRCodeNewUI = this.f263910d;
        double dF = x8.F(collectCreateQRCodeNewUI.f90960e.getText(), 0.0d);
        rg0.j1.i();
        int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CollectCreateQRCodeNewUI", "wallet region: %s", Integer.valueOf(iIntValue));
        if (!collectCreateQRCodeNewUI.f90960e.n()) {
            CollectCreateQRCodeNewUI.L6(collectCreateQRCodeNewUI, collectCreateQRCodeNewUI.getString(R.string.kfm));
            return;
        }
        if (dF < 0.01d) {
            CollectCreateQRCodeNewUI.L6(collectCreateQRCodeNewUI, collectCreateQRCodeNewUI.getString(R.string.hye));
        } else if (iIntValue == 8) {
            collectCreateQRCodeNewUI.doSceneForceProgress(new ep1.t1(Math.round(dF * 100.0d), 1, collectCreateQRCodeNewUI.f90963h, nt0.w1.n()));
        } else {
            collectCreateQRCodeNewUI.doSceneProgress(new ep1.z1(dF, "1", collectCreateQRCodeNewUI.f90963h));
        }
    }
}
