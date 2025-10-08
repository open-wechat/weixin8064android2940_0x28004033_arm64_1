package com.tencent.mm.ipcinvoker.wx_extension;

import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;

/* loaded from: classes8.dex */
public class a0 implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f64417d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f64418e;

    public a0(v vVar, u0 u0Var) {
        this.f64417d = vVar;
        this.f64418e = u0Var;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        v vVar = this.f64417d;
        if (vVar != null) {
            vVar.a(i16, i17, str, oVar);
        }
        u0 u0Var = this.f64418e;
        if (u0Var == null) {
            return 0;
        }
        try {
            ((rg0.n) c3.f66498b).f345564a.f345592b.s(n1Var.getType(), u0Var);
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }
}
