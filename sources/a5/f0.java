package a5;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.q2;

/* loaded from: classes12.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f1037d;

    /* renamed from: e, reason: collision with root package name */
    public int f1038e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g0 f1039f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(g0 g0Var, Continuation continuation) {
        super(2, continuation);
        this.f1039f = g0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        return new f0(this.f1039f, completion);
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((f0) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f1038e;
        g0 g0Var = this.f1039f;
        try {
            try {
            } catch (Throwable th6) {
                try {
                    di5.p pVar = g0Var.f1046d;
                    m mVar = new m(g0Var);
                    this.f1037d = th6;
                    this.f1038e = 3;
                    if (pVar.invoke(mVar, this) == aVar) {
                        return aVar;
                    }
                } catch (zk5.g0 unused) {
                }
                throw th6;
            }
        } catch (zk5.g0 unused2) {
        }
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q2 q2Var = g0Var.f1043a;
            this.f1038e = 1;
            if (((b3) q2Var).S(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                    return oh5.f0.f319900a;
                }
                if (i16 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Throwable th7 = (Throwable) this.f1037d;
                try {
                    ResultKt.throwOnFailure(obj);
                    throw th7;
                } catch (zk5.g0 unused3) {
                    throw th7;
                }
            }
            ResultKt.throwOnFailure(obj);
        }
        di5.p pVar2 = g0Var.f1046d;
        m mVar2 = new m(g0Var);
        this.f1038e = 2;
        if (pVar2.invoke(mVar2, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
