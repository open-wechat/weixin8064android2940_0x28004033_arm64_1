package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class hf extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f126556d;

    /* renamed from: e, reason: collision with root package name */
    public int f126557e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f126558f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ jf f126559g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hf(kotlin.jvm.internal.c0 c0Var, jf jfVar, Continuation continuation) {
        super(2, continuation);
        this.f126558f = c0Var;
        this.f126559g = jfVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new hf(this.f126558f, this.f126559g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((hf) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlin.jvm.internal.c0 c0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f126557e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlin.jvm.internal.c0 c0Var2 = this.f126558f;
            this.f126556d = c0Var2;
            this.f126557e = 1;
            Object objB3 = jf.B3(this.f126559g, this);
            if (objB3 == aVar) {
                return aVar;
            }
            c0Var = c0Var2;
            obj = objB3;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0Var = (kotlin.jvm.internal.c0) this.f126556d;
            ResultKt.throwOnFailure(obj);
        }
        c0Var.f292771d = ((Boolean) obj).booleanValue();
        return oh5.f0.f319900a;
    }
}
