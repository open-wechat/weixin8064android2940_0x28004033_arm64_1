package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;

/* loaded from: classes7.dex */
public final class n3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ p3 f191850d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f191851e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191852f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(p3 p3Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        super(1);
        this.f191850d = p3Var;
        this.f191851e = cVar;
        this.f191852f = i8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        k3 holder = (k3) obj;
        kotlin.jvm.internal.o.g(holder, "holder");
        View view = holder.clickArea;
        p3 p3Var = this.f191850d;
        nx4.c cVar = this.f191851e;
        view.setOnClickListener(p3Var.s(cVar));
        holder.clickArea.setOnLongClickListener(p3Var.q(cVar));
        View view2 = holder.clickArea;
        hx4.w wVar = (hx4.w) cVar.f315255c.a(hx4.w.class);
        view2.setOnTouchListener(wVar != null ? ((com.tencent.mm.ui.chatting.adapter.k) wVar).f186784s1 : null);
        holder.clickArea.setTag(new gt(this.f191852f, cVar.B(), holder, null));
        return oh5.f0.f319900a;
    }
}
