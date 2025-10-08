package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import com.tencent.maas.moviecomposing.Timeline;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283499d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Timeline f283500e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f283501f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f283502g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(m7 m7Var, Timeline timeline, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f283499d = m7Var;
        this.f283500e = timeline;
        this.f283501f = i16;
        this.f283502g = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g1(this.f283499d, this.f283500e, this.f283501f, this.f283502g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g1 g1Var = (g1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        g1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283499d.f283623d, "markMCDidExitClippingUI: timeline=" + this.f283500e + ", currentComposingStepIndex=" + this.f283501f + ", maxComposingStepIndex=" + this.f283502g, null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283499d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.m(this.f283500e, this.f283501f, this.f283502g);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283499d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
