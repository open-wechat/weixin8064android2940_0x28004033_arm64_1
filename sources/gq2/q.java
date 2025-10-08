package gq2;

import android.content.DialogInterface;
import android.widget.CheckBox;
import com.tencent.mm.plugin.fingerprint.ui.FingerPrintAuthTransparentUI;

/* loaded from: classes10.dex */
public class q implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CheckBox f255426d;

    /* renamed from: e */
    public final /* synthetic */ FingerPrintAuthTransparentUI f255427e;

    public q(FingerPrintAuthTransparentUI fingerPrintAuthTransparentUI, CheckBox checkBox) {
        this.f255427e = fingerPrintAuthTransparentUI;
        this.f255426d = checkBox;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        FingerPrintAuthTransparentUI.M6(this.f255427e, this.f255426d.isChecked());
    }
}
