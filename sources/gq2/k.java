package gq2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fingerprint.ui.FingerPrintAuthTransparentUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class k implements fq2.c {

    /* renamed from: a */
    public final /* synthetic */ FingerPrintAuthTransparentUI f255407a;

    public k(FingerPrintAuthTransparentUI fingerPrintAuthTransparentUI) {
        this.f255407a = fingerPrintAuthTransparentUI;
    }

    @Override // fq2.c
    public void a(int i16, int i17, int i18, int i19) throws Resources.NotFoundException {
        FingerPrintAuthTransparentUI fingerPrintAuthTransparentUI = this.f255407a;
        if (i16 == 0) {
            m2.j("MicroMsg.FingerPrintAuthTransparentUI", "identify success", null);
            fingerPrintAuthTransparentUI.f128803i = i17;
            fingerPrintAuthTransparentUI.T6();
            com.tencent.mm.ui.widget.dialog.h2 h2Var = fingerPrintAuthTransparentUI.f128800f;
            if (h2Var != null && h2Var.isShowing()) {
                fingerPrintAuthTransparentUI.f128800f.dismiss();
            }
            fingerPrintAuthTransparentUI.P6();
            return;
        }
        if (i16 == 2005) {
            String string = a3.f181960a.getString(R.string.jiz);
            i14.n.g(1000, -1000223, i16, "fingerprint error");
            int i26 = FingerPrintAuthTransparentUI.f128798t;
            fingerPrintAuthTransparentUI.S6(-1, string);
            return;
        }
        if (i16 != 2007) {
            if (i16 == 2009) {
                m2.j("MicroMsg.FingerPrintAuthTransparentUI", "hy: on error: %d", Integer.valueOf(i16));
                String string2 = a3.f181960a.getString(R.string.jiv);
                i14.n.g(1000, -1000223, i16, "fingerprint error");
                i14.n.a(3, 2);
                int i27 = FingerPrintAuthTransparentUI.f128798t;
                fingerPrintAuthTransparentUI.S6(-1, string2);
                return;
            }
            if (i16 != 10308) {
                if (i16 == 2001) {
                    m2.j("MicroMsg.FingerPrintAuthTransparentUI", "identify timeout", null);
                    return;
                }
                if (i16 != 2002) {
                    return;
                }
                m2.j("MicroMsg.FingerPrintAuthTransparentUI", "identify FingerPrintConst.RESULT_NO_MATCH", null);
                FingerPrintAuthTransparentUI.L6(fingerPrintAuthTransparentUI);
                fq2.a aVar = (fq2.a) rg0.j1.s(fq2.a.class);
                aVar.userCancel();
                if (!aVar.r9()) {
                    m2.e("MicroMsg.FingerPrintAuthTransparentUI", "no fingerprints enrolled, use settings to enroll fingerprints first", null);
                    return;
                } else {
                    if (aVar.f3(fingerPrintAuthTransparentUI.f128810s, 0, true) != 0) {
                        m2.e("MicroMsg.FingerPrintAuthTransparentUI", "startFingerprintAuth failed!", null);
                        return;
                    }
                    return;
                }
            }
        }
        m2.j("MicroMsg.FingerPrintAuthTransparentUI", "hy: on error: %d", Integer.valueOf(i16));
        String string3 = a3.f181960a.getString(R.string.jiv);
        if (i16 == 10308) {
            string3 = a3.f181960a.getString(R.string.jiw);
            i14.n.g(6, -1000223, -1, "too many trial");
        } else {
            i14.n.g(1000, -1000223, i16, "fingerprint error");
        }
        int i28 = FingerPrintAuthTransparentUI.f128798t;
        fingerPrintAuthTransparentUI.S6(-1, string3);
    }
}
