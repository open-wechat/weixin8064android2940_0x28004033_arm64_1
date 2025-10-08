package gq2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.fingerprint.ui.FingerPrintAuthTransparentUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class e implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FingerPrintAuthTransparentUI f255378d;

    public e(FingerPrintAuthTransparentUI fingerPrintAuthTransparentUI) {
        this.f255378d = fingerPrintAuthTransparentUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        m2.j("MicroMsg.FingerPrintAuthTransparentUI", "showSuccessAlert, finish ui!", null);
        this.f255378d.finish();
    }
}
