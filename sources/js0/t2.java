package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class t2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283729d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f283730e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f283731f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f283732g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f283733h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f283734i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float f283735m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(m7 m7Var, float f16, float f17, float f18, float f19, float f26, float f27, Continuation continuation) {
        super(2, continuation);
        this.f283729d = m7Var;
        this.f283730e = f16;
        this.f283731f = f17;
        this.f283732g = f18;
        this.f283733h = f19;
        this.f283734i = f26;
        this.f283735m = f27;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t2(this.f283729d, this.f283730e, this.f283731f, this.f283732g, this.f283733h, this.f283734i, this.f283735m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t2 t2Var = (t2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        t2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283729d.f283623d, "notifyMCApplyColorAdjustment: brightness=" + this.f283730e + ", contrast=" + this.f283731f + ", saturability=" + this.f283732g + ", temperature=" + this.f283733h + ", vignette=" + this.f283734i + ", sharpness=" + this.f283735m, null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283729d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.Z(this.f283730e, this.f283731f, this.f283732g, this.f283733h, this.f283734i, this.f283735m);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283729d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
