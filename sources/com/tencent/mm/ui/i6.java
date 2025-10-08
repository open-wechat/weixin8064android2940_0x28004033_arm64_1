package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class i6 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f7 f195736d;

    public i6(f7 f7Var) {
        this.f195736d = f7Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.x3.h(new h6(this, dialogInterface));
    }
}
