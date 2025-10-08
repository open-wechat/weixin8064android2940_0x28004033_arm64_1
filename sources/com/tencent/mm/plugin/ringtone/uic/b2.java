package com.tencent.mm.plugin.ringtone.uic;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class b2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f149033d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d2 f149034e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(d2 d2Var, Continuation continuation) {
        super(2, continuation);
        this.f149034e = d2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b2(this.f149034e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f149033d;
        d2 d2Var = this.f149034e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            yl3.u uVarC3 = d2Var.C3();
            AppCompatActivity activity = d2Var.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            int i17 = ((v) d05.z.f207384a.a(activity).a(v.class)).f149168g;
            this.f149033d = 1;
            obj = yl3.i.a(uVarC3, i17, false, false, this, 6, null);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        yl3.j jVar = (yl3.j) obj;
        boolean z16 = jVar.f437680c;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!z16) {
            AppCompatActivity activity2 = d2Var.getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            ((g) d05.z.f207384a.a(activity2).a(g.class)).B3();
            return f0Var;
        }
        AppCompatActivity activity3 = d2Var.getActivity();
        kotlin.jvm.internal.o.g(activity3, "activity");
        d05.z zVar = d05.z.f207384a;
        ((g) zVar.a(activity3).a(g.class)).C3(jVar.f437678a);
        if (!jVar.f437679b) {
            AppCompatActivity activity4 = d2Var.getActivity();
            kotlin.jvm.internal.o.g(activity4, "activity");
            ((g) zVar.a(activity4).a(g.class)).B3();
        }
        return f0Var;
    }
}
