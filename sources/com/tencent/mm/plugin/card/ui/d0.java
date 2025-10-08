package com.tencent.mm.plugin.card.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class d0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f89596d;

    public d0(b0 b0Var) {
        this.f89596d = b0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        s0 s0Var = this.f89596d.T;
        if (s0Var != null) {
            int i17 = CardDetailUI.T;
            ((q) s0Var).f89746a.x();
        }
    }
}
