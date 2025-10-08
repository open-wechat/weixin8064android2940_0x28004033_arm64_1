package u01;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f368723d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f368724e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Exception f368725f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(di5.l lVar, long j16, Exception exc, Continuation continuation) {
        super(2, continuation);
        this.f368723d = lVar;
        this.f368724e = j16;
        this.f368725f = exc;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(this.f368723d, this.f368724e, this.f368725f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k0 k0Var = (k0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        k0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        gf5.k kVar = new gf5.k();
        kVar.f241471h = this.f368724e;
        boolean[] zArr = kVar.f241472i;
        zArr[5] = true;
        kVar.f241468e = -1;
        zArr[2] = true;
        kVar.f241469f = this.f368725f.getMessage();
        zArr[3] = true;
        this.f368723d.invoke(kVar);
        return oh5.f0.f319900a;
    }
}
