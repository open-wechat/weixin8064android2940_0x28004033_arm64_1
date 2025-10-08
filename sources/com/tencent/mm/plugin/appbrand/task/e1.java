package com.tencent.mm.plugin.appbrand.task;

import com.tencent.mm.plugin.appbrand.backgroundrunning.service.AppBrandForegroundNotificationService;
import com.tencent.mm.plugin.appbrand.backgroundrunning.service.AppBrandForegroundNotificationService1;
import com.tencent.mm.plugin.appbrand.backgroundrunning.service.AppBrandForegroundNotificationService2;
import com.tencent.mm.plugin.appbrand.backgroundrunning.service.AppBrandForegroundNotificationService3;
import com.tencent.mm.plugin.appbrand.backgroundrunning.service.AppBrandForegroundNotificationService4;
import com.tencent.mm.plugin.appbrand.jsruntime.f2;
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
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI1;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI2;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI3;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes8.dex */
public final class e1 extends s0 {

    /* renamed from: n, reason: collision with root package name */
    public static final Map f83822n = ph5.c1.j(new oh5.l(":appbrand0", new d1(AppBrandUI.class, AppBrandPluginUI.class, AppBrandKeepAliveService.class, AppBrandForegroundNotificationService.class, AppBrandProcessTriggerService0.class, AppBrandPreLoadingUI.class)), new oh5.l(":appbrand1", new d1(AppBrandUI1.class, AppBrandPluginUI1.class, AppBrandKeepAliveService1.class, AppBrandForegroundNotificationService1.class, AppBrandProcessTriggerService1.class, AppBrandPreLoadingUI1.class)), new oh5.l(":appbrand2", new d1(AppBrandUI2.class, AppBrandPluginUI2.class, AppBrandKeepAliveService2.class, AppBrandForegroundNotificationService2.class, AppBrandProcessTriggerService2.class, AppBrandPreLoadingUI2.class)), new oh5.l(":appbrand3", new d1(AppBrandUI3.class, AppBrandPluginUI3.class, AppBrandKeepAliveService3.class, AppBrandForegroundNotificationService3.class, AppBrandProcessTriggerService3.class, AppBrandPreLoadingUI3.class)), new oh5.l(":appbrand4", new d1(AppBrandUI4.class, AppBrandPluginUI4.class, AppBrandKeepAliveService4.class, AppBrandForegroundNotificationService4.class, AppBrandProcessTriggerService4.class, AppBrandPreLoadingUI4.class)));

    public e1() {
        m2.j("MicroMsg.AppBrandWAServiceV8LiteProcessManager", "<init>", null);
    }

    @Override // com.tencent.luggage.sdk.processes.r
    public com.tencent.luggage.sdk.processes.h[] o() {
        Map map;
        String[] strArr = f2.f79074d;
        ArrayList arrayList = new ArrayList(strArr.length);
        int length = strArr.length;
        int i16 = 0;
        while (true) {
            map = f83822n;
            if (i16 >= length) {
                break;
            }
            Object obj = map.get(strArr[i16]);
            kotlin.jvm.internal.o.d(obj);
            arrayList.add((d1) obj);
            i16++;
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            d1 d1Var = (d1) it.next();
            arrayList2.add(new k(d1Var.f83814a, d1Var.f83815b, d1Var.f83816c, d1Var.f83817d, d1Var.f83818e, d1Var.f83819f));
        }
        String[] strArr2 = f2.f79075e;
        ArrayList arrayList3 = new ArrayList(strArr2.length);
        for (String str : strArr2) {
            Object obj2 = map.get(str);
            kotlin.jvm.internal.o.d(obj2);
            arrayList3.add((d1) obj2);
        }
        ArrayList arrayList4 = new ArrayList(ph5.d0.q(arrayList3, 10));
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            d1 d1Var2 = (d1) it5.next();
            arrayList4.add(new l(d1Var2.f83814a, d1Var2.f83815b, d1Var2.f83816c, d1Var2.f83817d, d1Var2.f83818e, d1Var2.f83819f));
        }
        ArrayList arrayList5 = new ArrayList(arrayList2);
        arrayList5.addAll(arrayList4);
        return (j[]) arrayList5.toArray(new j[0]);
    }
}
