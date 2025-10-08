package com.tencent.mm.plugin.ringtone.uic;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class i2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f149096d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a3 f149097e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(a3 a3Var, Continuation continuation) {
        super(2, continuation);
        this.f149097e = a3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i2(this.f149097e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f149096d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            a3 a3Var = this.f149097e;
            AppCompatActivity activity = a3Var.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            kotlinx.coroutines.flow.j jVar = ((g) d05.z.f207384a.a(activity).a(g.class)).f149074d.f384341e;
            h2 h2Var = new h2(a3Var);
            this.f149096d = 1;
            kotlinx.coroutines.flow.p2 p2Var = (kotlinx.coroutines.flow.p2) jVar;
            p2Var.getClass();
            if (kotlinx.coroutines.flow.p2.k(p2Var, h2Var, this) == aVar) {
                return aVar;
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
