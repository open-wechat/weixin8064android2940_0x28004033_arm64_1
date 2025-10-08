package od2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.sq1;

/* loaded from: classes6.dex */
public final class o7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f318444d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y7 f318445e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sq1 f318446f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o7(y7 y7Var, sq1 sq1Var, Continuation continuation) {
        super(2, continuation);
        this.f318445e = y7Var;
        this.f318446f = sq1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o7(this.f318445e, this.f318446f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f318444d;
        y7 y7Var = this.f318445e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k72.r0 r0Var = y7Var.f318732i;
            this.f318444d = 1;
            obj = r0Var.X3(3, this.f318446f, false, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        if (obj != null) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            n7 n7Var = new n7(y7Var, null);
            this.f318444d = 2;
            if (kotlinx.coroutines.l.g(f3Var, n7Var, this) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
