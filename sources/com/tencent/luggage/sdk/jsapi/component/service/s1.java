package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.udr.api.WxUdrResource;

/* loaded from: classes6.dex */
public abstract class s1 {

    /* renamed from: a, reason: collision with root package name */
    public static final r1 f29035a = new r1(null);

    public static final String a(String libName) {
        kotlin.jvm.internal.o.g(libName, "libName");
        if (kotlin.jvm.internal.o.b("FLAVOR_RED", com.tencent.mm.sdk.platformtools.z.f182636u.a("FEATURE_ID"))) {
            String str = (String) p1.f29019b.get(libName);
            if (!(str == null || str.length() == 0)) {
                return a3.f181960a.getApplicationInfo().nativeLibraryDir + '/' + str;
            }
        } else {
            WxUdrResource wxUdrResourceMa = ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma("ilinkres_ae0cf48a", libName);
            if (wxUdrResourceMa != null) {
                return wxUdrResourceMa.getPath();
            }
        }
        return null;
    }
}
