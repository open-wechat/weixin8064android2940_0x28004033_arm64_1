package com.tencent.mm.plugin.appbrand.task;

import com.tencent.luggage.sdk.processes.LuggageServiceType;
import com.tencent.mm.plugin.appbrand.backgroundrunning.service.AppBrandForegroundNotificationService;
import com.tencent.mm.plugin.appbrand.backgroundrunning.service.AppBrandForegroundNotificationService1;
import com.tencent.mm.plugin.appbrand.backgroundrunning.service.AppBrandForegroundNotificationService2;
import com.tencent.mm.plugin.appbrand.backgroundrunning.service.AppBrandForegroundNotificationService3;
import com.tencent.mm.plugin.appbrand.backgroundrunning.service.AppBrandForegroundNotificationService4;
import com.tencent.mm.plugin.appbrand.keepalive.AppBrandKeepAliveService;
import com.tencent.mm.plugin.appbrand.keepalive.AppBrandKeepAliveService1;
import com.tencent.mm.plugin.appbrand.keepalive.AppBrandKeepAliveService2;
import com.tencent.mm.plugin.appbrand.keepalive.AppBrandKeepAliveService3;
import com.tencent.mm.plugin.appbrand.keepalive.AppBrandKeepAliveService4;
import com.tencent.mm.plugin.appbrand.loading.AppBrandProcessTriggerService0;
import com.tencent.mm.plugin.appbrand.loading.AppBrandProcessTriggerService1;
import com.tencent.mm.plugin.appbrand.loading.AppBrandProcessTriggerService2;
import com.tencent.mm.plugin.appbrand.loading.AppBrandProcessTriggerService3;
import com.tencent.mm.plugin.appbrand.loading.AppBrandProcessTriggerService4;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPluginUI;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPluginUI1;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPluginUI2;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPluginUI3;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPluginUI4;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPreLoadingUI;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPreLoadingUI1;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPreLoadingUI2;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPreLoadingUI3;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPreLoadingUI4;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI00;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI01;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI02;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI03;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI04;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI1;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI2;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI3;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI4;
import com.tencent.mm.plugin.appbrand.ui.s7;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class x0 extends s0 {

    /* renamed from: n, reason: collision with root package name */
    public static final String f84002n = a3.f181961b + ":appbrand0";

    @Override // com.tencent.mm.plugin.appbrand.task.s0
    public j F(LuggageServiceType serviceType) {
        kotlin.jvm.internal.o.g(serviceType, "serviceType");
        int iOrdinal = serviceType.ordinal();
        if (iOrdinal == 0) {
            return super.F(serviceType);
        }
        if (iOrdinal != 1) {
            return null;
        }
        if (K(LuggageServiceType.f29143f)) {
            m2.j("MicroMsg.AppBrandSingleProcessManager", "tryPreloadNextTaskProcess serviceType = [" + serviceType + "] reachedMaxLimit", null);
            return null;
        }
        List listK = k();
        ArrayList<j> arrayList = new ArrayList();
        for (Object obj : listK) {
            j jVar = (j) obj;
            if (jVar.u(LuggageServiceType.f29143f) && !kotlin.jvm.internal.o.b(f84002n, jVar.i())) {
                arrayList.add(obj);
            }
        }
        for (j jVar2 : arrayList) {
            if ((jVar2.k() && jVar2.l()) || jVar2.k()) {
                return jVar2;
            }
        }
        return (j) ph5.n0.V(arrayList);
    }

    public final void P(ArrayList arrayList) {
        kotlin.jvm.internal.o.g(arrayList, "<this>");
        l[] lVarArr = {new l(AppBrandUI1.class, AppBrandPluginUI1.class, AppBrandKeepAliveService1.class, AppBrandForegroundNotificationService1.class, AppBrandProcessTriggerService1.class, AppBrandPreLoadingUI1.class), new l(AppBrandUI2.class, AppBrandPluginUI2.class, AppBrandKeepAliveService2.class, AppBrandForegroundNotificationService2.class, AppBrandProcessTriggerService2.class, AppBrandPreLoadingUI2.class), new l(AppBrandUI3.class, AppBrandPluginUI3.class, AppBrandKeepAliveService3.class, AppBrandForegroundNotificationService3.class, AppBrandProcessTriggerService3.class, AppBrandPreLoadingUI3.class), new l(AppBrandUI4.class, AppBrandPluginUI4.class, AppBrandKeepAliveService4.class, AppBrandForegroundNotificationService4.class, AppBrandProcessTriggerService4.class, AppBrandPreLoadingUI4.class), new l(AppBrandUI.class, AppBrandPluginUI.class, AppBrandKeepAliveService.class, AppBrandForegroundNotificationService.class, AppBrandProcessTriggerService0.class, AppBrandPreLoadingUI.class)};
        int iH = v0.h();
        if (iH >= 1) {
            arrayList.add(lVarArr[0]);
        }
        if (iH >= 2) {
            arrayList.add(lVarArr[1]);
        }
        if (iH >= 3) {
            arrayList.add(lVarArr[2]);
        }
        if (iH >= 4) {
            arrayList.add(lVarArr[3]);
        }
        if (iH >= 5) {
            arrayList.add(lVarArr[4]);
        }
    }

    @Override // com.tencent.luggage.sdk.processes.r
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public j[] o() {
        ArrayList arrayListD = ph5.c0.d(new j(AppBrandUI00.class, AppBrandPluginUI.class, AppBrandKeepAliveService.class, AppBrandForegroundNotificationService.class, AppBrandProcessTriggerService0.class, AppBrandPreLoadingUI.class), new j(AppBrandUI01.class, AppBrandPluginUI.class, AppBrandKeepAliveService.class, AppBrandForegroundNotificationService.class, AppBrandProcessTriggerService0.class, AppBrandPreLoadingUI.class), new j(AppBrandUI02.class, AppBrandPluginUI.class, AppBrandKeepAliveService.class, AppBrandForegroundNotificationService.class, AppBrandProcessTriggerService0.class, AppBrandPreLoadingUI.class), new j(AppBrandUI03.class, AppBrandPluginUI.class, AppBrandKeepAliveService.class, AppBrandForegroundNotificationService.class, AppBrandProcessTriggerService0.class, AppBrandPreLoadingUI.class), new j(AppBrandUI04.class, AppBrandPluginUI.class, AppBrandKeepAliveService.class, AppBrandForegroundNotificationService.class, AppBrandProcessTriggerService0.class, AppBrandPreLoadingUI.class));
        Iterator it = arrayListD.iterator();
        while (it.hasNext()) {
            ((j) it.next()).t(LuggageServiceType.f29142e);
        }
        P(arrayListD);
        if (s7.a()) {
            arrayListD.add(arrayListD.size(), new m());
        }
        return (j[]) arrayListD.toArray(new j[0]);
    }
}
