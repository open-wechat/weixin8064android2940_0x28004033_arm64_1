package iu1;

import b1.r1;
import j1.d5;
import j1.r4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f272470d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d5 f272471e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r1 f272472f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f272473g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(d5 d5Var, r1 r1Var, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f272471e = d5Var;
        this.f272472f = r1Var;
        this.f272473g = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f272471e, this.f272472f, this.f272473g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f272470d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.j jVarF = r4.f(new a0(this.f272471e, this.f272472f));
            b0 b0Var = new b0(this.f272473g);
            this.f272470d = 1;
            Object objA = jVarF.a(new d0(b0Var), this);
            if (objA != uh5.a.f373049d) {
                objA = f0Var;
            }
            if (objA == aVar) {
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
