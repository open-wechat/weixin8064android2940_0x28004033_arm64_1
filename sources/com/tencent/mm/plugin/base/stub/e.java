package com.tencent.mm.plugin.base.stub;

import android.content.DialogInterface;
import nt0.w1;

/* loaded from: classes7.dex */
public class e implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f f88311d;

    public e(f fVar) {
        this.f88311d = fVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        vt2.b1 b1VarA = vt2.a1.a();
        f fVar = this.f88311d;
        if (b1VarA != null) {
            ((com.tencent.mm.plugin.game.h0) b1VarA).fa(fVar.f88347c, w1.c(), 2, fVar.f88346b);
        }
        fVar.f88348d.a(false);
    }
}
