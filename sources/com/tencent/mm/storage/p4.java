package com.tencent.mm.storage;

/* loaded from: classes10.dex */
public class p4 implements ht4.o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f183676d;

    public p4(r4 r4Var) {
        this.f183676d = r4Var;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        if (str == null || !rg0.j1.a()) {
            return;
        }
        r4 r4Var = this.f183676d;
        r4Var.f183753r.l(true);
        r4Var.f183753r.n(true);
        r4Var.f183753r.m(true);
    }
}
