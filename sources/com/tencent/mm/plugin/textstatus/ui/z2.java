package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes10.dex */
public final class z2 implements s44.m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e3 f164477a;

    public z2(e3 e3Var) {
        this.f164477a = e3Var;
    }

    @Override // s44.m0
    public void a(int i16, Object obj) {
        y45.r rVar;
        e3 e3Var = this.f164477a;
        if (i16 == 2) {
            s44.m0 m0Var = e3Var.f163944u1;
            if (m0Var != null) {
                m0Var.a(2, obj);
                return;
            }
            return;
        }
        if (i16 != 4) {
            if (i16 == 5 && (rVar = e3Var.f163940s1) != null) {
                rVar.a();
                return;
            }
            return;
        }
        y45.r rVar2 = e3Var.f163940s1;
        if (rVar2 != null) {
            rVar2.b();
        }
    }
}
