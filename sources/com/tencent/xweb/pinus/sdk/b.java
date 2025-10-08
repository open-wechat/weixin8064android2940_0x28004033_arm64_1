package com.tencent.xweb.pinus.sdk;

import com.tencent.xweb.pinus.PSCoreWrapper;
import gg5.i0;
import gg5.w3;

/* loaded from: classes6.dex */
public class b implements c {

    /* renamed from: a, reason: collision with root package name */
    public final c f204363a;

    public b() {
        PSCoreWrapper pSCoreWrapper = PSCoreWrapper.getInstance();
        if (pSCoreWrapper == null) {
            return;
        }
        try {
            this.f204363a = new d(new i0(pSCoreWrapper.getBridgeClass("CookieManager"), new Class[0]).a(new Object[0]));
        } catch (UnsupportedOperationException e16) {
            w3.d("CookieManager", "ReflectConstructor cookieManager error", e16);
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.c
    public String a(String str) {
        c cVar = this.f204363a;
        return cVar != null ? cVar.a(str) : "";
    }

    @Override // com.tencent.xweb.pinus.sdk.c
    public void b(String str, String str2) {
        c cVar = this.f204363a;
        if (cVar != null) {
            cVar.b(str, str2);
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.c
    public void c() {
        c cVar = this.f204363a;
        if (cVar != null) {
            cVar.c();
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.c
    public void d(boolean z16) {
        c cVar = this.f204363a;
        if (cVar != null) {
            cVar.d(z16);
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.c
    public void e() {
        c cVar = this.f204363a;
        if (cVar != null) {
            cVar.e();
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.c
    public void flush() {
        c cVar = this.f204363a;
        if (cVar != null) {
            cVar.flush();
        }
    }

    public b(Object obj) {
        PSCoreWrapper pSCoreWrapper = PSCoreWrapper.getInstance();
        if (pSCoreWrapper == null) {
            return;
        }
        if (!pSCoreWrapper.getBridgeClass("CookieManager").isInstance(obj)) {
            w3.c("CookieManager", "Object must be an instance of CookieManager");
        } else {
            this.f204363a = new d(obj);
        }
    }
}
