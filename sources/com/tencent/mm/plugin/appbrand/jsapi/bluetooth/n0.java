package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class n0 implements k41.d {

    /* renamed from: a */
    public final /* synthetic */ w0 f75585a;

    /* renamed from: b */
    public final /* synthetic */ String f75586b;

    public n0(w0 w0Var, String str) {
        this.f75585a = w0Var;
        this.f75586b = str;
    }

    @Override // k41.d
    public final void a(k41.m mVar) {
        m2.j(this.f75585a.f75620e, "closeAllConnection, deviceId: " + this.f75586b + ", result: " + mVar, null);
    }
}
