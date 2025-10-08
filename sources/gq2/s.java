package gq2;

import com.tencent.mm.plugin.fingerprint.ui.FingerPrintAuthTransparentUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class s implements fq2.b {

    /* renamed from: d */
    public final /* synthetic */ FingerPrintAuthTransparentUI f255432d;

    public s(FingerPrintAuthTransparentUI fingerPrintAuthTransparentUI) {
        this.f255432d = fingerPrintAuthTransparentUI;
    }

    @Override // fq2.b
    public void e(int i16, String str) {
        FingerPrintAuthTransparentUI fingerPrintAuthTransparentUI = this.f255432d;
        fingerPrintAuthTransparentUI.R6(false);
        if (i16 != 0) {
            fingerPrintAuthTransparentUI.S6(-1, str);
            return;
        }
        m2.j("MicroMsg.FingerPrintAuthTransparentUI", "cert ready and do openFP", null);
        FingerPrintAuthTransparentUI.N6(fingerPrintAuthTransparentUI);
        fingerPrintAuthTransparentUI.Q6();
    }
}
