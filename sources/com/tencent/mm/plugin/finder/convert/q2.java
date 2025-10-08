package com.tencent.mm.plugin.finder.convert;

import android.view.View;

/* loaded from: classes2.dex */
public final class q2 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ f4 f98612a;

    /* renamed from: b */
    public final /* synthetic */ long f98613b;

    public q2(f4 f4Var, long j16) {
        this.f98612a = f4Var;
        this.f98613b = j16;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            this.f98612a.f97744e.g().e(this.f98613b);
        }
    }
}
