package xg4;

import android.content.DialogInterface;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.plugin.walletlock.fingerprint.ui.FingerprintWalletLockUI;

/* loaded from: classes10.dex */
public class l implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FingerprintWalletLockUI f423582d;

    public l(FingerprintWalletLockUI fingerprintWalletLockUI) {
        this.f423582d = fingerprintWalletLockUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = FingerprintWalletLockUI.D;
        FingerprintWalletLockUI fingerprintWalletLockUI = this.f423582d;
        fingerprintWalletLockUI.getClass();
        Intent intent = new Intent();
        intent.putExtra("key_wallet_lock_setting_scene", 1);
        ((sg4.i) ((tg4.k) n0.c(tg4.k.class))).aa().a(fingerprintWalletLockUI, intent, 3);
    }
}
