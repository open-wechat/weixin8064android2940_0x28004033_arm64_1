package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;

/* loaded from: classes2.dex */
public final class u3 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ c75.s0 f98974a;

    /* renamed from: b */
    public final /* synthetic */ sf2.y0 f98975b;

    /* renamed from: c */
    public final /* synthetic */ kotlin.jvm.internal.c0 f98976c;

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.f0 f98977d;

    public u3(c75.s0 s0Var, sf2.y0 y0Var, kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.f0 f0Var) {
        this.f98974a = s0Var;
        this.f98975b = y0Var;
        this.f98976c = c0Var;
        this.f98977d = f0Var;
    }

    @Override // s65.n0
    public long getExposedId(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return this.f98975b.getItemId();
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context = this.f98974a.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((fk2.f3) mVarC).gf(context, this.f98975b.f355659d.field_feedId, (8 & 4) != 0 ? false : false, (8 & 8) != 0 ? false : this.f98976c.f292771d, this.f98977d.f292775d, (8 & 32) != 0 ? false : false);
        }
    }
}
