package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import com.tencent.maas.moviecomposing.Timeline;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283418d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Timeline f283419e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f283420f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f283421g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(m7 m7Var, Timeline timeline, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f283418d = m7Var;
        this.f283419e = timeline;
        this.f283420f = i16;
        this.f283421g = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b1(this.f283418d, this.f283419e, this.f283420f, this.f283421g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b1 b1Var = (b1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283418d.f283623d, "markMCDidEndComposing: timeline=" + this.f283419e + ", currentComposingStepIndex=" + this.f283420f + ", maxComposingStepIndex=" + this.f283421g, null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283418d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.h(this.f283419e, this.f283420f, this.f283421g);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283418d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
