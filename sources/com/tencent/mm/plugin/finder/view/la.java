package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class la extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f124568d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f124569e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f124570f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f124571g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la(kotlin.jvm.internal.f0 f0Var, Context context, float f16, Continuation continuation) {
        super(2, continuation);
        this.f124569e = f0Var;
        this.f124570f = context;
        this.f124571g = f16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new la(this.f124569e, this.f124570f, this.f124571g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((la) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f124568d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            ka kaVar = new ka(this.f124569e, this.f124570f, this.f124571g, null);
            this.f124568d = 1;
            if (kotlinx.coroutines.l.g(f3Var, kaVar, this) == aVar) {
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
