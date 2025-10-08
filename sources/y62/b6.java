package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class b6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f430273d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j7 f430274e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(m82.h hVar, Continuation continuation, j7 j7Var) {
        super(2, continuation);
        this.f430273d = hVar;
        this.f430274e = j7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b6(this.f430273d, continuation, this.f430274e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b6 b6Var = (b6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f430273d).f303333b;
        String str = this.f430274e.f430970m;
        StringBuilder sb6 = new StringBuilder("[cancelTaskManual] fail, errType:");
        ch0.j jVar = aVar2.f303331a;
        sb6.append(jVar != null ? new Integer(jVar.f23797e) : null);
        sb6.append(", errCode:");
        ch0.j jVar2 = aVar2.f303331a;
        sb6.append(jVar2 != null ? new Integer(jVar2.f23798f) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
