package ap0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.segments.Segment;
import kotlin.coroutines.Continuation;
import oh5.f0;
import rq0.c5;
import rq0.z1;
import uq0.h0;

/* loaded from: classes6.dex */
public final class w implements h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f8478a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Segment f8479b;

    public w(a0 a0Var, Segment segment) {
        this.f8478a = a0Var;
        this.f8479b = segment;
    }

    @Override // uq0.h0
    public void a(MJTime seekTime) {
        kotlin.jvm.internal.o.g(seekTime, "seekTime");
    }

    @Override // uq0.h0
    public Object b(Continuation continuation) {
        return f0.f319900a;
    }

    @Override // uq0.h0
    public Object c(boolean z16, MJTime mJTime, Continuation continuation) {
        if (!z16) {
            return Boolean.FALSE;
        }
        c5 c5Var = (c5) ((oh5.n) this.f8478a.f8435y).getValue();
        MJTime mJTimeA = this.f8479b.A();
        kotlin.jvm.internal.o.f(mJTimeA, "getPresentationStartTime(...)");
        c5Var.getClass();
        kotlinx.coroutines.l.d(c5Var.getMainScope(), null, null, new z1(true, c5Var, mJTimeA, null), 3, null);
        return Boolean.TRUE;
    }
}
