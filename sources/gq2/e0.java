package gq2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.fingerprint.ui.FingerPrintEntranceUI;

/* loaded from: classes10.dex */
public class e0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FingerPrintEntranceUI f255379d;

    public e0(FingerPrintEntranceUI fingerPrintEntranceUI) {
        this.f255379d = fingerPrintEntranceUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f255379d.finish();
    }
}
