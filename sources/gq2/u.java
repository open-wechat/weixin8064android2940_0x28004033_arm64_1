package gq2;

import com.tencent.mm.plugin.fingerprint.ui.FingerPrintAuthUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes10.dex */
public class u implements fq2.b {

    /* renamed from: d */
    public final /* synthetic */ FingerPrintAuthUI f255436d;

    public u(FingerPrintAuthUI fingerPrintAuthUI) {
        this.f255436d = fingerPrintAuthUI;
    }

    @Override // fq2.b
    public void e(int i16, String str) {
        FingerPrintAuthUI fingerPrintAuthUI = this.f255436d;
        fingerPrintAuthUI.getClass();
        x3.h(new v(fingerPrintAuthUI, false));
        if (i16 != 0) {
            fingerPrintAuthUI.L6(str, i16);
            return;
        }
        fingerPrintAuthUI.f128814g = true;
        m2.j("MicroMsg.FingerPrintAuthUI", "hy: is screen on: %b", Boolean.valueOf(!fingerPrintAuthUI.f128819o));
        if (true ^ fingerPrintAuthUI.f128819o) {
            m2.j("MicroMsg.FingerPrintAuthUI", "request Identify2", null);
            fingerPrintAuthUI.f128817m.a(fingerPrintAuthUI.getContext(), new w(fingerPrintAuthUI));
        }
    }
}
