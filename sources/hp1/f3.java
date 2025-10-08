package hp1;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeSettingUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes10.dex */
public class f3 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletCollectQrCodeSettingUI f263921d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(WalletCollectQrCodeSettingUI walletCollectQrCodeSettingUI) {
        super(false);
        this.f263921d = walletCollectQrCodeSettingUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        WalletCollectQrCodeSettingUI walletCollectQrCodeSettingUI = this.f263921d;
        double dF = x8.F(walletCollectQrCodeSettingUI.f91010e.getText(), 0.0d);
        rg0.j1.i();
        int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeSettingUI", "wallet region: %s", Integer.valueOf(iIntValue));
        if (!walletCollectQrCodeSettingUI.f91010e.n()) {
            WalletCollectQrCodeSettingUI.L6(walletCollectQrCodeSettingUI, walletCollectQrCodeSettingUI.getString(R.string.kfm));
            return;
        }
        if (dF < 0.01d) {
            WalletCollectQrCodeSettingUI.L6(walletCollectQrCodeSettingUI, walletCollectQrCodeSettingUI.getString(R.string.hye));
            return;
        }
        if (iIntValue == 8) {
            walletCollectQrCodeSettingUI.doSceneForceProgress(new ep1.t1(Math.round(dF * 100.0d), 1, walletCollectQrCodeSettingUI.f91013h, nt0.w1.n()));
            return;
        }
        int intExtra = walletCollectQrCodeSettingUI.getIntent().getIntExtra("key_type", 1);
        int iK0 = com.tencent.mm.wallet_core.ui.r1.k0(walletCollectQrCodeSettingUI.f91010e.getText(), "100");
        if (intExtra != 2) {
            ep1.i iVar = new ep1.i(iK0, "1", walletCollectQrCodeSettingUI.f91013h, false, "", 1);
            AppCompatActivity context = walletCollectQrCodeSettingUI.getContext();
            iVar.f200547m = true;
            iVar.f200549o = context;
            ma5.g gVarJ = iVar.j();
            gVarJ.m((MMActivity) walletCollectQrCodeSettingUI.getContext());
            gVarJ.s(new e3(this));
            return;
        }
        ep1.j jVar = new ep1.j(iK0, "1", walletCollectQrCodeSettingUI.f91013h, false, "", 1, walletCollectQrCodeSettingUI.getIntent().getLongExtra("ftf_fixed_current_shop_id", 0L));
        AppCompatActivity context2 = walletCollectQrCodeSettingUI.getContext();
        jVar.f200547m = true;
        jVar.f200549o = context2;
        ma5.g gVarJ2 = jVar.j();
        gVarJ2.m((MMActivity) walletCollectQrCodeSettingUI.getContext());
        gVarJ2.s(new d3(this));
    }
}
