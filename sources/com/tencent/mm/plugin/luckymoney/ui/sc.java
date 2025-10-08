package com.tencent.mm.plugin.luckymoney.ui;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class sc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vc f138802d;

    public sc(vc vcVar) {
        this.f138802d = vcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vc vcVar = this.f138802d;
        AppCompatActivity activity = vcVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((g23.c0) d05.z.f207384a.a(activity).a(g23.c0.class)).getClass();
        AppCompatActivity activity2 = vcVar.getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity2).a(g23.c0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ((g23.c0) c1VarA).D3(false);
    }
}
