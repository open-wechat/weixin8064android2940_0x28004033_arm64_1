package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;

/* loaded from: classes3.dex */
public final class sd extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vf f108252a;

    public sd(vf vfVar) {
        this.f108252a = vfVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        boolean zIsShown = this.f108252a.B1().isShown();
        if (zIsShown && !this.f108252a.Q) {
            this.f108252a.B1().post(new rd(this.f108252a));
        }
        this.f108252a.Q = zIsShown;
    }
}
