package com.tencent.mm.feature.appbrand.support;

import com.tencent.luggage.sdk.launching.OnWXAppResultXPCWrapper;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.plugin.appbrand.event.StartActivityFromAppBrandEvent;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f61997d;

    /* renamed from: e, reason: collision with root package name */
    public Object f61998e;

    /* renamed from: f, reason: collision with root package name */
    public int f61999f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ yr.b f62000g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ StartActivityFromAppBrandEvent f62001h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f62002i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(yr.b bVar, StartActivityFromAppBrandEvent startActivityFromAppBrandEvent, kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        super(2, continuation);
        this.f62000g = bVar;
        this.f62001h = startActivityFromAppBrandEvent;
        this.f62002i = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f62000g, this.f62001h, this.f62002i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f61999f;
        kotlin.jvm.internal.c0 c0Var = this.f62002i;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            yr.b bVar = this.f62000g;
            boolean zB = kotlin.jvm.internal.o.b(bVar.getF61934d(), a3.f181961b);
            StartActivityFromAppBrandEvent startActivityFromAppBrandEvent = this.f62001h;
            if (zB) {
                startActivityFromAppBrandEvent.e();
                if (startActivityFromAppBrandEvent.f73595h) {
                    c0Var.f292771d = true;
                }
            } else if (bVar.a()) {
                this.f61997d = bVar;
                this.f61998e = startActivityFromAppBrandEvent;
                this.f61999f = 1;
                th5.n nVar = new th5.n(uh5.f.b(this));
                String f61934d = bVar.getF61934d();
                kotlin.jvm.internal.o.f(f61934d, "processName(...)");
                com.tencent.mm.ipcinvoker.f.a(f61934d, new OnWXAppResultXPCWrapper.SafeParcelableWrapper(startActivityFromAppBrandEvent), o.f61992d, new p(nVar));
                obj = nVar.a();
                if (obj == aVar) {
                    return aVar;
                }
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (((IPCBoolean) obj).f64400d) {
            c0Var.f292771d = true;
        }
        return oh5.f0.f319900a;
    }
}
