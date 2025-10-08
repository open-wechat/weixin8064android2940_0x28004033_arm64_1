package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public final class gb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f71163d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jb f71164e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(LinkedList linkedList, jb jbVar) {
        super(0);
        this.f71163d = linkedList;
        this.f71164e = jbVar;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        Object next;
        Iterator it = this.f71163d.iterator();
        jb jbVar = this.f71164e;
        while (it.hasNext()) {
            IPkgInfo iPkgInfo = (IPkgInfo) it.next();
            if (!(iPkgInfo instanceof ModulePkgInfo) && (iPkgInfo instanceof WxaPluginPkgInfo)) {
                WxaRuntimeModulePluginListMap wxaRuntimeModulePluginListMap = jbVar.f71225c.f71041i;
                kotlin.jvm.internal.o.d(wxaRuntimeModulePluginListMap);
                wxaRuntimeModulePluginListMap.d((WxaPluginPkgInfo) iPkgInfo);
                it.remove();
            }
        }
        LinkedList<IPkgInfo> linkedList = this.f71163d;
        jb jbVar2 = this.f71164e;
        for (IPkgInfo iPkgInfo2 : linkedList) {
            kotlin.jvm.internal.o.e(iPkgInfo2, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo");
            ModulePkgInfo modulePkgInfo = (ModulePkgInfo) iPkgInfo2;
            Iterator<ModulePkgInfo> it5 = jbVar2.f71225c.iterator();
            while (true) {
                ja jaVar = (ja) it5;
                if (!jaVar.hasNext()) {
                    next = null;
                    break;
                }
                next = jaVar.next();
                if (kotlin.jvm.internal.o.b(((ModulePkgInfo) next).name, modulePkgInfo.name)) {
                    break;
                }
            }
            kotlin.jvm.internal.o.d(next);
            ModulePkgInfo modulePkgInfo2 = (ModulePkgInfo) next;
            modulePkgInfo2.pkgPath = modulePkgInfo.pkgPath;
            modulePkgInfo2.f71012md5 = modulePkgInfo.f71012md5;
            jb.b(jbVar2, modulePkgInfo);
            WxaRuntimeModulePluginListMap wxaRuntimeModulePluginListMap2 = jbVar2.f71225c.f71041i;
            if (wxaRuntimeModulePluginListMap2 != null) {
                String name = modulePkgInfo.name;
                kotlin.jvm.internal.o.f(name, "name");
                List<WxaPluginPkgInfo> listB = wxaRuntimeModulePluginListMap2.b(name);
                if (listB != null) {
                    for (WxaPluginPkgInfo wxaPluginPkgInfo : listB) {
                        String name2 = modulePkgInfo.name;
                        kotlin.jvm.internal.o.f(name2, "name");
                        jb.m(jbVar2, name2, wxaPluginPkgInfo);
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
