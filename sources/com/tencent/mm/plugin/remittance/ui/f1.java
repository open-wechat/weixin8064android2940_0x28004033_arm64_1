package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class f1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i1 f148390d;

    public f1(i1 i1Var) {
        this.f148390d = i1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.x3.i(new e1(this), 500L);
    }
}
