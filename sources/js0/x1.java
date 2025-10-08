package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class x1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283799d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f283800e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f283801f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f283802g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(m7 m7Var, int i16, int i17, int i18, Continuation continuation) {
        super(2, continuation);
        this.f283799d = m7Var;
        this.f283800e = i16;
        this.f283801f = i17;
        this.f283802g = i18;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x1(this.f283799d, this.f283800e, this.f283801f, this.f283802g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x1 x1Var = (x1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        x1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283799d.f283623d, "markMCWillStartTemplateCreating: assetCount=" + this.f283800e + ", imageCount=" + this.f283801f + ", videoCount=" + this.f283802g, null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283799d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.D(this.f283800e, this.f283801f, this.f283802g);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283799d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
