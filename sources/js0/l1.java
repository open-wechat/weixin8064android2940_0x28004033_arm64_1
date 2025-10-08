package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import com.tencent.maas.moviecomposing.Timeline;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class l1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283593d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Timeline f283594e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(m7 m7Var, Timeline timeline, Continuation continuation) {
        super(2, continuation);
        this.f283593d = m7Var;
        this.f283594e = timeline;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l1(this.f283593d, this.f283594e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l1 l1Var = (l1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        l1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283593d.f283623d, "markMCDidStartComposing: timeline=" + this.f283594e, null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283593d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.r(this.f283594e);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283593d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
