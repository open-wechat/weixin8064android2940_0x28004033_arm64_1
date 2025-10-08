package com.tencent.mm.plugin.appbrand.jsapi.nfc;

/* loaded from: classes8.dex */
public abstract class h extends com.tencent.mm.plugin.appbrand.jsapi.f {

    /* renamed from: g */
    public f f77531g = null;

    public final void C(f fVar, boolean z16) {
        this.f77531g = fVar;
        new JsApiAppBrandNFCBase$CheckIsSupportHCETask(this, z16).d();
    }
}
