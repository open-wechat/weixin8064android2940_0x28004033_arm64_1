package jr0;

import java.util.concurrent.locks.ReentrantLock;
import js0.k8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class s5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282902d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282903e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282903e = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s5(this.f282903e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282902d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ((k8) ((zj0.q0) bv4.n0.c(zj0.q0.class))).getClass();
            ls0.g5 g5Var = ls0.g5.f299614a;
            if (!(ls0.g5.f299617d == ls0.x2.f300153f && ls0.g5.f299620g)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "reportMaasCoreWillStartUp", null);
                zj0.l0 l0Var = (zj0.l0) bv4.n0.c(zj0.l0.class);
                zj0.m0 m0Var = (zj0.m0) bv4.n0.c(zj0.m0.class);
                kotlin.jvm.internal.o.d(m0Var);
                zj0.m0.Hf(m0Var, "mjpublisher_maas_core_start_up", null, 2, null);
                oh5.l[] lVarArr = new oh5.l[2];
                js0.m7 m7Var = (js0.m7) l0Var;
                lVarArr[0] = new oh5.l("mj_publisher_session_id", m7Var.sa());
                lVarArr[1] = new oh5.l("is_first_init", m7Var.Fa() ? "1" : "0");
                zj0.m0.h2(m0Var, ph5.c1.j(lVarArr), "mjpublisher_maas_core_start_up", null, 4, null);
            }
            zj0.q0 q0Var = (zj0.q0) bv4.n0.c(zj0.q0.class);
            r5 r5Var = r5.f282874d;
            ((k8) q0Var).getClass();
            ls0.g5.s(ls0.g5.f299614a, true, r5Var, false, 4, null);
            z7 z7Var = this.f282903e;
            this.f282902d = 1;
            ReentrantLock reentrantLock = z7.P1;
            z7Var.getClass();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            obj = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new g2(z7Var, null), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
