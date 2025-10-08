package js0;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class l0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f283590d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f283591e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f283592f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(m0 m0Var, Continuation continuation) {
        super(2, continuation);
        this.f283592f = m0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        l0 l0Var = new l0(this.f283592f, continuation);
        l0Var.f283591e = obj;
        return l0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        m0 m0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f283590d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                m0 m0Var2 = this.f283592f;
                Result.Companion companion = Result.INSTANCE;
                ls0.l2 l2Var = ls0.l2.f299782a;
                this.f283591e = m0Var2;
                this.f283590d = 1;
                Object objA = l2Var.a(this);
                if (objA == aVar) {
                    return aVar;
                }
                m0Var = m0Var2;
                obj = objA;
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m0Var = (m0) this.f283591e;
                ResultKt.throwOnFailure(obj);
            }
            m0Var.f283605d = ((Boolean) obj).booleanValue() ? i0.f283537f : i0.f283535d;
            Result.m311constructorimpl(f0Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        return f0Var;
    }
}
