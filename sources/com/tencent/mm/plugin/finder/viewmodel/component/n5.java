package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class n5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f127165d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s5 f127166e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(com.tencent.mm.modelbase.f fVar, s5 s5Var, Continuation continuation) {
        super(2, continuation);
        this.f127165d = fVar;
        this.f127166e = s5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n5(this.f127165d, this.f127166e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n5 n5Var = (n5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        n5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("errType:");
        com.tencent.mm.modelbase.f fVar = this.f127165d;
        sb6.append(fVar != null ? new Integer(fVar.f66520a) : null);
        sb6.append(", errCode:");
        sb6.append(fVar != null ? new Integer(fVar.f66521b) : null);
        sb6.append(", errMsg:");
        sb6.append(fVar != null ? fVar.f66522c : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderBaseCreateAccountHalfScreenUIC", sb6.toString(), null);
        s5 s5Var = this.f127166e;
        qp2.f fVar2 = s5Var.f127730e;
        if (fVar2 != null) {
            fVar2.b();
        }
        tw4.u7.m(s5Var.getContext(), s5Var.getString(R.string.cro));
        s5Var.G3();
        return oh5.f0.f319900a;
    }
}
