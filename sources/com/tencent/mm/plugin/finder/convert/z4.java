package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import wq4.al2;

/* loaded from: classes2.dex */
public final class z4 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w5 f99369a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ al2 f99370b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ sf2.z0 f99371c;

    public z4(w5 w5Var, al2 al2Var, sf2.z0 z0Var) {
        this.f99369a = w5Var;
        this.f99370b = al2Var;
        this.f99371c = z0Var;
    }

    @Override // s65.n0
    public long getExposedId(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return this.f99371c.E.field_id;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            w5.n(this.f99369a, this.f99370b, this.f99371c.E, 1L);
        }
    }
}
