package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mm.appbrand.commonjni.buffer.BufferURLManager;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class p0 extends com.tencent.mm.plugin.appbrand.jsruntime.a {

    /* renamed from: b */
    public final /* synthetic */ q0 f29016b;

    public p0(q0 q0Var) {
        this.f29016b = q0Var;
        BufferURLManager bufferURLManager = q0Var.f29023d.f29066f.f28913b;
        com.tencent.mm.appbrand.commonjni.buffer.a aVar = new com.tencent.mm.appbrand.commonjni.buffer.a() { // from class: com.tencent.luggage.sdk.jsapi.component.service.p0$$a
            @Override // com.tencent.mm.appbrand.commonjni.buffer.a
            public final void a(String str) {
                this.f29017a.b(str);
            }
        };
        synchronized (bufferURLManager.f51288b) {
            bufferURLManager.f51288b.add(aVar);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.d1
    public ByteBuffer a(String str) {
        return this.f29016b.f29023d.f29066f.f28913b.c(str);
    }
}
