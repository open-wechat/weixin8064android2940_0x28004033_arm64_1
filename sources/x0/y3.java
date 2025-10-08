package x0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class y3 extends vh5.k implements di5.p {

    /* renamed from: e, reason: collision with root package name */
    public int f419042e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f419043f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h2 f419044g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f419045h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f419046i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f419047m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(h2 h2Var, di5.l lVar, di5.l lVar2, kotlin.jvm.internal.h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f419044g = h2Var;
        this.f419045h = lVar;
        this.f419046i = lVar2;
        this.f419047m = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        y3 y3Var = new y3(this.f419044g, this.f419045h, this.f419046i, this.f419047m, continuation);
        y3Var.f419043f = obj;
        return y3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y3) create((l2.c) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f419042e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l2.c cVar = (l2.c) this.f419043f;
            this.f419042e = 1;
            obj = d4.e(cVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        l2.s sVar = (l2.s) obj;
        oh5.f0 f0Var = oh5.f0.f319900a;
        h2 h2Var = this.f419044g;
        if (sVar != null) {
            sVar.a();
            h2Var.f418765e = true;
            kotlinx.coroutines.sync.c.b(h2Var.f418767g, null, 1, null);
            this.f419045h.invoke(new z1.e(sVar.f295239c));
            return f0Var;
        }
        h2Var.f418766f = true;
        kotlinx.coroutines.sync.c.b(h2Var.f418767g, null, 1, null);
        di5.l lVar = this.f419046i;
        if (lVar == null) {
            return null;
        }
        lVar.invoke(new z1.e(((l2.s) this.f419047m.f292782d).f295239c));
        return f0Var;
    }
}
