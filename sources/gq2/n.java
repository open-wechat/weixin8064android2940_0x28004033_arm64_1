package gq2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.fingerprint.ui.FingerPrintAuthTransparentUI;

/* loaded from: classes10.dex */
public class n implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FingerPrintAuthTransparentUI f255415d;

    public n(FingerPrintAuthTransparentUI fingerPrintAuthTransparentUI) {
        this.f255415d = fingerPrintAuthTransparentUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = FingerPrintAuthTransparentUI.f128798t;
        this.f255415d.O6();
    }
}
