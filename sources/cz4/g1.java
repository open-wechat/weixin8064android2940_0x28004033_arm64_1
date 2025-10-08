package cz4;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class g1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f207109d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207110e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(i1 i1Var, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f207109d = i1Var;
        this.f207110e = arrayList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g1(this.f207109d, this.f207110e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g1 g1Var = (g1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        g1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = this.f207110e;
        i1 i1Var = this.f207109d;
        i1Var.I3(arrayList);
        i1Var.f207062h.setValue(yy4.k.f440621f);
        return oh5.f0.f319900a;
    }
}
