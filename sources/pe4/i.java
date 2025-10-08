package pe4;

import android.content.DialogInterface;
import android.os.Bundle;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class i implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f326770d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f326771e;

    public i(u uVar, WalletBaseUI walletBaseUI) {
        this.f326771e = uVar;
        this.f326770d = walletBaseUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        u uVar = this.f326771e;
        Bankcard bankcard = (Bankcard) uVar.f200444c.getParcelable("key_bankcard");
        PayInfo payInfo = (PayInfo) uVar.f200444c.getParcelable("key_pay_info");
        if (bankcard != null && payInfo != null) {
            bankcard.G2 = payInfo.f181654m;
        }
        uVar.f200444c.putInt("key_err_code", TXLivePluginDef.ErrorCode.CODE_VALUEISNULL);
        Bundle bundle = uVar.f200444c;
        WalletBaseUI walletBaseUI = this.f326770d;
        uVar.o(walletBaseUI, 0, bundle);
        if (walletBaseUI.isTransparent()) {
            walletBaseUI.finish();
        }
    }
}
