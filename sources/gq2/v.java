package gq2;

import android.app.Dialog;
import com.tencent.mm.plugin.fingerprint.ui.FingerPrintAuthUI;

/* loaded from: classes10.dex */
public class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f255439d;

    /* renamed from: e */
    public final /* synthetic */ FingerPrintAuthUI f255440e;

    public v(FingerPrintAuthUI fingerPrintAuthUI, boolean z16) {
        this.f255440e = fingerPrintAuthUI;
        this.f255439d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f255439d;
        FingerPrintAuthUI fingerPrintAuthUI = this.f255440e;
        if (z16) {
            fingerPrintAuthUI.f128813f = com.tencent.mm.wallet_core.ui.b2.e(fingerPrintAuthUI, false, false, null);
            return;
        }
        Dialog dialog = fingerPrintAuthUI.f128813f;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        fingerPrintAuthUI.f128813f.dismiss();
        fingerPrintAuthUI.f128813f = null;
    }
}
