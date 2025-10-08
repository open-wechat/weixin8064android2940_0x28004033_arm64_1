package com.tencent.mm.plugin.mv.ui.uic;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class c1 implements d74.u {

    /* renamed from: a */
    public final /* synthetic */ e1 f142256a;

    /* renamed from: b */
    public final /* synthetic */ AppCompatActivity f142257b;

    public c1(e1 e1Var, AppCompatActivity appCompatActivity) {
        this.f142256a = e1Var;
        this.f142257b = appCompatActivity;
    }

    @Override // d74.u
    public void a(int i16, r64.a targetMedia) {
        kotlin.jvm.internal.o.g(targetMedia, "targetMedia");
        ah0.v.V(new b1(this.f142256a, targetMedia, this, this.f142257b));
    }
}
