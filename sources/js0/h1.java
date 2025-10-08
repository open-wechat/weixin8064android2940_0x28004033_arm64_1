package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import com.tencent.maas.moviecomposing.Timeline;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283516d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f283517e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f283518f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f283519g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f283520h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Timeline f283521i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f283522m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f283523n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(m7 m7Var, String str, boolean z16, boolean z17, boolean z18, Timeline timeline, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f283516d = m7Var;
        this.f283517e = str;
        this.f283518f = z16;
        this.f283519g = z17;
        this.f283520h = z18;
        this.f283521i = timeline;
        this.f283522m = i16;
        this.f283523n = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h1(this.f283516d, this.f283517e, this.f283518f, this.f283519g, this.f283520h, this.f283521i, this.f283522m, this.f283523n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h1 h1Var = (h1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283516d.f283623d, "markMCDidExitMusicUI: musicID=" + this.f283517e + ", enableBGM=" + this.f283518f + ", enableLyric=" + this.f283519g + ", enableOST=" + this.f283520h + ", timeline=" + this.f283521i + ", currentComposingStepIndex=" + this.f283522m + ", maxComposingStepIndex=" + this.f283523n, null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283516d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.n(this.f283517e, this.f283518f, this.f283519g, this.f283520h, this.f283521i, this.f283522m, this.f283523n);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283516d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
