package com.tencent.mm.ui.widget.picker;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class w implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ b0 f198933d;

    public w(b0 b0Var) {
        this.f198933d = b0Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        b0 b0Var = this.f198933d;
        b0Var.f198837d = null;
        z zVar = b0Var.f198850t;
        if (zVar != null) {
            zVar.onResult(false, null, null);
        }
        y yVar = b0Var.f198851u;
        if (yVar != null) {
            yVar.a(false, null, null, null);
        }
    }
}
