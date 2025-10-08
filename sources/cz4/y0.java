package cz4;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class y0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f207285d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207286e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(a1 a1Var, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f207285d = a1Var;
        this.f207286e = arrayList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y0(this.f207285d, this.f207286e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y0 y0Var = (y0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        y0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = this.f207286e;
        a1 a1Var = this.f207285d;
        a1Var.I3(arrayList);
        a1Var.f207062h.setValue(yy4.k.f440621f);
        return oh5.f0.f319900a;
    }
}
