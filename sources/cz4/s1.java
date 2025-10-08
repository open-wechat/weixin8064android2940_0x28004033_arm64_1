package cz4;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class s1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f207232d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207233e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(u1 u1Var, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f207232d = u1Var;
        this.f207233e = arrayList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s1(this.f207232d, this.f207233e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s1 s1Var = (s1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        s1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = this.f207233e;
        u1 u1Var = this.f207232d;
        u1Var.I3(arrayList);
        u1Var.f207062h.setValue(yy4.k.f440621f);
        return oh5.f0.f319900a;
    }
}
