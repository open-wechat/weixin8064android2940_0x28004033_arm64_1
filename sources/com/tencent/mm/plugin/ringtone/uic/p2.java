package com.tencent.mm.plugin.ringtone.uic;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class p2 implements k75.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a3 f149124a;

    public p2(a3 a3Var) {
        this.f149124a = a3Var;
    }

    @Override // k75.c
    public void a(boolean z16) {
        this.f149124a.B3(z16, false);
    }

    @Override // k75.c
    public boolean onLoadMore() {
        a3 a3Var = this.f149124a;
        a3Var.f149019r = true;
        AppCompatActivity activity = a3Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(g2.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ((g2) c1VarA).C3(false, null, false);
        return true;
    }
}
