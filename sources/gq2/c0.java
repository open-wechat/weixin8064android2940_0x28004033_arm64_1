package gq2;

import android.content.DialogInterface;
import android.os.Bundle;
import com.tencent.mm.plugin.fingerprint.ui.FingerPrintAuthUI;

/* loaded from: classes10.dex */
public class c0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FingerPrintAuthUI f255371d;

    public c0(FingerPrintAuthUI fingerPrintAuthUI) {
        this.f255371d = fingerPrintAuthUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.wallet_core.a.c(this.f255371d, new Bundle(), -1);
    }
}
