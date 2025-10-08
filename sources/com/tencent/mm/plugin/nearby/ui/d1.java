package com.tencent.mm.plugin.nearby.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class d1 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ e1 f143306d;

    public d1(e1 e1Var) {
        this.f143306d = e1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f143306d.f143308d.f143291p);
    }
}
