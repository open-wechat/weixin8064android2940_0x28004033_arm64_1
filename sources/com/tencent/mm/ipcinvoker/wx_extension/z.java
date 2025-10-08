package com.tencent.mm.ipcinvoker.wx_extension;

import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;

/* loaded from: classes8.dex */
public class z implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f64465d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.o f64466e;

    public z(v vVar, com.tencent.mm.modelbase.o oVar) {
        this.f64465d = vVar;
        this.f64466e = oVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        v vVar;
        if (3 == i16 && !n1Var.hasCallBackToQueue() && (vVar = this.f64465d) != null) {
            vVar.a(i16, i17, str, this.f64466e);
        }
        try {
            ((rg0.n) c3.f66498b).f345564a.f345592b.s(n1Var.getType(), this);
        } catch (Exception unused) {
        }
    }
}
