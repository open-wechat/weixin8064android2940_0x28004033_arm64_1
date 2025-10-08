package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.res.Resources;
import android.os.Message;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class u1 implements com.tencent.mm.sdk.platformtools.n3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletPasswordSettingUI f169069d;

    public u1(WalletPasswordSettingUI walletPasswordSettingUI) {
        this.f169069d = walletPasswordSettingUI;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Resources.NotFoundException {
        int i16 = message.what;
        int i17 = R.string.f46478x1;
        WalletPasswordSettingUI walletPasswordSettingUI = this.f169069d;
        if (i16 == 1) {
            int i18 = WalletPasswordSettingUI.H;
            tw4.e1.J(walletPasswordSettingUI, false, walletPasswordSettingUI.getResources().getString(R.string.f_g), "", walletPasswordSettingUI.getResources().getString(R.string.f46478x1), walletPasswordSettingUI.getResources().getString(R.string.f46319sg), new j1(walletPasswordSettingUI), new k1(walletPasswordSettingUI));
        } else if (i16 == 2) {
            int i19 = WalletPasswordSettingUI.H;
            walletPasswordSettingUI.T6(false);
            fq2.a aVar = (fq2.a) rg0.j1.s(fq2.a.class);
            String string = walletPasswordSettingUI.getResources().getString(R.string.kut);
            Resources resources = walletPasswordSettingUI.getResources();
            if (aVar.v9()) {
                i17 = R.string.kus;
            }
            tw4.e1.B(walletPasswordSettingUI, string, "", resources.getString(i17), walletPasswordSettingUI.getString(R.string.f46319sg), true, new l1(walletPasswordSettingUI, aVar), new m1(walletPasswordSettingUI));
        } else if (i16 == 3) {
            int i26 = WalletPasswordSettingUI.H;
            walletPasswordSettingUI.T6(false);
            tw4.e1.x(walletPasswordSettingUI, walletPasswordSettingUI.getResources().getString(R.string.kur), "", walletPasswordSettingUI.getString(R.string.kuq), new n1(walletPasswordSettingUI));
        }
        return false;
    }
}
