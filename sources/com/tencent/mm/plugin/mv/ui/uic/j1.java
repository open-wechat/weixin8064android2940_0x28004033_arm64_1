package com.tencent.mm.plugin.mv.ui.uic;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes13.dex */
public final class j1 implements com.tencent.mm.plugin.mv.ui.view.z2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s1 f142399a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f142400b;

    public j1(s1 s1Var, AppCompatActivity appCompatActivity) {
        this.f142399a = s1Var;
        this.f142400b = appCompatActivity;
    }

    public void a(boolean z16) {
        AppCompatActivity activity = this.f142400b;
        if (z16) {
            kotlin.jvm.internal.o.g(activity, "activity");
            ((n0) d05.z.f207384a.a(activity).a(n0.class)).E = 2;
        } else {
            kotlin.jvm.internal.o.g(activity, "activity");
            ((n0) d05.z.f207384a.a(activity).a(n0.class)).E = 1;
        }
    }
}
