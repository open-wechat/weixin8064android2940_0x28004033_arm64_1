package com.tencent.mm.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class l0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ m0 f197230d;

    public l0(m0 m0Var) {
        this.f197230d = m0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f197230d.f197245d = true;
    }
}
