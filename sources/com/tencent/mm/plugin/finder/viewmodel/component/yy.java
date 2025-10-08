package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class yy extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ry f128430d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f128431e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f128432f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f128433g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yy(ry ryVar, Context context, int i16, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f128430d = ryVar;
        this.f128431e = context;
        this.f128432f = i16;
        this.f128433g = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new yy(this.f128430d, this.f128431e, this.f128432f, this.f128433g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        yy yyVar = (yy) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        yyVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ry ryVar = this.f128430d;
        if (ryVar.f127708c) {
            az azVar = az.f125793a;
            ah0.v.V(new xy(ryVar, this.f128431e, this.f128432f));
        } else {
            this.f128433g.invoke();
        }
        return oh5.f0.f319900a;
    }
}
