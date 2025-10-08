package cp0;

import com.tencent.maas.model.time.MJTime;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g6 implements uq0.h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q6 f204821a;

    public g6(q6 q6Var) {
        this.f204821a = q6Var;
    }

    @Override // uq0.h0
    public void a(MJTime seekTime) {
        kotlin.jvm.internal.o.g(seekTime, "seekTime");
    }

    @Override // uq0.h0
    public Object b(Continuation continuation) {
        return oh5.f0.f319900a;
    }

    @Override // uq0.h0
    public Object c(boolean z16, MJTime mJTime, Continuation continuation) {
        kotlinx.coroutines.q2 q2Var = this.f204821a.H;
        boolean z17 = true;
        if (q2Var != null) {
            if (!((q2Var == null || ((kotlinx.coroutines.b3) q2Var).Q()) ? false : true)) {
                z17 = false;
            }
        }
        return Boolean.valueOf(z17);
    }
}
