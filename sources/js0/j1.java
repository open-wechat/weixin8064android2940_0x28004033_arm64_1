package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import com.tencent.maas.moviecomposing.Timeline;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m7 f283557d;

    /* renamed from: e */
    public final /* synthetic */ Timeline f283558e;

    /* renamed from: f */
    public final /* synthetic */ int f283559f;

    /* renamed from: g */
    public final /* synthetic */ int f283560g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(m7 m7Var, Timeline timeline, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f283557d = m7Var;
        this.f283558e = timeline;
        this.f283559f = i16;
        this.f283560g = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j1(this.f283557d, this.f283558e, this.f283559f, this.f283560g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j1 j1Var = (j1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283557d.f283623d, "markMCDidExitStickerUI: timeline=" + this.f283558e + ", currentComposingStepIndex=" + this.f283559f + ", maxComposingStepIndex=" + this.f283560g, null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283557d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.p(this.f283558e, this.f283559f, this.f283560g);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283557d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
