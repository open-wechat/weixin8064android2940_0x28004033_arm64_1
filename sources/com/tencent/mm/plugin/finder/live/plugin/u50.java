package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Handler;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class u50 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w50 f108496d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f108497e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u50(w50 w50Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f108496d = w50Var;
        this.f108497e = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u50(this.f108496d, this.f108497e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u50) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        w50 w50Var = this.f108496d;
        boolean z16 = ((zd2.d4) w50Var.P0(zd2.d4.class)).f443700p0;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!z16) {
            return f0Var;
        }
        w50Var.N = this.f108497e;
        Runnable runnable = w50Var.R;
        Handler handler = w50Var.Q;
        if (runnable != null) {
            handler.removeCallbacks(runnable);
            w50Var.R = null;
        }
        l50 l50Var = new l50(w50Var);
        w50Var.R = l50Var;
        handler.postDelayed(l50Var, 200L);
        return f0Var;
    }
}
