package com.tencent.mm.plugin.ringtone.uic;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class q1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f149130d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x1 f149131e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(x1 x1Var, Continuation continuation) {
        super(2, continuation);
        this.f149131e = x1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q1(this.f149131e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f149130d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x1 x1Var = this.f149131e;
            yl3.z zVar = (yl3.z) ((oh5.n) x1Var.f149209f).getValue();
            AppCompatActivity activity = x1Var.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            int i17 = ((v) d05.z.f207384a.a(activity).a(v.class)).f149168g;
            this.f149130d = 1;
            if (zVar.b(i17, true, true, this) == aVar) {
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
