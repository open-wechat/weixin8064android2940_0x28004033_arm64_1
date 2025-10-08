package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283483d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f283484e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f283485f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(m7 m7Var, String str, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f283483d = m7Var;
        this.f283484e = str;
        this.f283485f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f2(this.f283483d, this.f283484e, this.f283485f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f2 f2Var = (f2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        f2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283483d.f283623d, "markSCDidExitMusicUI, musicID=" + this.f283484e + ", isMusicEnabled=" + this.f283485f, null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283483d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.L(this.f283484e, this.f283485f);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283483d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
