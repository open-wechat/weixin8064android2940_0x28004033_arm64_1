package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;

/* loaded from: classes7.dex */
public class i2 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191451a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f191452b;

    public i2(h2 h2Var, com.tencent.mm.storage.i8 i8Var, int i16) {
        this.f191451a = i8Var;
        this.f191452b = i16;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        com.tencent.mm.storage.i8 i8Var = this.f191451a;
        if (!com.tencent.mm.storage.d3.A4(i8Var.V0()) && this.f191452b == 5) {
            nf0.i.c(true, i8Var.P0(), i8Var.V0());
        }
    }
}
