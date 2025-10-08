package hu0;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f264924d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f264925e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.h2 f264926f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(v vVar, String str, kotlinx.coroutines.flow.h2 h2Var, Continuation continuation) {
        super(2, continuation);
        this.f264924d = vVar;
        this.f264925e = str;
        this.f264926f = h2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f264924d, this.f264925e, this.f264926f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g gVar = (g) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        gVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        v vVar = this.f264924d;
        ConcurrentHashMap concurrentHashMapO3 = vVar.O3();
        f fVar = new f(vVar);
        String str = this.f264925e;
        b bVar = (b) concurrentHashMapO3.remove(str);
        int iIntValue = bVar != null ? ((Number) fVar.invoke(str, bVar)).intValue() : -1;
        j1 j1Var = new j1(i1.f264980v, str);
        j1Var.f264995c = iIntValue;
        vVar.L3(this.f264926f, j1Var);
        return oh5.f0.f319900a;
    }
}
