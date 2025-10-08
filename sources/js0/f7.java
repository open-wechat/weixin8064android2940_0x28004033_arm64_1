package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283491d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f283492e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f283493f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(m7 m7Var, String str, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f283491d = m7Var;
        this.f283492e = str;
        this.f283493f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f7(this.f283491d, this.f283492e, this.f283493f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f7 f7Var = (f7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        f7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283491d.f283623d, "notifySCTouchFavoriteButton, templateID=" + this.f283492e + ", isFavorite=" + this.f283493f, null);
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283491d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.l2(this.f283492e, this.f283493f);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283491d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
