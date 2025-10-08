package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;

/* loaded from: classes7.dex */
public final class b7 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.storage.i8 f190630a;

    /* renamed from: b */
    public final /* synthetic */ c7 f190631b;

    /* renamed from: c */
    public final /* synthetic */ nx4.c f190632c;

    public b7(com.tencent.mm.storage.i8 i8Var, c7 c7Var, nx4.c cVar) {
        this.f190630a = i8Var;
        this.f190631b = c7Var;
        this.f190632c = cVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            d7 d7Var = d7.f190786a;
            c7 c7Var = this.f190631b;
            nx4.c cVar = this.f190632c;
            com.tencent.mm.storage.i8 i8Var = this.f190630a;
            String strW = c7Var.w(cVar, i8Var);
            kotlin.jvm.internal.o.f(strW, "getUserName(...)");
            d7Var.e(i8Var, strW);
        }
    }
}
