package com.tencent.mm.plugin.ringtone.uic;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.g3;

/* loaded from: classes9.dex */
public final class l0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f149110d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f149111e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(v0 v0Var, Continuation continuation) {
        super(2, continuation);
        this.f149111e = v0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l0(this.f149111e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        e3 e3Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f149110d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            v0 v0Var = this.f149111e;
            AppCompatActivity activity = v0Var.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            xl3.o oVar = ((z1) d05.z.f207384a.a(activity).a(z1.class)).f149227d;
            if (oVar == null || (e3Var = oVar.f424733f) == null) {
                return oh5.f0.f319900a;
            }
            k0 k0Var = new k0(v0Var);
            this.f149110d = 1;
            if (((g3) e3Var).a(k0Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
