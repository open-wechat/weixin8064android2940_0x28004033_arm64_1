package com.tencent.mm.plugin.appbrand.launch.magicbrush_frame;

import com.tencent.mm.plugin.appbrand.appcache.IPkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaPluginPkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaRuntimeModulePluginListMap;
import com.tencent.mm.plugin.appbrand.appcache.ja;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;

/* loaded from: classes8.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b91.s f79384d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f79385e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(b91.s sVar, kotlinx.coroutines.q qVar) {
        super(1);
        this.f79384d = sVar;
        this.f79385e = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object next;
        List<IPkgInfo> it = (List) obj;
        kotlin.jvm.internal.o.g(it, "it");
        b91.t tVar = (b91.t) this.f79384d;
        tVar.getClass();
        WxaPkgWrappingInfo wxaPkgWrappingInfo = tVar.f13213a;
        for (IPkgInfo iPkgInfo : it) {
            if (iPkgInfo instanceof ModulePkgInfo) {
                Iterator<ModulePkgInfo> it5 = wxaPkgWrappingInfo.iterator();
                while (true) {
                    ja jaVar = (ja) it5;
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
        kotlinx.coroutines.q qVar = this.f79385e;
        Result.Companion companion = Result.INSTANCE;
        ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(((b91.t) this.f79384d).f13213a));
        return oh5.f0.f319900a;
    }
}
