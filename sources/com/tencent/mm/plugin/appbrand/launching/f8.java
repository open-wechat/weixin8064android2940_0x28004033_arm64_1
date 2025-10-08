package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.IPkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaPluginPkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaRuntimeModulePluginListMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes8.dex */
public final class f8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n8 f79727d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaPkgWrappingInfo f79728e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f79729f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f79730g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f8(n8 n8Var, WxaPkgWrappingInfo wxaPkgWrappingInfo, AtomicReference atomicReference, CountDownLatch countDownLatch) {
        super(1);
        this.f79727d = n8Var;
        this.f79728e = wxaPkgWrappingInfo;
        this.f79729f = atomicReference;
        this.f79730g = countDownLatch;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object next;
        List<IPkgInfo> it = (List) obj;
        kotlin.jvm.internal.o.g(it, "it");
        n8 n8Var = this.f79727d;
        WxaPkgWrappingInfo wxaPkgWrappingInfo = this.f79728e;
        n8Var.getClass();
        for (IPkgInfo iPkgInfo : it) {
            if (iPkgInfo instanceof ModulePkgInfo) {
                Iterator<ModulePkgInfo> it5 = wxaPkgWrappingInfo.iterator();
                while (true) {
                    com.tencent.mm.plugin.appbrand.appcache.ja jaVar = (com.tencent.mm.plugin.appbrand.appcache.ja) it5;
                    if (!jaVar.hasNext()) {
                        next = null;
                        break;
                    }
                    next = jaVar.next();
                    if (kotlin.jvm.internal.o.b(((ModulePkgInfo) next).name, ((ModulePkgInfo) iPkgInfo).name)) {
                        break;
                    }
                }
                kotlin.jvm.internal.o.d(next);
                ModulePkgInfo modulePkgInfo = (ModulePkgInfo) next;
                ModulePkgInfo modulePkgInfo2 = (ModulePkgInfo) iPkgInfo;
                modulePkgInfo.pkgPath = modulePkgInfo2.pkgPath;
                modulePkgInfo.f71012md5 = modulePkgInfo2.f71012md5;
            } else if (iPkgInfo instanceof WxaPluginPkgInfo) {
                WxaRuntimeModulePluginListMap wxaRuntimeModulePluginListMap = wxaPkgWrappingInfo.f71041i;
                kotlin.jvm.internal.o.d(wxaRuntimeModulePluginListMap);
                wxaRuntimeModulePluginListMap.d((WxaPluginPkgInfo) iPkgInfo);
            }
        }
        this.f79729f.set(this.f79728e);
        this.f79730g.countDown();
        return oh5.f0.f319900a;
    }
}
