package r82;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class n0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f343258d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f343259e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(o2 o2Var, Continuation continuation) {
        super(2, continuation);
        this.f343259e = o2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n0(this.f343259e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f343258d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f343258d = 1;
            if (kotlinx.coroutines.j1.b(20L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f343259e.e4().C3(new ae2.t(), false);
        return oh5.f0.f319900a;
    }
}
