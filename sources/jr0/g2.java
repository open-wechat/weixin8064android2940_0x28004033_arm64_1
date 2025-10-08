package jr0;

import js0.k8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ls0.vb;

/* loaded from: classes6.dex */
public final class g2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282593d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f282594e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z7 f282595f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282595f = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        g2 g2Var = new g2(this.f282595f, continuation);
        g2Var.f282594e = obj;
        return g2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.x0 x0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282593d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0Var = (kotlinx.coroutines.x0) this.f282594e;
            zj0.q0 q0Var = (zj0.q0) bv4.n0.c(zj0.q0.class);
            this.f282594e = x0Var;
            this.f282593d = 1;
            ((k8) q0Var).getClass();
            obj = ls0.g5.f299614a.y("doCreateSafeCamSession", new ls0.o3(null), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zj0.p0 p0Var = (zj0.p0) this.f282594e;
                ResultKt.throwOnFailure(obj);
                return p0Var;
            }
            x0Var = (kotlinx.coroutines.x0) this.f282594e;
            ResultKt.throwOnFailure(obj);
        }
        zj0.p0 p0Var2 = (zj0.p0) obj;
        if (p0Var2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShootComposingCorePlugin", "createImproveCamManager error", null);
            kotlinx.coroutines.y0.d(x0Var, "createImproveCamManager error", null, 2, null);
            return null;
        }
        this.f282595f.H = p0Var2;
        z7 z7Var = this.f282595f;
        zj0.p0 p0Var3 = z7Var.H;
        if (p0Var3 != null && (p0Var3 instanceof vb)) {
            z7Var.f283094d.setCameraUsage((em0.j) p0Var3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "finished create createImproveCamManager", null);
        z7 z7Var2 = this.f282595f;
        this.f282594e = p0Var2;
        this.f282593d = 2;
        z7Var2.getClass();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new m4(z7Var2, p0Var2, null), this);
        if (objG != aVar) {
            objG = oh5.f0.f319900a;
        }
        return objG == aVar ? aVar : p0Var2;
    }
}
