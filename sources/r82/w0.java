package r82;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;

/* loaded from: classes3.dex */
public final class w0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f343332d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f343333e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(o2 o2Var, Continuation continuation) {
        super(2, continuation);
        this.f343333e = o2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w0(this.f343333e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((w0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f343332d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o2 o2Var = this.f343333e;
            kotlinx.coroutines.flow.i2 i2Var = o2Var.a4().f2601i;
            v0 v0Var = new v0(o2Var);
            this.f343332d = 1;
            if (((g3) i2Var).a(v0Var, this) == aVar) {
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
