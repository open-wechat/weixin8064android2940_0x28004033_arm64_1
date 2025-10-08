package hu0;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f264890d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f264891e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.h2 f264892f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(v vVar, String str, kotlinx.coroutines.flow.h2 h2Var, Continuation continuation) {
        super(2, continuation);
        this.f264890d = vVar;
        this.f264891e = str;
        this.f264892f = h2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f264890d, this.f264891e, this.f264892f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e eVar = (e) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        eVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        v vVar = this.f264890d;
        ConcurrentHashMap concurrentHashMapN3 = vVar.N3();
        d dVar = new d(vVar);
        String str = this.f264891e;
        b bVar = (b) concurrentHashMapN3.remove(str);
        int iIntValue = bVar != null ? ((Number) dVar.invoke(str, bVar)).intValue() : -1;
        j1 j1Var = new j1(i1.f264975q, str);
        j1Var.f264995c = iIntValue;
        vVar.L3(this.f264892f, j1Var);
        return oh5.f0.f319900a;
    }
}
