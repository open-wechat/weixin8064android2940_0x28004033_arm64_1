package gq2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.fingerprint.ui.FingerPrintEntranceUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class f0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FingerPrintEntranceUI f255383d;

    public f0(FingerPrintEntranceUI fingerPrintEntranceUI) {
        this.f255383d = fingerPrintEntranceUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.FingerPrintEntranceUI", "user click the button to open fingerprint pay", null);
        FingerPrintEntranceUI fingerPrintEntranceUI = this.f255383d;
        oq4.l.h(fingerPrintEntranceUI, "wallet", ".pwd.ui.WalletPasswordSettingUI");
        fingerPrintEntranceUI.finish();
    }
}
