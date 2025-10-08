package com.tencent.mm.pluginsdk.model;

import com.tencent.mm.sdk.platformtools.x3;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;

/* loaded from: classes14.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public static final g0 f179011a = new g0();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f179012b = new HashMap();

    public static void a(g0 g0Var, int i16, String str, long j16, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            j16 = 0;
        }
        g0Var.getClass();
        if (str == null || str.length() == 0) {
            return;
        }
        if (j16 == 0) {
            j16 = System.currentTimeMillis();
        }
        x3.h(new d0(str, i16, j16));
    }

    public static void c(g0 g0Var, int i16, String str, long j16, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            j16 = 0;
        }
        g0Var.getClass();
        if (str == null || str.length() == 0) {
            return;
        }
        if (j16 == 0) {
            j16 = System.currentTimeMillis();
        }
        x3.h(new f0(str, i16, j16));
    }

    public final String b(String url) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(url, "url");
        byte[] bytes = url.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String strG = rj.k.g(bytes);
        kotlin.jvm.internal.o.f(strG, "getMessageDigest(...)");
        return strG;
    }
}
