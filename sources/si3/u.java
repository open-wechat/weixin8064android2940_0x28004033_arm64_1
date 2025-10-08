package si3;

import com.tencent.mm.sdk.platformtools.m2;
import js0.k8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import ls0.d3;
import ls0.g5;

/* loaded from: classes6.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f356637d;

    /* renamed from: e, reason: collision with root package name */
    public int f356638e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f356639f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n0 f356640g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f356640g = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        u uVar = new u(this.f356640g, continuation);
        uVar.f356639f = obj;
        return uVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        x0 x0Var;
        n0 n0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f356638e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        n0 n0Var2 = this.f356640g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var2 = (x0) this.f356639f;
            zj0.q0 q0Var = (zj0.q0) bv4.n0.c(zj0.q0.class);
            this.f356639f = x0Var2;
            this.f356637d = n0Var2;
            this.f356638e = 1;
            ((k8) q0Var).getClass();
            g5 g5Var = g5.f299614a;
            g5.s(g5Var, true, null, false, 6, null);
            Object objG = kotlinx.coroutines.l.g(g5Var.r().getF7257e(), new d3(null), this);
            if (objG == aVar) {
                return aVar;
            }
            x0Var = x0Var2;
            obj = objG;
            n0Var = n0Var2;
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n0Var = (n0) this.f356637d;
            x0Var = (x0) this.f356639f;
            ResultKt.throwOnFailure(obj);
        }
        zj0.p0 p0Var = (zj0.p0) obj;
        if (p0Var == null) {
            m2.e("MicroMsg.ProfessionalTemplateCorePlugin", "createImproveCamManager error", null);
            y0.d(x0Var, "createImproveCamManager error", null, 2, null);
            return f0Var;
        }
        n0Var.f356595f = p0Var;
        m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "finished create createImproveCamManager", null);
        n0Var2.f356603q.start();
        this.f356639f = null;
        this.f356637d = null;
        this.f356638e = 2;
        n0Var2.getClass();
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        Object objG2 = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new a0(n0Var2, null), this);
        if (objG2 != aVar) {
            objG2 = f0Var;
        }
        return objG2 == aVar ? aVar : f0Var;
    }
}
