package gq2;

import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fingerprint.ui.FingerPrintAuthUI;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class w implements fq2.b {

    /* renamed from: d */
    public final /* synthetic */ FingerPrintAuthUI f255443d;

    public w(FingerPrintAuthUI fingerPrintAuthUI) {
        this.f255443d = fingerPrintAuthUI;
    }

    @Override // fq2.b
    public void e(int i16, String str) {
        FingerPrintAuthUI fingerPrintAuthUI = this.f255443d;
        if (i16 == 0) {
            fingerPrintAuthUI.f128817m.c(fingerPrintAuthUI, "0", 1);
            return;
        }
        if (i16 != -1) {
            if (i16 != -3) {
                int i17 = FingerPrintAuthUI.f128811p;
                fingerPrintAuthUI.L6(str, i16);
                return;
            } else {
                fingerPrintAuthUI.f128814g = false;
                if (x8.K0(str)) {
                    str = fingerPrintAuthUI.getString(R.string.f_k);
                }
                tw4.e1.B(fingerPrintAuthUI, str, "", fingerPrintAuthUI.getString(R.string.l14), fingerPrintAuthUI.getString(R.string.kmf), false, new a0(fingerPrintAuthUI, i16), new b0(fingerPrintAuthUI, i16));
                return;
            }
        }
        int i18 = FingerPrintAuthUI.f128811p;
        fingerPrintAuthUI.getClass();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (iCurrentTimeMillis - fingerPrintAuthUI.f128816i > 1) {
            fingerPrintAuthUI.f128816i = iCurrentTimeMillis;
            fingerPrintAuthUI.f128812e.setText(R.string.f_e);
            fingerPrintAuthUI.f128812e.setTextColor(fingerPrintAuthUI.getResources().getColor(R.color.a2y));
            fingerPrintAuthUI.f128812e.setVisibility(4);
            if (fingerPrintAuthUI.f128815h == null) {
                fingerPrintAuthUI.f128815h = AnimationUtils.loadAnimation(fingerPrintAuthUI.getContext(), R.anim.bk);
            }
            fingerPrintAuthUI.f128812e.startAnimation(fingerPrintAuthUI.f128815h);
            x3.i(new x(fingerPrintAuthUI), fingerPrintAuthUI.f128815h.getDuration());
        }
    }
}
