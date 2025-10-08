package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionModuleInfo;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import wq4.af5;
import wq4.as4;
import wq4.gz4;
import wq4.l53;
import wq4.u20;

/* loaded from: classes8.dex */
public final class j8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n8 f79828d;

    /* renamed from: e */
    public final /* synthetic */ List f79829e;

    /* renamed from: f */
    public final /* synthetic */ Map f79830f;

    /* renamed from: g */
    public final /* synthetic */ WxaPkgWrappingInfo f79831g;

    /* renamed from: h */
    public final /* synthetic */ AtomicReference f79832h;

    /* renamed from: i */
    public final /* synthetic */ CountDownLatch f79833i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8(n8 n8Var, List list, Map map, WxaPkgWrappingInfo wxaPkgWrappingInfo, AtomicReference atomicReference, CountDownLatch countDownLatch) {
        super(0);
        this.f79828d = n8Var;
        this.f79829e = list;
        this.f79830f = map;
        this.f79831g = wxaPkgWrappingInfo;
        this.f79832h = atomicReference;
        this.f79833i = countDownLatch;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        boolean z16;
        com.tencent.mm.modelbase.f fVar;
        gz4 gz4Var;
        n8 n8Var = this.f79828d;
        String instanceId = n8Var.f79941n.f83042d;
        kotlin.jvm.internal.o.f(instanceId, "instanceId");
        he.c cVarB = he.d.f260741a.b(instanceId, false);
        if (cVarB != null) {
            he.b bVar = (he.b) cVarB.f260739a.get(1);
            if (bVar == null) {
                bVar = null;
            }
            if (bVar != null && (fVar = (com.tencent.mm.modelbase.f) bVar.a(100)) != null && (gz4Var = (gz4) fVar.f66523d) != null) {
                HashMap map = new HashMap();
                LinkedList<as4> package_info_list = gz4Var.f400422f;
                kotlin.jvm.internal.o.f(package_info_list, "package_info_list");
                for (as4 as4Var : package_info_list) {
                    if (!as4Var.f395090m) {
                        x6 x6Var = new x6();
                        String appid = as4Var.f395084d;
                        kotlin.jvm.internal.o.f(appid, "appid");
                        x6Var.f80500d = appid;
                        x6Var.f80501e = as4Var.f395085e;
                        x6Var.f80502f = as4Var.f395086f;
                        x6Var.f80503g = 0;
                        x6Var.f80504h = as4Var.f395087g;
                        x6Var.f80506m = as4Var.f395092o;
                        l53[] l53VarArr = (l53[]) map.get(x6Var);
                        if (l53VarArr == null) {
                            l53VarArr = new l53[3];
                            map.put(x6Var, l53VarArr);
                        }
                        l53 l53Var = new l53();
                        l53Var.f403751e = as4Var.f395088h;
                        l53Var.f403752f = as4Var.f395089i;
                        af5 af5Var = new af5();
                        l53Var.f403757n = af5Var;
                        af5Var.f394743d = as4Var.f395084d;
                        af5Var.f394745f = as4Var.f395085e;
                        af5Var.f394746g = as4Var.f395086f;
                        af5Var.f394747h = 0;
                        if (as4Var.f395091n) {
                            l53Var.f403755i = false;
                            l53Var.f403756m = true;
                            l53VarArr[1] = l53Var;
                        } else {
                            l53Var.f403755i = false;
                            l53Var.f403756m = false;
                            l53VarArr[0] = l53Var;
                        }
                    }
                }
                if (map.size() > 0) {
                    v5 v5Var = v5.f80390a;
                    for (Map.Entry entry : map.entrySet()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.GetPkgDownloadUrlUnifiedCgiRouter", "addPreGetDownloadUrlResult " + entry.getKey() + " -> " + ((Object[]) entry.getValue()).length, null);
                    }
                    v5.f80391b.putAll(map);
                    cVarB.f260740b.add(new p7(map));
                }
            }
        }
        u3 u3Var = u3.f80354a;
        String str2 = n8Var.f79934d;
        WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo = n8Var.f79939i;
        int i16 = n8Var.f79935e;
        List list = this.f79829e;
        Map map2 = this.f79830f;
        QualitySession qualitySession = n8Var.f79941n;
        WxaPkgWrappingInfo wxaPkgWrappingInfo = this.f79831g;
        AtomicReference atomicReference = this.f79832h;
        CountDownLatch countDownLatch = this.f79833i;
        f8 f8Var = new f8(n8Var, wxaPkgWrappingInfo, atomicReference, countDownLatch);
        g8 g8Var = new g8(n8Var);
        h8 h8Var = new h8(n8Var, countDownLatch);
        boolean z17 = n8Var.f79944q;
        p5 p5Var = p5.f80007b;
        ICommLibReader iCommLibReader = n8Var.f79940m;
        int i17 = n8Var.f79936f;
        boolean z18 = z17 || !p5Var.a(h21.r2.a(i17), iCommLibReader);
        u20 u20Var = n8Var.f79942o;
        boolean z19 = u20Var.f411238e;
        i8 i8Var = new i8(n8Var);
        QualitySession reportQualitySession = n8Var.f79941n;
        kotlin.jvm.internal.o.g(reportQualitySession, "reportQualitySession");
        u20 u20Var2 = new u20();
        u20Var2.f411237d = reportQualitySession.f83046h;
        u20Var2.f411238e = z19;
        u20Var2.f411239f = 1;
        u3Var.a(str2, wxaAttributes$WxaVersionInfo, i16, list, map2, qualitySession, f8Var, g8Var, (28672 & 256) != 0 ? p3.f80004d : h8Var, z18, u20Var, (28672 & 2048) != 0 ? null : reportQualitySession.f83045g == 1004 ? new w7(true, reportQualitySession, u20Var2, i8Var) : new b8(reportQualitySession, u20Var2, i8Var), (28672 & 4096) != 0 ? null : null, (28672 & 8192) != 0 ? null : null, (28672 & 16384) != 0 ? null : null);
        Map map3 = this.f79830f;
        StringBuilder sb6 = new StringBuilder("parallel: [");
        String str3 = n8Var.f79934d;
        sb6.append(str3);
        sb6.append("]: start...");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LaunchCheckPkgHandlerSeparatedPluginsCompatible", sb6.toString(), null);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_appbrand_parallel_download_subpackage, 0) != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LaunchCheckPkgHandlerSeparatedPluginsCompatible", "parallel: [" + str3 + "]: x config, fast return", null);
        } else {
            ArrayList arrayList = new ArrayList();
            List<WxaAttributes$WxaVersionModuleInfo> list2 = n8Var.f79939i.f73031o;
            if (list2 == null) {
                list2 = ph5.p0.f327427d;
            }
            for (WxaAttributes$WxaVersionModuleInfo wxaAttributes$WxaVersionModuleInfo : list2) {
                if (wxaAttributes$WxaVersionModuleInfo != null && wxaAttributes$WxaVersionModuleInfo.f73052p) {
                    String name = wxaAttributes$WxaVersionModuleInfo.f73043d;
                    kotlin.jvm.internal.o.f(name, "name");
                    arrayList.add(name);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LaunchCheckPkgHandlerSeparatedPluginsCompatible", "parallel: [" + str3 + "]: collect : " + ph5.n0.e0(arrayList, null, null, null, 0, null, null, 63, null), null);
            if (arrayList.size() > 0) {
                String str4 = n8Var.f79934d;
                WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo2 = n8Var.f79939i;
                int i18 = n8Var.f79935e;
                QualitySession qualitySession2 = n8Var.f79941n;
                k8 k8Var = new k8(n8Var, arrayList);
                l8 l8Var = l8.f79889d;
                m8 m8Var = new m8(n8Var, arrayList);
                if (n8Var.f79944q) {
                    str = "MicroMsg.LaunchCheckPkgHandlerSeparatedPluginsCompatible";
                } else {
                    str = "MicroMsg.LaunchCheckPkgHandlerSeparatedPluginsCompatible";
                    if (p5Var.a(h21.r2.a(i17), iCommLibReader)) {
                        z16 = false;
                    }
                    u3Var.a(str4, wxaAttributes$WxaVersionInfo2, i18, arrayList, map3, qualitySession2, k8Var, l8Var, (28672 & 256) != 0 ? p3.f80004d : m8Var, z16, n8Var.f79942o, (28672 & 2048) != 0 ? null : null, (28672 & 4096) != 0 ? null : null, (28672 & 8192) != 0 ? null : null, (28672 & 16384) != 0 ? null : null);
                }
                z16 = true;
                u3Var.a(str4, wxaAttributes$WxaVersionInfo2, i18, arrayList, map3, qualitySession2, k8Var, l8Var, (28672 & 256) != 0 ? p3.f80004d : m8Var, z16, n8Var.f79942o, (28672 & 2048) != 0 ? null : null, (28672 & 4096) != 0 ? null : null, (28672 & 8192) != 0 ? null : null, (28672 & 16384) != 0 ? null : null);
            } else {
                str = "MicroMsg.LaunchCheckPkgHandlerSeparatedPluginsCompatible";
            }
            com.tencent.mm.sdk.platformtools.m2.j(str, "parallel: [" + str3 + "]: done", null);
        }
        return oh5.f0.f319900a;
    }
}
