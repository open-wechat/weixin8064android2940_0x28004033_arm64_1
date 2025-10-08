package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class o9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f107701d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s9 f107702e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o9(s9 s9Var, Continuation continuation) {
        super(2, continuation);
        this.f107702e = s9Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o9(this.f107702e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((o9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f107701d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s9 s9Var = this.f107702e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.z0) s9Var.P0(zd2.z0.class)).f444362f;
            n9 n9Var = new n9(s9Var);
            this.f107701d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(n9Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
