package np0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f313235d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j2 f313236e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f313237f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(j2 j2Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f313236e = j2Var;
        this.f313237f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f313236e, this.f313237f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313235d;
        j2 j2Var = this.f313236e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.q2 q2Var = j2Var.G;
            if (q2Var != null) {
                this.f313235d = 1;
                if (((kotlinx.coroutines.b3) q2Var).S(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        j2Var.o4().getClass();
        go0.c.e().h(Boolean.valueOf(this.f313237f));
        return oh5.f0.f319900a;
    }
}
