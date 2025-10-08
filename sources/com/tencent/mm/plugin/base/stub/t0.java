package com.tencent.mm.plugin.base.stub;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;

/* loaded from: classes6.dex */
public class t0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f88376d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1 f88377e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.u0 f88378f;

    public t0(n1 n1Var, s1 s1Var, com.tencent.mm.modelbase.u0 u0Var) {
        this.f88376d = n1Var;
        this.f88377e = s1Var;
        this.f88378f = u0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        n1 n1Var2 = this.f88376d;
        if (n1Var2 == n1Var) {
            this.f88377e.s(n1Var2.getType(), this);
            this.f88378f.onSceneEnd(i16, i17, str, n1Var);
        }
    }
}
