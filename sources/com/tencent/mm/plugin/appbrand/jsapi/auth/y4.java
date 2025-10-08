package com.tencent.mm.plugin.appbrand.jsapi.auth;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class y4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f75334d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f75335e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75336f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f75337g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4(String str, com.tencent.mm.plugin.appbrand.y yVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f75335e = str;
        this.f75336f = yVar;
        this.f75337g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y4(this.f75335e, this.f75336f, this.f75337g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f75334d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.f75335e;
                String appId = this.f75336f.getAppId();
                kotlin.jvm.internal.o.f(appId, "getAppId(...)");
                zl1.j jVar = new zl1.j(str, appId, this.f75337g);
                this.f75334d = 1;
                if (jVar.e(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (zl1.f unused) {
        }
        return oh5.f0.f319900a;
    }
}
