package com.tencent.mm.plugin.finder.profile.widget;

import android.view.View;
import pp2.qa;

/* loaded from: classes3.dex */
public final class z2 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b4 f117963a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v2 f117964b;

    public z2(b4 b4Var, v2 v2Var) {
        this.f117963a = b4Var;
        this.f117964b = v2Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            qa qaVar = (qa) bv4.n0.c(qa.class);
            yc2.t2 t2Var = yc2.t2.f434547v;
            lf0.g gVar = new lf0.g();
            gVar.o("type", 1);
            gVar.h("noticeid", this.f117964b.f117910a.getString(4));
            ((yc2.h0) qaVar).mc(t2Var, gVar.toString(), "", this.f117963a.E);
        }
    }
}
