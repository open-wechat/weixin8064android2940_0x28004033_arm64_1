package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public final class f5 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ s5 f126307d;

    public f5(s5 s5Var) {
        this.f126307d = s5Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f126307d.E3();
    }
}
