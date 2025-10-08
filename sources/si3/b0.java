package si3;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f356523d;

    /* renamed from: e */
    public final /* synthetic */ n0 f356524e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f356524e = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f356524e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        q2 q2VarRelease;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f356523d;
        n0 n0Var = this.f356524e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f356523d = 1;
            if (n0Var.g(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                n0Var.f356595f = null;
                m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "MaasManager release", null);
                bv4.m mVarC = bv4.n0.c(zj0.q0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                zj0.q0.V6((zj0.q0) mVarC, false, 1, null);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        zj0.p0 p0Var = n0Var.f356595f;
        if (p0Var != null && (q2VarRelease = p0Var.release()) != null) {
            this.f356523d = 2;
            if (((b3) q2VarRelease).S(this) == aVar) {
                return aVar;
            }
        }
        n0Var.f356595f = null;
        m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "MaasManager release", null);
        bv4.m mVarC2 = bv4.n0.c(zj0.q0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        zj0.q0.V6((zj0.q0) mVarC2, false, 1, null);
        return oh5.f0.f319900a;
    }
}
