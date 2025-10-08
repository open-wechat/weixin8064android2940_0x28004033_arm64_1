package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class y1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f113672d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f2 f113673e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(m82.h hVar, Continuation continuation, f2 f2Var) {
        super(2, continuation);
        this.f113672d = hVar;
        this.f113673e = f2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y1(this.f113672d, continuation, this.f113673e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y1 y1Var = (y1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        y1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Context context = this.f113673e.f111741a;
        tw4.u7.g(context, context.getResources().getString(R.string.f49147k22));
        return oh5.f0.f319900a;
    }
}
