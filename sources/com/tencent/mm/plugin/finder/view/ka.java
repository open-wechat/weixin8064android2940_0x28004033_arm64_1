package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ka extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f124485d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f124486e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f124487f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka(kotlin.jvm.internal.f0 f0Var, Context context, float f16, Continuation continuation) {
        super(2, continuation);
        this.f124485d = f0Var;
        this.f124486e = context;
        this.f124487f = f16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ka(this.f124485d, this.f124486e, this.f124487f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ka kaVar = (ka) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        kaVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f124485d.f292775d = FinderHomeTabRedDotTipsBubbleView.f123358h.b(this.f124486e, this.f124487f);
        return oh5.f0.f319900a;
    }
}
