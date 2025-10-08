package cz4;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class d1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f207086d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207087e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(f1 f1Var, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f207086d = f1Var;
        this.f207087e = arrayList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d1(this.f207086d, this.f207087e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d1 d1Var = (d1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = this.f207087e;
        f1 f1Var = this.f207086d;
        f1Var.I3(arrayList);
        f1Var.f207062h.setValue(yy4.k.f440621f);
        return oh5.f0.f319900a;
    }
}
