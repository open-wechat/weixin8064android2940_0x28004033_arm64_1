package com.tencent.mm.plugin.webview.webcompt;

import android.net.Uri;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.appbrand.appcache.u3;
import com.tencent.mm.plugin.appbrand.appcache.v3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes6.dex */
public abstract class a {

    /* renamed from: a */
    public static final HashMap f177548a = new HashMap();

    public static final String a(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        try {
            String host = Uri.parse(str).getHost();
            return host == null ? "unknow" : host;
        } catch (Exception unused) {
            return "unknow";
        }
    }

    public static final int b(u3 u3Var) {
        kotlin.jvm.internal.o.g(u3Var, "<this>");
        HashMap map = f177548a;
        Integer numValueOf = (Integer) map.get(u3Var.b());
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(new lf0.g(v3.a(u3Var, "/meta.json")).optInt(ProviderConstants.API_COLNAME_FEATURE_VERSION));
            int iIntValue = numValueOf.intValue();
            String strB = u3Var.b();
            kotlin.jvm.internal.o.f(strB, "getPkgPath(...)");
            map.put(strB, Integer.valueOf(iIntValue));
            m2.j("pkgVersion", "getPkgVersion pkgPath=" + u3Var.b() + ", pkgVersion=" + iIntValue, null);
        }
        return numValueOf.intValue();
    }

    public static final String c(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        return "'" + ym5.k.a(str) + '\'';
    }
}
