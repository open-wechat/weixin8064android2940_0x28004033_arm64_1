package gq2;

import com.tencent.mm.plugin.fingerprint.ui.FingerPrintAuthUI;

/* loaded from: classes10.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FingerPrintAuthUI f255448d;

    public x(FingerPrintAuthUI fingerPrintAuthUI) {
        this.f255448d = fingerPrintAuthUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f255448d.f128812e.setVisibility(0);
    }
}
