package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class ea0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f106490d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ za0 f106491e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea0(za0 za0Var, Continuation continuation) {
        super(2, continuation);
        this.f106491e = za0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ea0(this.f106491e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ea0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f106490d;
        za0 za0Var = this.f106491e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            za0Var.v1();
            this.f106490d = 1;
            if (kotlinx.coroutines.j1.b(5000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        za0Var.L1(true);
        return oh5.f0.f319900a;
    }
}
