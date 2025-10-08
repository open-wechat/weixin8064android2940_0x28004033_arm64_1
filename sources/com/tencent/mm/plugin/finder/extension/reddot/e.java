package com.tencent.mm.plugin.finder.extension.reddot;

import android.view.View;

/* loaded from: classes9.dex */
public final class e extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f99662a;

    public e(f fVar) {
        this.f99662a = fVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        f fVar;
        j9 j9Var;
        kotlin.jvm.internal.o.g(view, "view");
        if (!z16 || (j9Var = (fVar = this.f99662a).f99684c) == null) {
            return;
        }
        fVar.b(1, j9Var != null ? j9Var.f99559c : null, j9Var != null ? j9Var.f99558b : null);
    }
}
