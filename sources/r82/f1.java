package r82;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;

/* loaded from: classes3.dex */
public final class f1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f343196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f343197e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(o2 o2Var, Continuation continuation) {
        super(2, continuation);
        this.f343197e = o2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f1(this.f343197e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((f1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f343196d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o2 o2Var = this.f343197e;
            kotlinx.coroutines.flow.i2 i2Var = o2Var.a4().f2598f;
            e1 e1Var = new e1(o2Var);
            this.f343196d = 1;
            if (((g3) i2Var).a(e1Var, this) == aVar) {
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
