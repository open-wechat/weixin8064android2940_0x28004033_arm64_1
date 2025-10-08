package com.tencent.mm.plugin.appbrand.report.model;

import com.tencent.mm.plugin.appbrand.jsapi.yd;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import q51.e2;
import q51.n1;

/* loaded from: classes8.dex */
public abstract class e0 {

    /* renamed from: a */
    public static final Set f82844a = new HashSet(Arrays.asList(q51.d.NAME, q51.g.NAME, q51.k.NAME, q51.m.NAME, com.tencent.mm.plugin.appbrand.jsapi.audio.x.NAME, w51.e.NAME, u51.q.NAME, com.tencent.mm.plugin.appbrand.jsapi.audio.a0.NAME, j61.c.NAME, r41.m.NAME, com.tencent.mm.plugin.appbrand.jsapi.audio.c0.NAME, "getCurrentRoute", q51.v.NAME, com.tencent.mm.plugin.appbrand.jsapi.storage.p.NAME, com.tencent.mm.plugin.appbrand.jsapi.storage.v.NAME, "getSystemInfo", "hideToast", n1.NAME, "onAccelerometerChange", "onCompassChange", m51.u.NAME, "onMapRegionChange", "onSocketClose", "onSocketError", "onSocketMessage", "onSocketOpen", w71.q.NAME, w71.p.NAME, w71.o.NAME, "onVideoTimeUpdate", com.tencent.mm.plugin.appbrand.jsapi.audio.k0.NAME, u51.a0.NAME, com.tencent.mm.plugin.appbrand.jsapi.storage.c0.NAME, "reportIDKey", r61.q.NAME, r61.r.NAME, com.tencent.mm.plugin.appbrand.jsapi.storage.j0.NAME, com.tencent.mm.plugin.appbrand.jsapi.storage.k0.NAME, "showModal", "showToast", "syncAudioEvent", r41.y.NAME, e2.NAME, yd.NAME));

    /* renamed from: b */
    public static final ExecutorService f82845b = new z("AppBrandJsApiInvokeReportWorker", 1, 1, new LinkedBlockingDeque());

    /* renamed from: c */
    public static final d0 f82846c = new d0(null);

    /* renamed from: d */
    public static final Pattern f82847d = Pattern.compile(".*\"errMsg\":\"[^:]+:([^\"]+)\".*");

    /* renamed from: e */
    public static boolean f82848e = false;

    public static String a(String str) {
        String strGroup;
        if (x8.K0(str)) {
            return "";
        }
        Matcher matcher = f82847d.matcher(str);
        return (!matcher.matches() || (strGroup = matcher.group(1)) == null) ? "" : strGroup;
    }

    public static int b(String str) {
        if (x8.K0(str) || str.startsWith("ok")) {
            return 1;
        }
        if (str.startsWith("fail cancel")) {
            return 3;
        }
        return str.startsWith("fail") ? 2 : 1;
    }
}
