package xq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.vt2;

/* loaded from: classes6.dex */
public final class y0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f426843d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f426844e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.maas.camstudio.g0 f426845f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f426846g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ vt2 f426847h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(e1 e1Var, String str, com.tencent.maas.camstudio.g0 g0Var, di5.p pVar, vt2 vt2Var, Continuation continuation) {
        super(2, continuation);
        this.f426843d = e1Var;
        this.f426844e = str;
        this.f426845f = g0Var;
        this.f426846g = pVar;
        this.f426847h = vt2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y0(this.f426843d, this.f426844e, this.f426845f, this.f426846g, this.f426847h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y0 y0Var = (y0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        y0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f426843d.f426316a.g0(this.f426844e, this.f426845f);
        this.f426846g.invoke(Boolean.TRUE, this.f426847h);
        return oh5.f0.f319900a;
    }
}
