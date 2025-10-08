package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ev1;

/* loaded from: classes3.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267948d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xd2.p f267949e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f267950f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(m82.h hVar, Continuation continuation, xd2.p pVar, di5.a aVar) {
        super(2, continuation);
        this.f267948d = hVar;
        this.f267949e = pVar;
        this.f267950f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f267948d, continuation, this.f267949e, this.f267950f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u uVar = (u) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        uVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ev1 ev1Var = (ev1) ((m82.i) this.f267948d).f303345b;
        com.tencent.mm.sdk.platformtools.m2.j("AnchorMicTRTCController", "apply pk response success apply_id: " + ev1Var.getString(1), null);
        xd2.p pVar = this.f267949e;
        if (pVar != null) {
            pVar.f422742x = ev1Var.getString(1);
            pVar.y();
            di5.a aVar2 = this.f267950f;
            if (aVar2 != null) {
                aVar2.invoke();
            }
        }
        return oh5.f0.f319900a;
    }
}
