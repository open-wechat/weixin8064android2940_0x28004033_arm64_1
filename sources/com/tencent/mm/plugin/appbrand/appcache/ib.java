package com.tencent.mm.plugin.appbrand.appcache;

import android.util.ArrayMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class ib extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jb f71208d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib(jb jbVar) {
        super(0);
        this.f71208d = jbVar;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        boolean zHasNext;
        boolean zHasNext2;
        ModulePkgInfo modulePkgInfo;
        List<WxaPluginPkgInfo> listB;
        ModulePkgInfo modulePkgInfo2;
        jb jbVar = this.f71208d;
        jbVar.f71225c.g(jbVar.f71224b);
        WxaRuntimeModulePluginListMap wxaRuntimeModulePluginListMap = this.f71208d.f71225c.f71041i;
        if (wxaRuntimeModulePluginListMap != null) {
            wxaRuntimeModulePluginListMap.e();
        }
        jb jbVar2 = this.f71208d;
        ArrayMap arrayMap = new ArrayMap(this.f71208d.f71225c.f71039g.size() + 1);
        WxaPkgWrappingInfo wxaPkgWrappingInfo = this.f71208d.f71225c;
        wxaPkgWrappingInfo.getClass();
        boolean z16 = false;
        boolean z17 = false;
        Iterator it = null;
        while (true) {
            if (z17) {
                if (it == null) {
                    it = wxaPkgWrappingInfo.f71039g.iterator();
                }
                zHasNext = it.hasNext();
            } else {
                zHasNext = true;
            }
            if (!zHasNext) {
                break;
            }
            if (z17) {
                modulePkgInfo2 = (ModulePkgInfo) it.next();
            } else {
                modulePkgInfo2 = wxaPkgWrappingInfo;
                z17 = true;
            }
            arrayMap.put(modulePkgInfo2.name, modulePkgInfo2);
        }
        jbVar2.getClass();
        WxaPkgWrappingInfo wxaPkgWrappingInfo2 = this.f71208d.f71225c;
        wxaPkgWrappingInfo2.getClass();
        Iterator it5 = null;
        while (true) {
            if (z16) {
                if (it5 == null) {
                    it5 = wxaPkgWrappingInfo2.f71039g.iterator();
                }
                zHasNext2 = it5.hasNext();
            } else {
                zHasNext2 = true;
            }
            if (!zHasNext2) {
                return oh5.f0.f319900a;
            }
            if (z16) {
                modulePkgInfo = (ModulePkgInfo) it5.next();
            } else {
                modulePkgInfo = wxaPkgWrappingInfo2;
                z16 = true;
            }
            if (com.tencent.mm.vfs.w6.k(modulePkgInfo.pkgPath)) {
                jb.b(this.f71208d, modulePkgInfo);
                WxaRuntimeModulePluginListMap wxaRuntimeModulePluginListMap2 = this.f71208d.f71225c.f71041i;
                if (wxaRuntimeModulePluginListMap2 != null) {
                    String name = modulePkgInfo.name;
                    kotlin.jvm.internal.o.f(name, "name");
                    listB = wxaRuntimeModulePluginListMap2.b(name);
                } else {
                    listB = null;
                }
                if (listB == null) {
                    listB = ph5.p0.f327427d;
                }
                for (WxaPluginPkgInfo wxaPluginPkgInfo : listB) {
                    jb jbVar3 = this.f71208d;
                    String name2 = modulePkgInfo.name;
                    kotlin.jvm.internal.o.f(name2, "name");
                    jb.m(jbVar3, name2, wxaPluginPkgInfo);
                }
            }
        }
    }
}
