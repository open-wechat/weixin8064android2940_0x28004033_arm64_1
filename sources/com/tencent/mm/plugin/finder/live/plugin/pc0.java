package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class pc0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f107825d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f107826e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ uc0 f107827f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc0(uc0 uc0Var, Continuation continuation) {
        super(2, continuation);
        this.f107827f = uc0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        pc0 pc0Var = new pc0(this.f107827f, continuation);
        pc0Var.f107826e = obj;
        return pc0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((pc0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.x0 x0Var;
        kotlinx.coroutines.x0 x0Var2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f107825d;
        uc0 uc0Var = this.f107827f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var3 = (kotlinx.coroutines.x0) this.f107826e;
            Integer num = uc0Var.X().f355589n;
            if (num == null || num.intValue() <= 0) {
                x0Var = x0Var3;
                kotlinx.coroutines.e1 e1VarB = kotlinx.coroutines.l.b(x0Var, null, null, new oc0(uc0Var, null), 3, null);
                uc0Var.getClass();
                el0.D(uc0Var, null, null, new mc0(e1VarB, uc0Var, null), 3, null);
                uc0Var.getClass();
                el0.D(uc0Var, null, null, new rc0(e1VarB, uc0Var, null), 3, null);
                uc0Var.getClass();
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                kotlinx.coroutines.e1 e1VarN = el0.N(uc0Var, kotlinx.coroutines.internal.b0.f293133a, null, new tc0(e1VarB, uc0Var, null), 2, null);
                uc0Var.getClass();
                el0.D(uc0Var, null, null, new nc0(e1VarB, e1VarN, uc0Var, null), 3, null);
                return oh5.f0.f319900a;
            }
            long jIntValue = num.intValue();
            this.f107826e = x0Var3;
            this.f107825d = 1;
            if (kotlinx.coroutines.j1.b(jIntValue, this) == aVar) {
                return aVar;
            }
            x0Var2 = x0Var3;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var2 = (kotlinx.coroutines.x0) this.f107826e;
            ResultKt.throwOnFailure(obj);
        }
        x0Var = x0Var2;
        kotlinx.coroutines.e1 e1VarB2 = kotlinx.coroutines.l.b(x0Var, null, null, new oc0(uc0Var, null), 3, null);
        uc0Var.getClass();
        el0.D(uc0Var, null, null, new mc0(e1VarB2, uc0Var, null), 3, null);
        uc0Var.getClass();
        el0.D(uc0Var, null, null, new rc0(e1VarB2, uc0Var, null), 3, null);
        uc0Var.getClass();
        kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.e1 e1VarN2 = el0.N(uc0Var, kotlinx.coroutines.internal.b0.f293133a, null, new tc0(e1VarB2, uc0Var, null), 2, null);
        uc0Var.getClass();
        el0.D(uc0Var, null, null, new nc0(e1VarB2, e1VarN2, uc0Var, null), 3, null);
        return oh5.f0.f319900a;
    }
}
