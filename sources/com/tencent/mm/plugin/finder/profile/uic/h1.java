package com.tencent.mm.plugin.finder.profile.uic;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f116831d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(AppCompatActivity appCompatActivity) {
        super(0);
        this.f116831d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity activity = this.f116831d;
        kotlin.jvm.internal.o.g(activity, "activity");
        g4 g4Var = (g4) d05.z.f207384a.a(activity).e(g4.class);
        if (g4Var != null) {
            return g4Var.M3();
        }
        return null;
    }
}
