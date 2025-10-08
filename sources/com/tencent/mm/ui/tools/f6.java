package com.tencent.mm.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class f6 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelsimple.v0 f197119d;

    public f6(g6 g6Var, com.tencent.mm.modelsimple.v0 v0Var) {
        this.f197119d = v0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        nt0.n8.e().d(this.f197119d);
    }
}
