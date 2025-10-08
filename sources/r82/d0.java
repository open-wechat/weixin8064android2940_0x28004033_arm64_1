package r82;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.cq1;
import wq4.vq1;

/* loaded from: classes3.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f343151d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f343152e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f343153f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f343154g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(m82.h hVar, Continuation continuation, String str, String str2, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f343151d = hVar;
        this.f343152e = str;
        this.f343153f = str2;
        this.f343154g = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f343151d, continuation, this.f343152e, this.f343153f, this.f343154g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d0 d0Var = (d0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        cq1 cq1Var = (cq1) ((m82.i) this.f343151d).f303345b;
        StringBuilder sb6 = new StringBuilder("getSongPlayDetailInfo success sdkUserId: ");
        sb6.append(this.f343152e);
        sb6.append(" songUniqueId: ");
        sb6.append(this.f343153f);
        sb6.append(" it.play_info: ");
        sb6.append(cq1Var.f396662d);
        sb6.append(" res: ");
        vq1 vq1Var = cq1Var.f396662d;
        sb6.append(vq1Var != null ? vq1Var.f412737e : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", sb6.toString(), null);
        this.f343154g.f292782d = cq1Var.f396662d;
        return oh5.f0.f319900a;
    }
}
