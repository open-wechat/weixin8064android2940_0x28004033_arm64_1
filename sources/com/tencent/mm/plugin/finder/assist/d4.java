package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class d4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f96608d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.f0 f96609e;

    /* renamed from: f */
    public final /* synthetic */ Context f96610f;

    /* renamed from: g */
    public final /* synthetic */ int f96611g;

    /* renamed from: h */
    public final /* synthetic */ float f96612h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(kotlin.jvm.internal.f0 f0Var, Context context, int i16, float f16, Continuation continuation) {
        super(2, continuation);
        this.f96609e = f0Var;
        this.f96610f = context;
        this.f96611g = i16;
        this.f96612h = f16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d4(this.f96609e, this.f96610f, this.f96611g, this.f96612h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f96608d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            c4 c4Var = new c4(this.f96609e, this.f96610f, this.f96611g, this.f96612h, null);
            this.f96608d = 1;
            if (kotlinx.coroutines.l.g(f3Var, c4Var, this) == aVar) {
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
