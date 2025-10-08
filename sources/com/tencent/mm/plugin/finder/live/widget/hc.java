package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class hc extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f111970d;

    /* renamed from: e */
    public final /* synthetic */ View f111971e;

    /* renamed from: f */
    public final /* synthetic */ ic f111972f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc(View view, ic icVar, Continuation continuation) {
        super(2, continuation);
        this.f111971e = view;
        this.f111972f = icVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        hc hcVar = new hc(this.f111971e, this.f111972f, continuation);
        hcVar.f111970d = obj;
        return hcVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((hc) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f111970d;
        View view = this.f111971e;
        boolean zIsShown = view.isShown();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (zIsShown && kotlinx.coroutines.y0.h(x0Var)) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            ic icVar = this.f111972f;
            icVar.f112077g = kotlinx.coroutines.l.b(x0Var, f3Var, null, new gc(icVar, view, null), 2, null);
        }
        return f0Var;
    }
}
