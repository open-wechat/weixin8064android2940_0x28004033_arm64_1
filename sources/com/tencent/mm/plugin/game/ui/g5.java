package com.tencent.mm.plugin.game.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class g5 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i5 f132959d;

    public g5(i5 i5Var) {
        this.f132959d = i5Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().execSQL("GameRawMessage", "delete from GameRawMessage");
        i5 i5Var = this.f132959d;
        i5Var.f132983d.f132501m.o();
        i5Var.f132983d.f132501m.notifyDataSetChanged();
    }
}
