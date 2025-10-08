package com.tencent.mm.plugin.appbrand.jsapi.auth;

/* loaded from: classes6.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f74958d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(d2 d2Var) {
        super(1);
        this.f74958d = d2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        i90.z0 it = (i90.z0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.j("JsApiGetPhoneNumberForFakeNative", "requestTicket: " + it, null);
        this.f74958d.finishProcess(new JsApiGetPhoneNumberForFakeNative$GetPhoneNumResponse(it.f268550c, it.f268548a, it.f268549b));
        return oh5.f0.f319900a;
    }
}
