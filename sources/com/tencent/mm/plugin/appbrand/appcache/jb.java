package com.tencent.mm.plugin.appbrand.appcache;

import android.util.Log;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes8.dex */
public final class jb implements y3 {

    /* renamed from: j */
    public static final va f71222j = new va(null);

    /* renamed from: a */
    public final xa f71223a;

    /* renamed from: b */
    public final String f71224b;

    /* renamed from: c */
    public final WxaPkgWrappingInfo f71225c;

    /* renamed from: d */
    public final h21.n0 f71226d;

    /* renamed from: e */
    public final ConcurrentHashMap f71227e;

    /* renamed from: f */
    public final ConcurrentHashMap f71228f;

    /* renamed from: g */
    public boolean f71229g;

    /* renamed from: h */
    public volatile boolean f71230h;

    /* renamed from: i */
    public final ReentrantReadWriteLock f71231i;

    public jb(wa rt5, xa xaVar) {
        kotlin.jvm.internal.o.g(rt5, "rt");
        this.f71223a = xaVar;
        this.f71224b = rt5.getAppId();
        WxaPkgWrappingInfo wxaPkgWrappingInfoC = rt5.c();
        this.f71225c = wxaPkgWrappingInfoC;
        this.f71227e = new ConcurrentHashMap();
        this.f71228f = new ConcurrentHashMap(100);
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.WxaRuntimePkgMergeDirReader", "<init> appId:" + rt5.getAppId() + ", pkg:" + wxaPkgWrappingInfoC + ", hash:" + hashCode(), null);
        if (rt5.a()) {
            h21.n0 n0Var = new h21.n0();
            rt5.b(n0Var);
            this.f71226d = n0Var;
        } else {
            this.f71226d = null;
        }
        this.f71231i = new ReentrantReadWriteLock();
    }

    public static final void b(jb jbVar, ModulePkgInfo modulePkgInfo) {
        jbVar.getClass();
        String name = modulePkgInfo.name;
        kotlin.jvm.internal.o.f(name, "name");
        h8 h8VarN = jbVar.n(name, new cb(modulePkgInfo));
        kotlin.jvm.internal.o.d(h8VarN);
        bb bbVar = new bb(jbVar, modulePkgInfo);
        ConcurrentHashMap concurrentHashMap = jbVar.f71228f;
        String name2 = modulePkgInfo.name;
        kotlin.jvm.internal.o.f(name2, "name");
        x3 x3Var = new x3();
        x3Var.f71639d = h8VarN;
        x3Var.f71640e = h8VarN.b();
        x3Var.f71641f = modulePkgInfo.name;
        bbVar.invoke(x3Var);
        concurrentHashMap.put(name2, x3Var);
        for (WxaPkg$Info wxaPkg$Info : h8VarN.j()) {
            String fileName = wxaPkg$Info.f71029e;
            kotlin.jvm.internal.o.f(fileName, "fileName");
            x3 x3Var2 = new x3();
            x3Var2.f71639d = h8VarN;
            x3Var2.f71640e = h8VarN.b();
            x3Var2.f71641f = wxaPkg$Info.f71029e;
            x3Var2.f71642g = wxaPkg$Info.f71030f;
            x3Var2.f71643h = wxaPkg$Info.f71031g;
            bbVar.invoke(x3Var2);
            concurrentHashMap.put(fileName, x3Var2);
        }
    }

    public static final void m(jb jbVar, String str, WxaPluginPkgInfo wxaPluginPkgInfo) throws Throwable {
        String strSubstring;
        jbVar.getClass();
        va vaVar = f71222j;
        String pluginAccessPrefix = vaVar.a(str, wxaPluginPkgInfo);
        if (jbVar.f71228f.get(pluginAccessPrefix) != null) {
            return;
        }
        String provider = wxaPluginPkgInfo.provider;
        kotlin.jvm.internal.o.f(provider, "provider");
        h8 h8VarN = jbVar.n(provider, new eb(wxaPluginPkgInfo));
        kotlin.jvm.internal.o.d(h8VarN);
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (com.tencent.mm.sdk.platformtools.m2.g() <= 1) {
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.WxaRuntimePkgMergeDirReader", "guardedMergePlugin hostModule:" + str + ", accessPrefix:" + pluginAccessPrefix + ", files:" + ph5.n0.e0(new LinkedList(h8VarN.f71183h.keySet()), " , ", "{", "}", 0, null, null, 56, null), null);
            StringBuilder sb6 = new StringBuilder("guardedMergePlugin hostModule:");
            sb6.append(str);
            sb6.append(", accessPrefix:");
            sb6.append(pluginAccessPrefix);
            sb6.append(", json:");
            InputStream inputStreamC = h8VarN.c("/plugin.json");
            sb6.append(inputStreamC == null ? null : wm5.d.d(inputStreamC, StandardCharsets.UTF_8));
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.WxaRuntimePkgMergeDirReader", sb6.toString(), null);
            StringBuilder sb7 = new StringBuilder("guardedMergePlugin hostModule:");
            sb7.append(str);
            sb7.append(", accessPrefix:");
            sb7.append(pluginAccessPrefix);
            sb7.append(", darkmode-json:");
            InputStream inputStreamC2 = h8VarN.c("/plugin-darkmode.json");
            sb7.append(inputStreamC2 == null ? null : wm5.d.d(inputStreamC2, StandardCharsets.UTF_8));
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.WxaRuntimePkgMergeDirReader", sb7.toString(), null);
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.WxaRuntimePkgMergeDirReader", "guardedMergePlugin hostModule:" + str + ", accessPrefix:" + pluginAccessPrefix + ", stack:" + Log.getStackTraceString(new Throwable()), null);
        }
        db dbVar = new db(wxaPluginPkgInfo);
        ConcurrentHashMap concurrentHashMap = jbVar.f71228f;
        x3 x3Var = new x3();
        x3Var.f71639d = h8VarN;
        x3Var.f71640e = h8VarN.b();
        dbVar.invoke(x3Var);
        concurrentHashMap.put(pluginAccessPrefix, x3Var);
        String str3 = wxaPluginPkgInfo.prefixPath;
        if (str3 == null || str3.length() == 0) {
            strSubstring = pluginAccessPrefix.substring(0, pluginAccessPrefix.length() - vaVar.b(wxaPluginPkgInfo).length());
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        } else {
            strSubstring = pluginAccessPrefix;
        }
        if (wk5.n0.B(strSubstring, '/', false, 2, null)) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        }
        for (WxaPkg$Info wxaPkg$Info : h8VarN.j()) {
            String str4 = strSubstring + com.tencent.mm.plugin.appbrand.appstorage.k1.b(wxaPkg$Info.f71029e, false);
            ConcurrentHashMap concurrentHashMap2 = jbVar.f71228f;
            x3 x3Var2 = new x3();
            x3Var2.f71639d = h8VarN;
            x3Var2.f71640e = h8VarN.b();
            x3Var2.f71641f = wxaPkg$Info.f71029e;
            x3Var2.f71642g = wxaPkg$Info.f71030f;
            x3Var2.f71643h = wxaPkg$Info.f71031g;
            dbVar.invoke(x3Var2);
            concurrentHashMap2.put(str4, x3Var2);
        }
        h21.n0 n0Var = jbVar.f71226d;
        if (n0Var != null) {
            kotlin.jvm.internal.o.g(pluginAccessPrefix, "pluginAccessPrefix");
            synchronized (n0Var.f258256d) {
                n0Var.f258256d.add(pluginAccessPrefix);
                h21.r rVar = n0Var.f258257e;
                if (rVar == null) {
                    return;
                }
                y3 y3Var = n0Var.f258258f;
                if (y3Var == null) {
                    kotlin.jvm.internal.o.o("mPkgFileReader");
                    throw null;
                }
                n0Var.a(rVar, y3Var, pluginAccessPrefix);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.y3
    public List a() {
        LinkedList moduleList = this.f71225c.f71039g;
        kotlin.jvm.internal.o.f(moduleList, "moduleList");
        return moduleList;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.y3
    public boolean c(String str, boolean z16) {
        boolean z17 = openReadPartialInfo(str) != null;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.WxaRuntimePkgMergeDirReader", "canAccessFile appId:" + this.f71224b + ", url:" + str + ", ret:" + z17 + ", hash:" + hashCode(), null);
        }
        return z17;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.y3
    public void close() {
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.WxaRuntimePkgMergeDirReader", "close, appId:" + this.f71224b + ", hash:" + hashCode(), null);
        p(new ya(this));
        this.f71230h = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.y3
    public boolean d(String str) {
        return openReadPartialInfo(str) != null;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.y3
    public List e() {
        return (List) o(new fb(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.y3
    public List f() {
        return (List) o(new ab(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.y3
    public InputStream i(String str) {
        x3 x3VarOpenReadPartialInfo = openReadPartialInfo(str);
        if (x3VarOpenReadPartialInfo != null) {
            return x3VarOpenReadPartialInfo.f71639d.c(x3VarOpenReadPartialInfo.f71641f);
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.y3
    public void j() {
        if (this.f71229g) {
            return;
        }
        p(new ib(this));
        this.f71229g = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.y3
    public h8 l(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return (h8) o(new za(this, str));
    }

    public final h8 n(String str, di5.a aVar) {
        xa xaVar;
        ConcurrentHashMap concurrentHashMap = this.f71227e;
        h8 h8Var = (h8) concurrentHashMap.get(str);
        if (h8Var != null) {
            return h8Var;
        }
        h8 h8Var2 = (h8) aVar.invoke();
        if (h8Var2 == null) {
            return null;
        }
        boolean zA = h8Var2.a();
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.WxaRuntimePkgMergeDirReader", "guardedObtainPkgInstance, appId:" + this.f71224b + ", name:" + str + ", pkgInnerVersion:" + h8Var2.q() + ", ok:" + zA, null);
        if (!zA && (xaVar = this.f71223a) != null) {
            xaVar.b(str, h8Var2);
        }
        concurrentHashMap.put(str, h8Var2);
        return h8Var2;
    }

    public final Object o(di5.a aVar) {
        ReentrantReadWriteLock.ReadLock lock = this.f71231i.readLock();
        lock.lock();
        try {
            return aVar.invoke();
        } finally {
            lock.unlock();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.y3
    public x3 openReadPartialInfo(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return (x3) o(new hb(this, str));
    }

    public final Object p(di5.a aVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f71231i;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i16 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i17 = 0; i17 < readHoldCount; i17++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            return aVar.invoke();
        } finally {
            while (i16 < readHoldCount) {
                lock.lock();
                i16++;
            }
            writeLock.unlock();
        }
    }
}
