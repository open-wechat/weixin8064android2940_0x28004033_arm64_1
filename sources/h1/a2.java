package h1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class a2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f257332d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f257333e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x2 f257334f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(Object obj, x2 x2Var, Continuation continuation) {
        super(2, continuation);
        this.f257333e = obj;
        this.f257334f = x2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a2(this.f257333e, this.f257334f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f257332d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!kotlin.jvm.internal.o.b(this.f257333e, this.f257334f.c())) {
                x2 x2Var = this.f257334f;
                Object obj2 = this.f257333e;
                this.f257332d = 1;
                if (x2.b(x2Var, obj2, null, this, 2, null) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
