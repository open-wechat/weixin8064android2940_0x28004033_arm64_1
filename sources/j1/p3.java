package j1;

import java.util.concurrent.CancellationException;

/* loaded from: classes12.dex */
public final class p3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a4 f275763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Throwable f275764e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(a4 a4Var, Throwable th6) {
        super(1);
        this.f275763d = a4Var;
        this.f275764e = th6;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Throwable th6 = (Throwable) obj;
        a4 a4Var = this.f275763d;
        Object obj2 = a4Var.f275537d;
        Throwable th7 = this.f275764e;
        synchronized (obj2) {
            if (th7 != null) {
                if (th6 != null) {
                    if (!(!(th6 instanceof CancellationException))) {
                        th6 = null;
                    }
                    if (th6 != null) {
                        oh5.a.a(th7, th6);
                    }
                }
            }
            th7 = null;
            a4Var.f275539f = th7;
            ((kotlinx.coroutines.flow.g3) a4Var.f275548o).i(n3.ShutDown);
        }
        return oh5.f0.f319900a;
    }
}
