package com.tencent.mm.plugin.appbrand.utils;

import com.tencent.cso.CsoLoader;

/* loaded from: classes.dex */
public final class o3 implements fb.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f85273a;

    public o3(String str) {
        this.f85273a = str;
    }

    @Override // fb.c
    public void load(String libName) {
        kotlin.jvm.internal.o.g(libName, "libName");
        if (kotlin.jvm.internal.o.b(libName, "luggage_trace")) {
            StringBuilder sb6 = new StringBuilder("load ");
            String str = this.f85273a;
            sb6.append(str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageTraceBooter", sb6.toString(), null);
            CsoLoader.g(str);
        }
    }
}
