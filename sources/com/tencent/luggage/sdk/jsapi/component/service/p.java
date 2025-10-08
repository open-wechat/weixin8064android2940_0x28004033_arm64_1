package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mars.cdn.CronetLogic;

/* loaded from: classes8.dex */
public class p implements CronetLogic.CronetTaskNetworkStateCallback {

    /* renamed from: a */
    public final /* synthetic */ n f29015a;

    public p(n nVar) {
        this.f29015a = nVar;
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskNetworkStateCallback
    public void onNetWeakChange(boolean z16) {
        x61.b.x(this.f29015a.F(), z16);
    }
}
