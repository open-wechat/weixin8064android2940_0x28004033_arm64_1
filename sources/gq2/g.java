package gq2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.fingerprint.ui.FingerPrintAuthTransparentUI;

/* loaded from: classes10.dex */
public class g implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FingerPrintAuthTransparentUI f255387d;

    public g(FingerPrintAuthTransparentUI fingerPrintAuthTransparentUI) {
        this.f255387d = fingerPrintAuthTransparentUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        FingerPrintAuthTransparentUI fingerPrintAuthTransparentUI = this.f255387d;
        fingerPrintAuthTransparentUI.finish();
        com.tencent.mm.wallet_core.ui.r1.Y(fingerPrintAuthTransparentUI, "https://kf.qq.com/touch/sappfaq/210406zmIFbI210406FFnEnI.html", true);
    }
}
