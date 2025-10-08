package com.tencent.mm.plugin.appbrand.page;

import com.tencent.mm.plugin.appbrand.appcache.WxaPluginPkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaRuntimeModulePluginListMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class fb implements hb {

    /* renamed from: a */
    public final a f81526a;

    /* renamed from: b */
    public final WxaRuntimeModulePluginListMap f81527b;

    /* renamed from: c */
    public final String f81528c;

    /* renamed from: d */
    public final oh5.g f81529d;

    /* renamed from: e */
    public final HashSet f81530e;

    public fb(a renderer, WxaRuntimeModulePluginListMap separatedPluginsMap) {
        kotlin.jvm.internal.o.g(renderer, "renderer");
        kotlin.jvm.internal.o.g(separatedPluginsMap, "separatedPluginsMap");
        this.f81526a = renderer;
        this.f81527b = separatedPluginsMap;
        this.f81528c = "Luggage.FULL.IWxaPageSeparatedPluginsInjectHelper.IMPL";
        this.f81529d = oh5.h.a(new eb(this));
        this.f81530e = new HashSet();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.hb
    public void a(String moduleName, boolean z16) {
        kotlin.jvm.internal.o.g(moduleName, "moduleName");
        String str = "injectPlugins moduleName(" + moduleName + ") useLazyCodeLoading(" + z16 + ") hash(" + hashCode() + ')';
        String str2 = this.f81528c;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        WxaRuntimeModulePluginListMap wxaRuntimeModulePluginListMap = this.f81527b;
        List listB = wxaRuntimeModulePluginListMap.b(moduleName);
        if (listB == null) {
            String strI = com.tencent.mm.plugin.appbrand.appstorage.k1.i(moduleName);
            if (kotlin.jvm.internal.o.b(strI, moduleName)) {
                listB = null;
            } else {
                kotlin.jvm.internal.o.d(strI);
                listB = wxaRuntimeModulePluginListMap.b(strI);
            }
        }
        if (listB == null || listB.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "injectPlugins, try with module(" + moduleName + "), get empty pluginList", null);
            return;
        }
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            String strA = com.tencent.mm.plugin.appbrand.appcache.jb.f71222j.a(moduleName, (WxaPluginPkgInfo) it.next());
            a aVar = this.f81526a;
            if (z16) {
                if (((com.tencent.mm.plugin.appbrand.appcache.y3) ((oh5.n) this.f81529d).getValue()).d(strA + "/common.app.js")) {
                    b(aVar, strA + "/common.app.js");
                    b(aVar, strA + "/webview.app.js");
                }
            }
            b(aVar, strA + "/pageframe.js");
        }
    }

    public final void b(a aVar, String str) {
        HashSet hashSet = this.f81530e;
        if (hashSet.contains(str)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f81528c, "inner evaluateScriptFile fileName(" + str + ") hash(" + hashCode() + ')', null);
        aVar.R(str, aVar.Q().a(str));
        hashSet.add(str);
    }
}
