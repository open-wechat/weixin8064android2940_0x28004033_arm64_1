package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283587d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7(m7 m7Var, Continuation continuation) {
        super(2, continuation);
        this.f283587d = m7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k7(this.f283587d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k7 k7Var = (k7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        k7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283587d.f283623d, "releaseMetrics", null);
        m7 m7Var = this.f283587d;
        m7Var.f283625f = q0.f283688g;
        MJPublisherSessionMetrics mJPublisherSessionMetrics = m7Var.f283626g;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.q2();
        }
        this.f283587d.f283626g = null;
        this.f283587d.f283625f = q0.f283685d;
        ((o0) ((zj0.k0) bv4.n0.c(zj0.k0.class))).getClass();
        zj0.l0 l0Var = (zj0.l0) bv4.n0.c(zj0.l0.class);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        Map mapDa = ((m7) l0Var).da();
        mapDa.put("view_id", "publisher_out");
        ((kq1.a) vVar).Qb("publisher_out", null, mapDa, 6, false);
        return oh5.f0.f319900a;
    }
}
