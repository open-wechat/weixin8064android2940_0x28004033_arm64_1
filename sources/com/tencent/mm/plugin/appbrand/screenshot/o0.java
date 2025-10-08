package com.tencent.mm.plugin.appbrand.screenshot;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;

/* loaded from: classes6.dex */
public final class o0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f83399d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f83400e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f83401f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(t0 t0Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f83400e = t0Var;
        this.f83401f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o0(this.f83400e, this.f83401f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f83399d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f83399d = 1;
            if (j1.b(2000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ((ConcurrentHashMap) this.f83400e.f83425a).remove(this.f83401f);
        return oh5.f0.f319900a;
    }
}
