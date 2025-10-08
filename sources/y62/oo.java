package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class oo extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f431429d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ to f431430e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo(to toVar, Continuation continuation) {
        super(2, continuation);
        this.f431430e = toVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new oo(this.f431430e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((oo) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431429d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            to toVar = this.f431430e;
            kotlinx.coroutines.flow.i2 i2Var = toVar.f431837t;
            no noVar = new no(toVar);
            this.f431429d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(noVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
