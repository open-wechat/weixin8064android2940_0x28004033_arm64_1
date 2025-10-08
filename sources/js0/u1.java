package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import com.tencent.maas.moviecomposing.Timeline;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class u1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283750d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Timeline f283751e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f283752f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f283753g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(m7 m7Var, Timeline timeline, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f283750d = m7Var;
        this.f283751e = timeline;
        this.f283752f = i16;
        this.f283753g = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u1(this.f283750d, this.f283751e, this.f283752f, this.f283753g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u1 u1Var = (u1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        u1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283750d.f283623d, "markMCWillStartExporting: timeline=" + this.f283751e + ", currentComposingStepIndex=" + this.f283752f + ", maxComposingStepIndex=" + this.f283753g, null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283750d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.A(this.f283751e, this.f283752f, this.f283753g);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283750d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
