package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import zd2.d4;

/* loaded from: classes3.dex */
public final class s1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f267928d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f267929e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(u1 u1Var, Continuation continuation) {
        super(2, continuation);
        this.f267929e = u1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s1(this.f267929e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((s1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f267928d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            u1 u1Var = this.f267929e;
            kotlinx.coroutines.flow.i2 i2Var = ((d4) u1Var.business(d4.class)).L;
            r1 r1Var = new r1(u1Var);
            this.f267928d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(r1Var, this) == aVar) {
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
