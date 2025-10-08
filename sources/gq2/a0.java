package gq2;

import android.content.DialogInterface;
import android.os.Bundle;
import com.tencent.mm.plugin.fingerprint.ui.FingerPrintAuthUI;

/* loaded from: classes10.dex */
public class a0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f255360d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FingerPrintAuthUI f255361e;

    public a0(FingerPrintAuthUI fingerPrintAuthUI, int i16) {
        this.f255361e = fingerPrintAuthUI;
        this.f255360d = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Bundle bundle = new Bundle();
        int i17 = this.f255360d;
        FingerPrintAuthUI fingerPrintAuthUI = this.f255361e;
        com.tencent.mm.wallet_core.a.c(fingerPrintAuthUI, bundle, i17);
        com.tencent.mm.wallet_core.ui.r1.Y(fingerPrintAuthUI, "https://kf.qq.com/touch/sappfaq/210406zmIFbI210406FFnEnI.html", true);
    }
}
