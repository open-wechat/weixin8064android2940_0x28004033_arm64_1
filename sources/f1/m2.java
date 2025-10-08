package f1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class m2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f225186d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l2.a0 f225187e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l3 f225188f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(l2.a0 a0Var, l3 l3Var, Continuation continuation) {
        super(2, continuation);
        this.f225187e = a0Var;
        this.f225188f = l3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        m2 m2Var = new m2(this.f225187e, this.f225188f, continuation);
        m2Var.f225186d = obj;
        return m2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f225186d;
        l2.a0 a0Var = this.f225187e;
        l3 l3Var = this.f225188f;
        kotlinx.coroutines.l.d(x0Var, null, null, new k2(a0Var, l3Var, null), 3, null);
        return kotlinx.coroutines.l.d(x0Var, null, null, new l2(a0Var, l3Var, null), 3, null);
    }
}
