package gq2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.fingerprint.ui.FingerPrintEntranceUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class d0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FingerPrintEntranceUI f255375d;

    public d0(FingerPrintEntranceUI fingerPrintEntranceUI) {
        this.f255375d = fingerPrintEntranceUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.FingerPrintEntranceUI", "user click the button to set system fingerprint", null);
        int i17 = FingerPrintEntranceUI.f128820e;
        FingerPrintEntranceUI fingerPrintEntranceUI = this.f255375d;
        fingerPrintEntranceUI.getClass();
        ((fq2.a) rg0.j1.s(fq2.a.class)).v6(fingerPrintEntranceUI);
        fingerPrintEntranceUI.finish();
    }
}
