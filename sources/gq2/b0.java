package gq2;

import android.content.DialogInterface;
import android.os.Bundle;
import com.tencent.mm.plugin.fingerprint.ui.FingerPrintAuthUI;

/* loaded from: classes10.dex */
public class b0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f255366d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FingerPrintAuthUI f255367e;

    public b0(FingerPrintAuthUI fingerPrintAuthUI, int i16) {
        this.f255367e = fingerPrintAuthUI;
        this.f255366d = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.wallet_core.a.c(this.f255367e, new Bundle(), this.f255366d);
    }
}
