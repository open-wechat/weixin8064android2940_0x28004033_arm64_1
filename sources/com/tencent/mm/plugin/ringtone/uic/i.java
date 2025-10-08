package com.tencent.mm.plugin.ringtone.uic;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.g3;

/* loaded from: classes9.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f149090d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f149091e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(v vVar, Continuation continuation) {
        super(2, continuation);
        this.f149091e = vVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f149091e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((i) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f149090d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            v vVar = this.f149091e;
            AppCompatActivity activity = vVar.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            e3 e3Var = ((z1) d05.z.f207384a.a(activity).a(z1.class)).f149227d.f424733f;
            h hVar = new h(vVar);
            this.f149090d = 1;
            if (((g3) e3Var).a(hVar, this) == aVar) {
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
