package com.tencent.mm.plugin.finder.activity.uic;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class k0 implements pj0.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f96413a;

    public k0(c1 c1Var) {
        this.f96413a = c1Var;
    }

    @Override // pj0.p
    public void a(pj0.d task, pj0.u status) {
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        pj0.u uVar = pj0.u.f327775g;
        c1 c1Var = this.f96413a;
        if (status == uVar) {
            c1.C3(c1Var);
            return;
        }
        AppCompatActivity activity = c1Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((h1) d05.z.f207384a.a(activity).a(h1.class)).F3(c1Var.H);
        c1Var.E3(task);
    }
}
