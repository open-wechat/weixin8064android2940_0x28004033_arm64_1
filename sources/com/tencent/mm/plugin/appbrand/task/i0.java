package com.tencent.mm.plugin.appbrand.task;

import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandClearCookiesMessage;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f83831d;

    /* renamed from: e, reason: collision with root package name */
    public int f83832e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f83833f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(j jVar, Continuation continuation) {
        super(2, continuation);
        this.f83833f = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i0(this.f83833f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f83832e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            j jVar = this.f83833f;
            this.f83831d = jVar;
            this.f83832e = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            jVar.p(new AppBrandClearCookiesMessage(""), new h0(rVar));
            if (rVar.i() == aVar) {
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
