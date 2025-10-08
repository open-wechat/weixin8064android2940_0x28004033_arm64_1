package com.tencent.mm.plugin.ringtone.uic;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class z0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f149225d;

    /* renamed from: e */
    public final /* synthetic */ d1 f149226e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(d1 d1Var, Continuation continuation) {
        super(2, continuation);
        this.f149226e = d1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z0(this.f149226e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.j jVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f149225d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            d1 d1Var = this.f149226e;
            AppCompatActivity activity = d1Var.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            vl3.l lVar = ((g) d05.z.f207384a.a(activity).a(g.class)).f149074d;
            if (lVar != null && (jVar = lVar.f384341e) != null) {
                y0 y0Var = new y0(d1Var);
                this.f149225d = 1;
                if (kotlinx.coroutines.flow.p2.k((kotlinx.coroutines.flow.p2) jVar, y0Var, this) == aVar) {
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
