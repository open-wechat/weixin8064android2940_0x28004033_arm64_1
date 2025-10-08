package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class je extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f431010d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ le f431011e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je(le leVar, Continuation continuation) {
        super(2, continuation);
        this.f431011e = leVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new je(this.f431011e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((je) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431010d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f431010d = 1;
            if (kotlinx.coroutines.j1.b(5000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        le leVar = this.f431011e;
        leVar.getClass();
        ah0.v.V(new he(leVar));
        return oh5.f0.f319900a;
    }
}
