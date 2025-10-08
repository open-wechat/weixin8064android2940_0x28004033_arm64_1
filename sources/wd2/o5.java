package wd2;

import com.tencent.mm.plugin.finder.live.plugin.el0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class o5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f390994d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f390995e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t5 f390996f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(t5 t5Var, Continuation continuation) {
        super(2, continuation);
        this.f390996f = t5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        o5 o5Var = new o5(this.f390996f, continuation);
        o5Var.f390995e = obj;
        return o5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.x0 x0Var;
        kotlinx.coroutines.x0 x0Var2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f390994d;
        t5 t5Var = this.f390996f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var3 = (kotlinx.coroutines.x0) this.f390995e;
            Integer num = t5Var.X().f355589n;
            if (num == null || num.intValue() <= 0) {
                x0Var = x0Var3;
                kotlinx.coroutines.e1 e1VarB = kotlinx.coroutines.l.b(x0Var, null, null, new n5(t5Var, null), 3, null);
                t5Var.getClass();
                el0.D(t5Var, null, null, new l5(e1VarB, t5Var, null), 3, null);
                t5Var.getClass();
                el0.D(t5Var, null, null, new q5(e1VarB, t5Var, null), 3, null);
                t5Var.getClass();
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                kotlinx.coroutines.e1 e1VarN = el0.N(t5Var, kotlinx.coroutines.internal.b0.f293133a, null, new s5(e1VarB, t5Var, null), 2, null);
                t5Var.getClass();
                el0.D(t5Var, null, null, new m5(e1VarB, e1VarN, t5Var, null), 3, null);
                return oh5.f0.f319900a;
            }
            long jIntValue = num.intValue();
            this.f390995e = x0Var3;
            this.f390994d = 1;
            if (kotlinx.coroutines.j1.b(jIntValue, this) == aVar) {
                return aVar;
            }
            x0Var2 = x0Var3;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var2 = (kotlinx.coroutines.x0) this.f390995e;
            ResultKt.throwOnFailure(obj);
        }
        x0Var = x0Var2;
        kotlinx.coroutines.e1 e1VarB2 = kotlinx.coroutines.l.b(x0Var, null, null, new n5(t5Var, null), 3, null);
        t5Var.getClass();
        el0.D(t5Var, null, null, new l5(e1VarB2, t5Var, null), 3, null);
        t5Var.getClass();
        el0.D(t5Var, null, null, new q5(e1VarB2, t5Var, null), 3, null);
        t5Var.getClass();
        kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.e1 e1VarN2 = el0.N(t5Var, kotlinx.coroutines.internal.b0.f293133a, null, new s5(e1VarB2, t5Var, null), 2, null);
        t5Var.getClass();
        el0.D(t5Var, null, null, new m5(e1VarB2, e1VarN2, t5Var, null), 3, null);
        return oh5.f0.f319900a;
    }
}
