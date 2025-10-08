package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ur extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f108589d;

    /* renamed from: e */
    public final /* synthetic */ ks f108590e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ur(ks ksVar, Continuation continuation) {
        super(2, continuation);
        this.f108590e = ksVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ur(this.f108590e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ur) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f108589d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
            Context context = this.f108590e.f107218d.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            this.f108589d = 1;
            if (((dz0.w6) f5Var).lh(context, 2, this) == aVar) {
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
