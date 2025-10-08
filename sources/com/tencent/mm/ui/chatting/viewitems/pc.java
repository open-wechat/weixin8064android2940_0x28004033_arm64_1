package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import wq4.al2;

/* loaded from: classes4.dex */
public class pc extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ nx4.c f192058a;

    /* renamed from: b */
    public final /* synthetic */ pp2.o f192059b;

    public pc(qc qcVar, nx4.c cVar, pp2.o oVar) {
        this.f192058a = cVar;
        this.f192059b = oVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        if (z16) {
            pp2.y9 y9Var = (pp2.y9) bv4.n0.c(pp2.y9.class);
            al2 al2VarAa = ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).aa(this.f192058a.g());
            pp2.o oVar = this.f192059b;
            ((wi2.o) y9Var).fa(ah0.v.Y(oVar.f329520b.getString(0)), oVar.f329520b.getString(7), 4, al2VarAa, null, true, oVar.f329520b.getString(1));
        }
    }
}
