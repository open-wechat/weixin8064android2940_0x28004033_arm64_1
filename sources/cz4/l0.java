package cz4;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class l0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f207178d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207179e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(n0 n0Var, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f207178d = n0Var;
        this.f207179e = arrayList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l0(this.f207178d, this.f207179e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l0 l0Var = (l0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        l0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = this.f207179e;
        n0 n0Var = this.f207178d;
        n0Var.I3(arrayList);
        n0Var.f207062h.setValue(yy4.k.f440621f);
        return oh5.f0.f319900a;
    }
}
