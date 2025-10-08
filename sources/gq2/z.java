package gq2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.fingerprint.ui.FingerPrintAuthUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f255452d;

    /* renamed from: e */
    public final /* synthetic */ int f255453e;

    /* renamed from: f */
    public final /* synthetic */ FingerPrintAuthUI f255454f;

    public z(FingerPrintAuthUI fingerPrintAuthUI, String str, int i16) {
        this.f255454f = fingerPrintAuthUI;
        this.f255452d = str;
        this.f255453e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        String string = this.f255452d;
        if (x8.K0(string)) {
            string = this.f255454f.getString(R.string.f_k);
        }
        FingerPrintAuthUI fingerPrintAuthUI = this.f255454f;
        tw4.e1.D(fingerPrintAuthUI, string, "", fingerPrintAuthUI.getString(R.string.kmf), false, new y(this));
    }
}
