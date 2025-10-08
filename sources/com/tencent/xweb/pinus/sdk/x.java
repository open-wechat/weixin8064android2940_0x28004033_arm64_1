package com.tencent.xweb.pinus.sdk;

import com.tencent.xweb.pinus.PSCoreWrapper;
import gg5.w3;

/* loaded from: classes6.dex */
public class x implements y {

    /* renamed from: a, reason: collision with root package name */
    public final y f204491a;

    public x(Object obj) {
        PSCoreWrapper pSCoreWrapper = PSCoreWrapper.getInstance();
        if (pSCoreWrapper == null) {
            this.f204491a = null;
        } else if (pSCoreWrapper.getBridgeClass("WebStorageAdapter").isInstance(obj)) {
            this.f204491a = new z(obj);
        } else {
            w3.c("WebStorage", "Object must be an instance of WebStorageAdapter");
            this.f204491a = null;
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.y
    public void a() {
        y yVar = this.f204491a;
        if (yVar != null) {
            ((z) yVar).a();
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.y
    public void b(String str) {
        y yVar = this.f204491a;
        if (yVar != null) {
            ((z) yVar).b(str);
        }
    }
}
