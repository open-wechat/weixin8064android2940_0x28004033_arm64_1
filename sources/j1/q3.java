package j1;

import java.util.concurrent.CancellationException;

/* loaded from: classes12.dex */
public final class q3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ a4 f275776d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(a4 a4Var) {
        super(1);
        this.f275776d = a4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Throwable th6 = (Throwable) obj;
        CancellationException cancellationExceptionA = kotlinx.coroutines.d2.a("Recomposer effect job completed", th6);
        a4 a4Var = this.f275776d;
        synchronized (a4Var.f275537d) {
            kotlinx.coroutines.q2 q2Var = a4Var.f275538e;
            if (q2Var != null) {
                ((kotlinx.coroutines.flow.g3) a4Var.f275548o).i(n3.ShuttingDown);
                q2Var.b(cancellationExceptionA);
                a4Var.f275547n = null;
                ((kotlinx.coroutines.b3) q2Var).N(new p3(a4Var, th6));
            } else {
                a4Var.f275539f = cancellationExceptionA;
                ((kotlinx.coroutines.flow.g3) a4Var.f275548o).i(n3.ShutDown);
            }
        }
        return oh5.f0.f319900a;
    }
}
