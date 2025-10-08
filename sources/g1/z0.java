package g1;

import f1.l3;
import f1.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class z0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f234913d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f234914e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l3 f234915f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(l3 l3Var, Continuation continuation) {
        super(2, continuation);
        this.f234915f = l3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        z0 z0Var = new z0(this.f234915f, continuation);
        z0Var.f234914e = obj;
        return z0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z0) create((l2.a0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f234913d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l2.a0 a0Var = (l2.a0) this.f234914e;
            this.f234913d = 1;
            Object objF = kotlinx.coroutines.y0.f(new m2(a0Var, this.f234915f, null), this);
            if (objF != aVar) {
                objF = f0Var;
            }
            if (objF == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
