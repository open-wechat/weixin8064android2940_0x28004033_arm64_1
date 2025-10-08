package com.tencent.mm.plugin.appbrand.launching;

import android.util.ArrayMap;
import android.util.Log;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaRuntimeModulePluginListMap;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionModuleInfo;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaWidgetInfo;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import wq4.u20;

/* loaded from: classes8.dex */
public abstract class n8 implements x5, w5, z6 {

    /* renamed from: d, reason: collision with root package name */
    public final String f79934d;

    /* renamed from: e, reason: collision with root package name */
    public final int f79935e;

    /* renamed from: f, reason: collision with root package name */
    public final int f79936f;

    /* renamed from: g, reason: collision with root package name */
    public final String f79937g;

    /* renamed from: h, reason: collision with root package name */
    public final String f79938h;

    /* renamed from: i, reason: collision with root package name */
    public WxaAttributes$WxaVersionInfo f79939i;

    /* renamed from: m, reason: collision with root package name */
    public final ICommLibReader f79940m;

    /* renamed from: n, reason: collision with root package name */
    public final QualitySession f79941n;

    /* renamed from: o, reason: collision with root package name */
    public final u20 f79942o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f79943p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f79944q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f79945r;

    public n8(String appId, int i16, int i17, String str, String str2, WxaAttributes$WxaVersionInfo versionInfo, ICommLibReader iCommLibReader, QualitySession reportQualitySession, u20 cgiCommRequestSource) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(versionInfo, "versionInfo");
        kotlin.jvm.internal.o.g(reportQualitySession, "reportQualitySession");
        kotlin.jvm.internal.o.g(cgiCommRequestSource, "cgiCommRequestSource");
        this.f79934d = appId;
        this.f79935e = i16;
        this.f79936f = i17;
        this.f79937g = str;
        this.f79938h = str2;
        this.f79939i = versionInfo;
        this.f79940m = iCommLibReader;
        this.f79941n = reportQualitySession;
        this.f79942o = cgiCommRequestSource;
        this.f79943p = true;
    }

    public final void a() {
        int i16 = this.f79935e;
        b(i16 == 1 ? com.tencent.mm.plugin.appbrand.utils.s0.b(R.string.f46163ne, new Object[0]) : com.tencent.mm.plugin.appbrand.utils.s0.b(R.string.f46225pb, com.tencent.mm.plugin.appbrand.appcache.p.a(i16)));
    }

    public void b(String str) {
        if (this.f79943p) {
            eb.b(str, this);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LaunchCheckPkgHandlerSeparatedPluginsCompatible", "silent toast:error=" + str + ", stack=" + Log.getStackTraceString(new Throwable()), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.util.LinkedList] */
    @Override // java.util.concurrent.Callable
    public Object call() {
        ?? D;
        WxaAttributes$WxaVersionModuleInfo wxaAttributes$WxaVersionModuleInfo;
        Object next;
        WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfoA;
        int i16 = this.f79935e;
        boolean zA = com.tencent.mm.plugin.appbrand.appcache.g0.a(i16);
        String str = this.f79934d;
        if (zA && this.f79939i.f73023d != 0) {
            String strX0 = ((a5) com.tencent.mm.plugin.appbrand.app.h9.Ma(a5.class)).x0(str, i16);
            if (strX0 == null || (wxaAttributes$WxaVersionInfoA = h21.d5.a(strX0)) == null) {
                a();
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LaunchCheckPkgHandlerSeparatedPluginsCompatible", "call() parse extInfoJson failed with appId[" + str + "] versionType[" + i16 + ']', null);
                return null;
            }
            this.f79939i = wxaAttributes$WxaVersionInfoA;
        }
        WxaPkgWrappingInfo wxaPkgWrappingInfo = new WxaPkgWrappingInfo();
        WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo = this.f79939i;
        wxaPkgWrappingInfo.pkgVersion = wxaAttributes$WxaVersionInfo.f73023d;
        wxaPkgWrappingInfo.f71036d = i16;
        wxaPkgWrappingInfo.f71012md5 = wxaAttributes$WxaVersionInfo.f73026g;
        wxaPkgWrappingInfo.f71041i = new WxaRuntimeModulePluginListMap();
        e8 e8Var = e8.f79710a;
        WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo2 = this.f79939i;
        Map mapB = e8Var.b(wxaAttributes$WxaVersionInfo2, str, e8Var.a(str, i16, wxaAttributes$WxaVersionInfo2.f73023d));
        for (Map.Entry entry : ((ArrayMap) mapB).entrySet()) {
            kotlin.jvm.internal.o.g(entry, "<this>");
            String moduleName = (String) entry.getKey();
            WxaAttributes$WxaWidgetInfo wxaAttributes$WxaWidgetInfo = (WxaAttributes$WxaWidgetInfo) entry.getValue();
            if (!kotlin.jvm.internal.o.b(ModulePkgInfo.MAIN_MODULE_NAME, moduleName)) {
                LinkedList linkedList = wxaPkgWrappingInfo.f71039g;
                ModulePkgInfo modulePkgInfo = new ModulePkgInfo();
                List moduleList = this.f79939i.f73031o;
                kotlin.jvm.internal.o.f(moduleList, "moduleList");
                Iterator it = moduleList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(moduleName, ((WxaAttributes$WxaVersionModuleInfo) next).f73043d)) {
                        break;
                    }
                }
                kotlin.jvm.internal.o.d(next);
                WxaAttributes$WxaVersionModuleInfo wxaAttributes$WxaVersionModuleInfo2 = (WxaAttributes$WxaVersionModuleInfo) next;
                modulePkgInfo.name = moduleName;
                modulePkgInfo.f71012md5 = wxaAttributes$WxaWidgetInfo.f73054e;
                modulePkgInfo.independent = wxaAttributes$WxaVersionModuleInfo2.f73045f;
                modulePkgInfo.aliases = wxaAttributes$WxaVersionModuleInfo2.f73047h;
                modulePkgInfo.pkgVersion = this.f79939i.f73023d;
                linkedList.add(modulePkgInfo);
            }
            List list = wxaAttributes$WxaWidgetInfo.f73055f;
            if (!(list == null || list.isEmpty())) {
                WxaRuntimeModulePluginListMap wxaRuntimeModulePluginListMap = wxaPkgWrappingInfo.f71041i;
                kotlin.jvm.internal.o.d(wxaRuntimeModulePluginListMap);
                List listB = r4.b(wxaAttributes$WxaWidgetInfo.f73055f);
                kotlin.jvm.internal.o.g(moduleName, "moduleName");
                if (listB != null && !listB.isEmpty()) {
                    wxaRuntimeModulePluginListMap.f71043d.put(new com.tencent.mm.plugin.appbrand.appcache.ta(moduleName), listB);
                }
            }
        }
        WxaRuntimeModulePluginListMap wxaRuntimeModulePluginListMap2 = wxaPkgWrappingInfo.f71041i;
        if (wxaRuntimeModulePluginListMap2 != null) {
            wxaRuntimeModulePluginListMap2.e();
        }
        boolean zA2 = h21.r2.a(this.f79936f);
        String str2 = this.f79937g;
        if (zA2) {
            if (str2 != null && str2.startsWith("__wx__")) {
                return wxaPkgWrappingInfo;
            }
        }
        WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo3 = this.f79939i;
        if (!wxaAttributes$WxaVersionInfo3.f73032p || com.tencent.mm.sdk.platformtools.x8.L0(wxaAttributes$WxaVersionInfo3.f73031o)) {
            D = ph5.c0.d(ModulePkgInfo.MAIN_MODULE_NAME);
        } else {
            D = new LinkedList();
            String strA = ue.a0.a(com.tencent.mm.plugin.appbrand.appstorage.k1.i(str2));
            if (strA == null || strA.length() == 0) {
                String str3 = this.f79938h;
                if (str3 == null || str3.length() == 0) {
                    str3 = this.f79939i.f73033q;
                }
                String str4 = str3;
                if (str4 == null || str4.length() == 0) {
                    wxaAttributes$WxaVersionModuleInfo = null;
                } else {
                    List moduleList2 = this.f79939i.f73031o;
                    kotlin.jvm.internal.o.f(moduleList2, "moduleList");
                    wxaAttributes$WxaVersionModuleInfo = (WxaAttributes$WxaVersionModuleInfo) da1.h0.b(moduleList2, str4, "LaunchCheckPkgHandlerSeparatedPluginsCompatible for module appId:" + str + " versionType:" + i16, false, 4, null);
                }
            } else {
                List moduleList3 = this.f79939i.f73031o;
                kotlin.jvm.internal.o.f(moduleList3, "moduleList");
                wxaAttributes$WxaVersionModuleInfo = (WxaAttributes$WxaVersionModuleInfo) da1.h0.b(moduleList3, strA, "LaunchCheckPkgHandlerSeparatedPluginsCompatible for path appId:" + str + " versionType:" + i16, false, 4, null);
            }
            if (wxaAttributes$WxaVersionModuleInfo != null) {
                D.add(wxaAttributes$WxaVersionModuleInfo.f73043d);
            }
            if (!kotlin.jvm.internal.o.b(wxaAttributes$WxaVersionModuleInfo != null ? wxaAttributes$WxaVersionModuleInfo.f73043d : null, ModulePkgInfo.MAIN_MODULE_NAME)) {
                if (!(wxaAttributes$WxaVersionModuleInfo != null && wxaAttributes$WxaVersionModuleInfo.f73045f)) {
                    D.add(ModulePkgInfo.MAIN_MODULE_NAME);
                }
            }
        }
        List list2 = D;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LaunchCheckPkgHandlerSeparatedPluginsCompatible", "call() appId:" + str + ", versionType:" + i16 + ", will request (" + ym5.l.h(list2, ",") + ") for path:" + str2, null);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference = new AtomicReference();
        StringBuilder sb6 = new StringBuilder("MicroMsg.LaunchCheckPkgHandlerSeparatedPluginsCompatible[");
        sb6.append(str);
        sb6.append('|');
        sb6.append(i16);
        sb6.append(']');
        ah0.v.L(sb6.toString(), false, new j8(this, list2, mapB, wxaPkgWrappingInfo, atomicReference, countDownLatch), 2, null);
        try {
            countDownLatch.await();
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LaunchCheckPkgHandlerSeparatedPluginsCompatible", "await semaphore failed with appId(" + str + ") versionType(" + i16 + ')', null);
        }
        return (WxaPkgWrappingInfo) atomicReference.get();
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.z6
    public boolean d() {
        return this.f79943p;
    }
}
