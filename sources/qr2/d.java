package qr2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f339325d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f339326e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f339327f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f339328g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(t tVar, boolean z16, boolean z17, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f339325d = tVar;
        this.f339326e = z16;
        this.f339327f = z17;
        this.f339328g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f339325d, this.f339326e, this.f339327f, this.f339328g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        t tVar = this.f339325d;
        rr2.m mVar = tVar.f339363m;
        if (mVar != null) {
            mVar.F0(this.f339326e, new c(this.f339327f, tVar, this.f339328g));
        }
        return f0.f319900a;
    }
}
