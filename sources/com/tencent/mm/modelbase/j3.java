package com.tencent.mm.modelbase;

/* loaded from: classes8.dex */
public final class j3 implements c65.a, h3 {

    /* renamed from: d, reason: collision with root package name */
    public h3 f66570d;

    public j3(h3 h3Var) {
        this.f66570d = h3Var;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        h3 h3Var = this.f66570d;
        if (h3Var != null) {
            return h3Var.callback(i16, i17, str, oVar, n1Var);
        }
        return -100000;
    }

    @Override // c65.a
    public void dead() {
        this.f66570d = null;
    }
}
