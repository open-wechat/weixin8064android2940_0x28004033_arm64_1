package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;

/* loaded from: classes7.dex */
public final class z6 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.storage.i8 f193176a;

    /* renamed from: b */
    public final /* synthetic */ a7 f193177b;

    /* renamed from: c */
    public final /* synthetic */ nx4.c f193178c;

    public z6(com.tencent.mm.storage.i8 i8Var, a7 a7Var, nx4.c cVar) {
        this.f193176a = i8Var;
        this.f193177b = a7Var;
        this.f193178c = cVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            d7 d7Var = d7.f190786a;
            a7 a7Var = this.f193177b;
            nx4.c cVar = this.f193178c;
            com.tencent.mm.storage.i8 i8Var = this.f193176a;
            String strW = a7Var.w(cVar, i8Var);
            kotlin.jvm.internal.o.f(strW, "getUserName(...)");
            d7Var.e(i8Var, strW);
        }
    }
}
