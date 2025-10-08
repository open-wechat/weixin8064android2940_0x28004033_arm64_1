package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class v0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a1 f110993d;

    public v0(a1 a1Var) {
        this.f110993d = a1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f110993d.f110460d, "dialog cancel", null);
        dialogInterface.dismiss();
    }
}
