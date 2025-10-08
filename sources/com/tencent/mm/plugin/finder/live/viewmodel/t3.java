package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import gl.dd;

/* loaded from: classes9.dex */
public final class t3 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d4 f110957a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ dd f110958b;

    public t3(d4 d4Var, dd ddVar) {
        this.f110957a = d4Var;
        this.f110958b = ddVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            this.f110957a.G3("1", this.f110958b);
        }
    }
}
