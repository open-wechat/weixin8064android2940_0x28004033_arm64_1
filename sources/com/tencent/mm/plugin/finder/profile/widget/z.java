package com.tencent.mm.plugin.finder.profile.widget;

import android.view.View;

/* loaded from: classes2.dex */
public final class z extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ d0 f117951a;

    /* renamed from: b */
    public final /* synthetic */ String f117952b;

    /* renamed from: c */
    public final /* synthetic */ kotlin.jvm.internal.h0 f117953c;

    public z(d0 d0Var, String str, kotlin.jvm.internal.h0 h0Var) {
        this.f117951a = d0Var;
        this.f117952b = str;
        this.f117953c = h0Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            d0.a(this.f117951a, 0, this.f117952b, (String) this.f117953c.f292782d);
        }
    }
}
