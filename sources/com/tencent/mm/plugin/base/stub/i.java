package com.tencent.mm.plugin.base.stub;

import android.content.DialogInterface;
import nt0.w1;

/* loaded from: classes7.dex */
public class i implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k f88339d;

    public i(k kVar) {
        this.f88339d = kVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        vt2.b1 b1VarA = vt2.a1.a();
        k kVar = this.f88339d;
        if (b1VarA != null) {
            ((com.tencent.mm.plugin.game.h0) b1VarA).fa(kVar.f88347c, w1.c(), 2, kVar.f88346b);
        }
        kVar.f88348d.a(false);
    }
}
