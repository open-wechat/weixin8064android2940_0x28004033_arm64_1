package hp1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeSettingUI;

/* loaded from: classes10.dex */
public class v2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletCollectQrCodeSettingUI f264110d;

    public v2(WalletCollectQrCodeSettingUI walletCollectQrCodeSettingUI) {
        this.f264110d = walletCollectQrCodeSettingUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.x3.i(new u2(this), 200L);
    }
}
