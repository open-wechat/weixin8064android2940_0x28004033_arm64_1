package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;

/* loaded from: classes7.dex */
public final class r3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ t3 f192221d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f192222e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192223f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(t3 t3Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        super(1);
        this.f192221d = t3Var;
        this.f192222e = cVar;
        this.f192223f = i8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        k3 holder = (k3) obj;
        kotlin.jvm.internal.o.g(holder, "holder");
        View view = holder.clickArea;
        t3 t3Var = this.f192221d;
        nx4.c cVar = this.f192222e;
        view.setOnClickListener(t3Var.s(cVar));
        holder.clickArea.setOnLongClickListener(t3Var.q(cVar));
        View view2 = holder.clickArea;
        hx4.w wVar = (hx4.w) cVar.f315255c.a(hx4.w.class);
        view2.setOnTouchListener(wVar != null ? ((com.tencent.mm.ui.chatting.adapter.k) wVar).f186784s1 : null);
        holder.clickArea.setTag(new gt(this.f192223f, cVar.B(), holder, null));
        return oh5.f0.f319900a;
    }
}
