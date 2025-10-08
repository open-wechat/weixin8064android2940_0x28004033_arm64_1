package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mm.appbrand.commonjni.AppBrandCommonBindingJni;
import com.tencent.mm.appbrand.commonjni.buffer.BufferURLManager;

/* loaded from: classes8.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final AppBrandCommonBindingJni f28912a;

    /* renamed from: b, reason: collision with root package name */
    public final BufferURLManager f28913b;

    public static final class a {
        static {
            c cVar = new c();
            ek.d.f221829a = cVar;
            ek.h.f221830a = new d();
            cVar.loadLibrary("wxa-runtime-binding");
        }

        private a() {
        }

        public static void a() {
        }
    }

    public e(ek.a aVar) {
        a();
        this.f28912a = new AppBrandCommonBindingJni(aVar);
        this.f28913b = new BufferURLManager();
    }

    public static void a() {
        a.a();
    }
}
