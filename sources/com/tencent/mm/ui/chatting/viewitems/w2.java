package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;

/* loaded from: classes7.dex */
public class w2 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192931a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f192932b;

    public w2(t2 t2Var, com.tencent.mm.storage.i8 i8Var, int i16) {
        this.f192931a = i8Var;
        this.f192932b = i16;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        com.tencent.mm.storage.i8 i8Var = this.f192931a;
        if (!com.tencent.mm.storage.d3.A4(i8Var.V0()) && this.f192932b == 5) {
            nf0.i.c(false, i8Var.P0(), i8Var.V0());
        }
    }
}
