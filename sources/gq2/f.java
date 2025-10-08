package gq2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.fingerprint.ui.FingerPrintAuthTransparentUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class f implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FingerPrintAuthTransparentUI f255382d;

    public f(FingerPrintAuthTransparentUI fingerPrintAuthTransparentUI) {
        this.f255382d = fingerPrintAuthTransparentUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.FingerPrintAuthTransparentUI", "showErrorAlert, finish ui!", null);
        dialogInterface.dismiss();
        this.f255382d.finish();
    }
}
