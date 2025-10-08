package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class n8 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f196238d;

    public n8(o8 o8Var, int i16) {
        this.f196238d = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = this.f196238d;
        if (i17 == 33) {
            ql3.f.INSTANCE.idkeyStat(462L, 15L, 1L, true);
        } else if (i17 == 97) {
            ql3.f.INSTANCE.idkeyStat(462L, 16L, 1L, true);
        } else {
            ql3.f.INSTANCE.idkeyStat(462L, 17L, 1L, true);
        }
        dialogInterface.dismiss();
    }
}
