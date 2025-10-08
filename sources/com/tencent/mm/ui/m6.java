package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class m6 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f7 f195948d;

    public m6(f7 f7Var) {
        this.f195948d = f7Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.x3.h(new l6(this, dialogInterface));
    }
}
