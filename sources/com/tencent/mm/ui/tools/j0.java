package com.tencent.mm.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class j0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ k0 f197175d;

    public j0(k0 k0Var) {
        this.f197175d = k0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f197175d.f197198d = true;
    }
}
