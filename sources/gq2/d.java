package gq2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.fingerprint.ui.FingerPrintAuthTransparentUI;

/* loaded from: classes10.dex */
public class d implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ FingerPrintAuthTransparentUI f255374d;

    public d(FingerPrintAuthTransparentUI fingerPrintAuthTransparentUI) {
        this.f255374d = fingerPrintAuthTransparentUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        dialogInterface.dismiss();
        int i16 = FingerPrintAuthTransparentUI.f128798t;
        FingerPrintAuthTransparentUI fingerPrintAuthTransparentUI = this.f255374d;
        fingerPrintAuthTransparentUI.T6();
        fingerPrintAuthTransparentUI.finish();
    }
}
