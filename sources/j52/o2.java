package j52;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.a21;
import wq4.jp1;

/* loaded from: classes.dex */
public final class o2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f277141d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qp2.f f277142e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f277143f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(m82.h hVar, Continuation continuation, qp2.f fVar, di5.l lVar) {
        super(2, continuation);
        this.f277141d = hVar;
        this.f277142e = fVar;
        this.f277143f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o2(this.f277141d, continuation, this.f277142e, this.f277143f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o2 o2Var = (o2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        o2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        a21 a21Var = (a21) ((m82.i) this.f277141d).f303345b;
        this.f277142e.b();
        jp1 jp1Var = (jp1) a21Var.getCustom(1);
        boolean z16 = jp1Var != null;
        di5.l lVar = this.f277143f;
        if (z16) {
            lVar.invoke(jp1Var);
        } else {
            lVar.invoke(null);
            com.tencent.mm.sdk.platformtools.m2.e("FinderLivePersonalCente", "get live info success, but liveInfo is null", null);
        }
        return oh5.f0.f319900a;
    }
}
