package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes10.dex */
public final class l1 implements hq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t1 f164129a;

    public l1(t1 t1Var) {
        this.f164129a = t1Var;
    }

    @Override // hq.a
    public void onPageSelected(int i16) {
        t1 t1Var = this.f164129a;
        com.tencent.mm.sdk.platformtools.m2.j(t1Var.f164331h, "onPageSelected() called with: position = " + i16, null);
        t1Var.f(i16);
    }
}
