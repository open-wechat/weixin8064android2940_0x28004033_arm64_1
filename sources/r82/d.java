package r82;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.yp1;

/* loaded from: classes2.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f343150d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(m82.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f343150d = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f343150d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        yp1 yp1Var = (yp1) ((m82.i) this.f343150d).f303345b;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVController", "getKTVResourceConfig success: " + yp1Var.f415392d, null);
        ld2.w1.d(yp1Var.f415393e);
        return oh5.f0.f319900a;
    }
}
