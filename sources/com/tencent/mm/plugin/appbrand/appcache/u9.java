package com.tencent.mm.plugin.appbrand.appcache;

import android.text.TextUtils;
import android.util.Log;
import android.webkit.URLUtil;
import android.webkit.WebResourceResponse;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class u9 implements a4, xa {

    /* renamed from: f */
    public static final Map f71589f = new HashMap();

    /* renamed from: a */
    public final y3 f71590a;

    /* renamed from: b */
    public final String f71591b;

    /* renamed from: c */
    public final AppBrandRuntime f71592c;

    /* renamed from: d */
    public final LinkedList f71593d;

    /* renamed from: e */
    public final boolean f71594e;

    public u9(AppBrandRuntime appBrandRuntime) {
        this.f71594e = false;
        String str = appBrandRuntime.f70470m;
        this.f71591b = str;
        this.f71592c = appBrandRuntime;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkgRuntimeReader", "<init> appId[%s] sysConfig.class[%s], stacktrace=%s", str, appBrandRuntime.i0().getClass().getName(), Log.getStackTraceString(new Throwable()));
        this.f71593d = new LinkedList();
        g("__plugin__/");
        g(WxaPluginPkgInfo.PREFIX_EXTENDED);
        jb jbVar = new jb(new kb(appBrandRuntime), this);
        this.f71590a = jbVar;
        jbVar.j();
        this.f71594e = true;
    }

    public static boolean m(AppBrandRuntime appBrandRuntime) {
        a4 a4Var;
        Map map = f71589f;
        synchronized (map) {
            a4Var = (a4) ((HashMap) map).remove(appBrandRuntime);
        }
        if (a4Var == null) {
            return false;
        }
        a4Var.close();
        return true;
    }

    public static boolean n(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || URLUtil.isAboutUrl(str)) {
            return true;
        }
        return (!com.tencent.mm.sdk.platformtools.x8.K0(str) && (URLUtil.isHttpsUrl(str) || URLUtil.isHttpUrl(str))) || URLUtil.isFileUrl(str);
    }

    public static a4 o(AppBrandRuntime appBrandRuntime, boolean z16) {
        a4 u9Var;
        if (appBrandRuntime == null || appBrandRuntime.q0()) {
            return z3.f71687a;
        }
        if (appBrandRuntime.i0() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkgRuntimeReader", "obtainReader with runtime(%s) sysConfig(NULL), stack=%s", appBrandRuntime.f70470m, Log.getStackTraceString(new Throwable()));
            return z3.f71687a;
        }
        Map map = f71589f;
        synchronized (map) {
            u9Var = (a4) ((HashMap) map).get(appBrandRuntime);
            if (u9Var == null || z16) {
                if (z16) {
                    m(appBrandRuntime);
                }
                u9Var = new u9(appBrandRuntime);
                ((HashMap) map).put(appBrandRuntime, u9Var);
            }
        }
        return u9Var;
    }

    public static String p(AppBrandRuntime appBrandRuntime, String str) {
        String str2 = (String) o(appBrandRuntime, false).h(str, String.class);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        return str2 == null ? "" : str2;
    }

    public static InputStream q(AppBrandRuntime appBrandRuntime, String str) {
        return (InputStream) o(appBrandRuntime, false).h(str, InputStream.class);
    }

    public static WebResourceResponse r(AppBrandRuntime appBrandRuntime, String str) {
        return (WebResourceResponse) o(appBrandRuntime, false).h(str, WebResourceResponse.class);
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.y3
    public List a() {
        return ((jb) this.f71590a).a();
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.xa
    public void b(String str, h8 h8Var) {
        this.f71592c.c1(!this.f71594e, str, h8Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.y3
    public final boolean c(String str, boolean z16) {
        try {
            return ((jb) this.f71590a).c(k(str), z16);
        } catch (IllegalArgumentException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkgRuntimeReader", "canAccessFile, appId:%s, url:%s, checkCorrectReqURL get exception:%s", this.f71591b, str, e16);
            return false;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.y3
    public void close() {
        ((jb) this.f71590a).close();
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.y3
    public boolean d(String str) {
        return c(str, false);
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.y3
    public List e() {
        return ((jb) this.f71590a).e();
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.y3
    public List f() {
        return ((jb) this.f71590a).f();
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.a4
    public void g(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f71593d.add(str);
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.a4
    public Object h(String str, Class cls) throws IOException {
        Object objA = null;
        try {
            String strK = k(str);
            long jCurrentTimeMillis = System.currentTimeMillis();
            InputStream inputStreamI = i(strK);
            String str2 = this.f71591b;
            int iAvailable = -1;
            if (inputStreamI != null) {
                try {
                    iAvailable = inputStreamI.available();
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkgRuntimeReader", "openRead, appId = %s, reqURL = %s, access stream.available e = %s", str2, strK, e16);
                }
                objA = ((q9) ((HashMap) p9.f71327a).get(cls)).a(strK, inputStreamI);
            }
            Object[] objArr = new Object[6];
            objArr[0] = str2;
            objArr[1] = strK;
            objArr[2] = Boolean.valueOf(objA == null);
            objArr[3] = cls.getName();
            objArr[4] = Integer.valueOf(iAvailable);
            objArr[5] = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkgRuntimeReader", "openRead, appId = %s, reqURL = %s, null(%B), type = %s, length = %d, cost = %dms", objArr);
        } catch (IllegalArgumentException unused) {
        }
        return objA;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.y3
    public final InputStream i(String str) {
        try {
            return ((jb) this.f71590a).i(k(str));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.y3
    public void j() {
        this.f71590a.j();
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.a4
    public String k(String str) {
        Iterator it = this.f71593d.iterator();
        while (it.hasNext()) {
            if (str.startsWith((String) it.next())) {
                return str;
            }
        }
        if (n(str)) {
            throw new IllegalArgumentException("Invalid URL");
        }
        String strB = com.tencent.mm.plugin.appbrand.appstorage.k1.b(str, true);
        return strB.startsWith("/__APP__") ? com.tencent.mm.plugin.appbrand.appstorage.k1.b(strB.substring(8), true) : strB;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.y3
    public h8 l(String str) {
        try {
            return ((jb) this.f71590a).l(k(str));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.y3
    public x3 openReadPartialInfo(String str) {
        try {
            return ((jb) this.f71590a).openReadPartialInfo(k(str));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
