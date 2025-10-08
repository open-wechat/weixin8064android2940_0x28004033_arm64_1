package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;

/* loaded from: classes2.dex */
public final class u4 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98978a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ sf2.z0 f98979b;

    public u4(c75.s0 s0Var, sf2.z0 z0Var) {
        this.f98978a = s0Var;
        this.f98979b = z0Var;
    }

    @Override // s65.n0
    public long getExposedId(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return this.f98979b.E.field_id;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context = this.f98978a.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((fk2.f3) mVarC).gf(context, this.f98979b.E.getId(), (8 & 4) != 0 ? false : false, (8 & 8) != 0 ? false : false, 1, (8 & 32) != 0 ? false : false);
        }
    }
}
