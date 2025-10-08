package f74;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class z6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f227136d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u7 f227137e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f227138f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6(u7 u7Var, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f227137e = u7Var;
        this.f227138f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z6(this.f227137e, this.f227138f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f227136d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f227136d = 1;
            if (u7.g(this.f227137e, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        di5.a aVar2 = this.f227138f;
        if (aVar2 != null) {
            aVar2.invoke();
        }
        return oh5.f0.f319900a;
    }
}
