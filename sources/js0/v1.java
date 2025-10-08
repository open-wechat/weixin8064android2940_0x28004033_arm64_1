package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283773d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f283774e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f283775f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f283776g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(m7 m7Var, boolean z16, int i16, boolean z17, Continuation continuation) {
        super(2, continuation);
        this.f283773d = m7Var;
        this.f283774e = z16;
        this.f283775f = i16;
        this.f283776g = z17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v1(this.f283773d, this.f283774e, this.f283775f, this.f283776g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v1 v1Var = (v1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        v1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283773d.f283623d, "markMCWillStartImporting: isFromAlbum=" + this.f283774e + ", assetCount=" + this.f283775f + ", isFromMovieTemplate=" + this.f283776g, null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283773d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.B(this.f283774e, this.f283775f, this.f283776g);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283773d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
