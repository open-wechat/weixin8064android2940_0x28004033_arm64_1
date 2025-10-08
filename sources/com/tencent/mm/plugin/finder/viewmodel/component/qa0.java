package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class qa0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f127495d;

    /* renamed from: e */
    public final /* synthetic */ ib0 f127496e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa0(ib0 ib0Var, Continuation continuation) {
        super(2, continuation);
        this.f127496e = ib0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new qa0(this.f127496e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((qa0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.j jVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f127495d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q80.a1 a1Var = (q80.a1) bv4.n0.c(q80.a1.class);
            ib0 ib0Var = this.f127496e;
            AppCompatActivity activity = ib0Var.getActivity();
            ((p80.m0) a1Var).getClass();
            kotlin.jvm.internal.o.g(activity, "activity");
            Object objA = d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.ringtone.uic.g.class);
            kotlin.jvm.internal.o.f(objA, "get(...)");
            vl3.l lVar = ((com.tencent.mm.plugin.ringtone.uic.g) ((q80.q0) objA)).f149074d;
            if (lVar != null && (jVar = lVar.f384341e) != null) {
                pa0 pa0Var = new pa0(ib0Var);
                this.f127495d = 1;
                if (kotlinx.coroutines.flow.p2.k((kotlinx.coroutines.flow.p2) jVar, pa0Var, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
