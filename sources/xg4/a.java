package xg4;

import android.content.DialogInterface;
import bv4.n0;
import com.tencent.mm.plugin.walletlock.fingerprint.ui.FingerprintWalletLockUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class a implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FingerprintWalletLockUI f423572d;

    public a(FingerprintWalletLockUI fingerprintWalletLockUI) {
        this.f423572d = fingerprintWalletLockUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.FingerprintWalletLockUI", "user click close wallet lock", null);
        ((sg4.i) ((tg4.k) n0.c(tg4.k.class))).aa().d(this.f423572d, 5);
    }
}
