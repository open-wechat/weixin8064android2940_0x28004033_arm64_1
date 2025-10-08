package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;

/* loaded from: classes.dex */
public final class j5 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s5 f110710a;

    public j5(s5 s5Var) {
        this.f110710a = s5Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            s5.N3(this.f110710a, 1);
        }
    }
}
