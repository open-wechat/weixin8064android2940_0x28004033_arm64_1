package de2;

import wq4.v61;

/* loaded from: classes3.dex */
public final class c0 implements i62.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f210358a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v61 f210359b;

    public c0(k4 k4Var, v61 v61Var) {
        this.f210358a = k4Var;
        this.f210359b = v61Var;
    }

    @Override // i62.f
    public void b(int i16, long j16) {
        k4 k4Var = this.f210358a;
        com.tencent.mm.sdk.platformtools.m2.j(k4Var.f210430f, "share live success!", null);
        ah0.v.V(new b0(k4Var, i16, this.f210359b));
    }

    @Override // i62.f
    public void d(int i16, int i17, String str, int i18) {
        k4 k4Var = this.f210358a;
        com.tencent.mm.sdk.platformtools.m2.j(k4Var.f210430f, "share live fail!", null);
        ah0.v.V(new a0(k4Var, str, i16, i17));
    }
}
