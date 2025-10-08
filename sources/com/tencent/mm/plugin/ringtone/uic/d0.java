package com.tencent.mm.plugin.ringtone.uic;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.g3;

/* loaded from: classes9.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f149047d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f149048e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(v0 v0Var, Continuation continuation) {
        super(2, continuation);
        this.f149048e = v0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f149048e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        e3 e3Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f149047d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            v0 v0Var = this.f149048e;
            AppCompatActivity activity = v0Var.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            wl3.j jVar = ((b0) d05.z.f207384a.a(activity).a(b0.class)).f149030g;
            if (jVar == null || (e3Var = jVar.f393478h) == null) {
                return oh5.f0.f319900a;
            }
            c0 c0Var = new c0(v0Var);
            this.f149047d = 1;
            if (((g3) e3Var).a(c0Var, this) == aVar) {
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
