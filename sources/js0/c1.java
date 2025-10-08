package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283432d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f283433e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f283434f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f283435g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f283436h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(m7 m7Var, String str, boolean z16, String str2, boolean z17, Continuation continuation) {
        super(2, continuation);
        this.f283432d = m7Var;
        this.f283433e = str;
        this.f283434f = z16;
        this.f283435g = str2;
        this.f283436h = z17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f283432d, this.f283433e, this.f283434f, this.f283435g, this.f283436h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c1 c1Var = (c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283432d.f283623d, "markMCDidEndExporting: endReason=" + this.f283433e + ", skipExporting=" + this.f283434f + ", resultMediaFilePath=" + this.f283435g + ", isHardwareEncoding=" + this.f283436h, null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283432d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.i(this.f283433e, this.f283434f, this.f283435g, this.f283436h);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283432d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
