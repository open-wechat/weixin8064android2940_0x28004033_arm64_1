package gq2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.fingerprint.ui.FingerPrintAuthTransparentUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class i implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FingerPrintAuthTransparentUI f255396d;

    public i(FingerPrintAuthTransparentUI fingerPrintAuthTransparentUI) {
        this.f255396d = fingerPrintAuthTransparentUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.FingerPrintAuthTransparentUI", "try fingerprint auth again!", null);
        FingerPrintAuthTransparentUI fingerPrintAuthTransparentUI = this.f255396d;
        FingerPrintAuthTransparentUI.N6(fingerPrintAuthTransparentUI);
        fingerPrintAuthTransparentUI.Q6();
        dialogInterface.dismiss();
    }
}
