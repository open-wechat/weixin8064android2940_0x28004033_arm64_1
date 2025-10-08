package com.tencent.mm.plugin.appbrand.utils;

import com.tencent.mapsdk.internal.rv;
import java.io.UnsupportedEncodingException;

/* loaded from: classes.dex */
public abstract class i1 {
    public static final String a(String str) throws UnsupportedEncodingException {
        kotlin.jvm.internal.o.g(str, "<this>");
        if (str.length() > 1024) {
            str = str.substring(0, 1024);
            kotlin.jvm.internal.o.f(str, "substring(...)");
        }
        if (!wk5.n0.y(str, ",", false)) {
            return str;
        }
        String strB = eo.r0.b(str, rv.f32703b);
        return strB == null ? "" : strB;
    }
}
