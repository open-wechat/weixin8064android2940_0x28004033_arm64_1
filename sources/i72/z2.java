package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes.dex */
public final class z2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f268029d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qp2.f f268030e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m3 f268031f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(m82.h hVar, Continuation continuation, qp2.f fVar, m3 m3Var) {
        super(2, continuation);
        this.f268029d = hVar;
        this.f268030e = fVar;
        this.f268031f = m3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z2(this.f268029d, continuation, this.f268030e, this.f268031f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z2 z2Var = (z2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f268029d).f303333b;
        this.f268030e.b();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePayMicControl", "addPayPriceRequest fail : " + aVar2, null);
        ch0.j jVar = aVar2.f303331a;
        if (jVar != null && (str = jVar.f23799g) != null) {
            if (str.length() > 0) {
                u7.makeText(this.f268031f.B3(), str, 0).show();
            }
        }
        return oh5.f0.f319900a;
    }
}
