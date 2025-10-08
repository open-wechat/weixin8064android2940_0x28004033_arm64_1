package com.tencent.mm.plugin.appbrand.jsapi.wccoin;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class c implements af4.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f78832a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BuyWCCoinResult f78833b;

    public c(d dVar, BuyWCCoinResult buyWCCoinResult) {
        this.f78832a = dVar;
        this.f78833b = buyWCCoinResult;
    }

    @Override // af4.o
    public void a(int i16, int i17, String errorMsg) {
        kotlin.jvm.internal.o.g(errorMsg, "errorMsg");
        d dVar = this.f78832a;
        m2.j(dVar.TAG, "onFailed,errorType:%s,errorCode:%s, msg:%s", Integer.valueOf(i16), Integer.valueOf(i17), errorMsg);
        BuyWCCoinResult buyWCCoinResult = this.f78833b;
        if (i17 == -3) {
            d.e(buyWCCoinResult, dVar);
        } else {
            d.f(buyWCCoinResult, dVar);
        }
    }

    @Override // af4.o
    public void onSuccess(Object obj) {
        d dVar = this.f78832a;
        m2.j(dVar.TAG, oa.b.SUCCESS, null);
        d.g(this.f78833b, dVar);
    }
}
