package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282617d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282618e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qf.d f282619f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5(z7 z7Var, qf.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f282618e = z7Var;
        this.f282619f = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h5(this.f282618e, this.f282619f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282617d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            zj0.p0 p0Var = this.f282618e.H;
            if (p0Var == null) {
                return null;
            }
            qf.d dVar = this.f282619f;
            this.f282617d = 1;
            obj = p0Var.h0(dVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return (Boolean) obj;
    }
}
