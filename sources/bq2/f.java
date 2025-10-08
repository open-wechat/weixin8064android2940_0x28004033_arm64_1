package bq2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.fingerprint.faceid.auth.WalletFaceIdAuthUI;

/* loaded from: classes10.dex */
public class f implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletFaceIdAuthUI f17380d;

    public f(WalletFaceIdAuthUI walletFaceIdAuthUI) {
        this.f17380d = walletFaceIdAuthUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f17380d.f128786f.g();
    }
}
