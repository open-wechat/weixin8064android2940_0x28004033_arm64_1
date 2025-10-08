package com.tencent.mm.plugin.finder.assist;

import android.content.res.Resources;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class a4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StringBuilder f96514d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f96515e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pp2.p f96516f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Integer f96517g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(StringBuilder sb6, kotlin.jvm.internal.f0 f0Var, pp2.p pVar, Integer num, Continuation continuation) {
        super(2, continuation);
        this.f96514d = sb6;
        this.f96515e = f0Var;
        this.f96516f = pVar;
        this.f96517g = num;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a4(this.f96514d, this.f96515e, this.f96516f, this.f96517g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        a4 a4Var = (a4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f96514d.append("get max words(" + Thread.currentThread() + "),");
        g4 g4Var = g4.f96694a;
        Integer num = this.f96517g;
        pp2.p pVar = this.f96516f;
        int iA = g4Var.a(pVar, num);
        kotlin.jvm.internal.f0 f0Var = this.f96515e;
        f0Var.f292775d = iA;
        ((ConcurrentHashMap) ((oh5.n) g4.f96695b).getValue()).put(pVar, new Integer(f0Var.f292775d));
        return oh5.f0.f319900a;
    }
}
