package gq2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fingerprint.ui.FingerPrintAuthTransparentUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class l implements fq2.b {

    /* renamed from: d */
    public final /* synthetic */ FingerPrintAuthTransparentUI f255409d;

    public l(FingerPrintAuthTransparentUI fingerPrintAuthTransparentUI) {
        this.f255409d = fingerPrintAuthTransparentUI;
    }

    @Override // fq2.b
    public void e(int i16, String str) throws Resources.NotFoundException {
        FingerPrintAuthTransparentUI fingerPrintAuthTransparentUI = this.f255409d;
        if (i16 == 0) {
            int i17 = FingerPrintAuthTransparentUI.f128798t;
            fingerPrintAuthTransparentUI.P6();
            return;
        }
        if (i16 == -1) {
            FingerPrintAuthTransparentUI.L6(fingerPrintAuthTransparentUI);
            return;
        }
        if (i16 != -3) {
            int i18 = FingerPrintAuthTransparentUI.f128798t;
            fingerPrintAuthTransparentUI.S6(R.string.f_k, str);
            return;
        }
        int i19 = FingerPrintAuthTransparentUI.f128798t;
        fingerPrintAuthTransparentUI.getClass();
        if (x8.K0(str)) {
            str = fingerPrintAuthTransparentUI.getString(R.string.f_k);
        }
        tw4.e1.B(fingerPrintAuthTransparentUI, str, "", fingerPrintAuthTransparentUI.getString(R.string.l14), fingerPrintAuthTransparentUI.getString(R.string.kmf), false, new g(fingerPrintAuthTransparentUI), new h(fingerPrintAuthTransparentUI));
    }
}
