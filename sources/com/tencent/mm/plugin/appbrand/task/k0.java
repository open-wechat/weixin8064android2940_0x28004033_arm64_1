package com.tencent.mm.plugin.appbrand.task;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPreLoadingForPluginUI;
import com.tencent.mm.plugin.appbrand.ui.bd;
import com.tencent.mm.plugin.appbrand.ui.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandInitConfigWC f83872d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandStatObject f83873e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l91.c f83874f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.processes.x f83875g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.processes.s f83876h;

    public k0(AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject, l91.c cVar, com.tencent.luggage.sdk.processes.x xVar, com.tencent.luggage.sdk.processes.s sVar) {
        this.f83872d = appBrandInitConfigWC;
        this.f83873e = appBrandStatObject;
        this.f83874f = cVar;
        this.f83875g = xVar;
        this.f83876h = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16;
        String className;
        this.f83872d.R1 = this.f83873e;
        l91.c cVar = this.f83874f;
        cVar.getClass();
        l91.h hVar = l91.h.f296797a;
        l91.j jVar = new l91.j(cVar.f296785a, cVar.f296786b, cVar.f296787c, cVar.f296789e);
        synchronized (hVar) {
            SparseArray sparseArray = l91.h.f296798b;
            int i17 = l91.h.f296799c + 1;
            l91.h.f296799c = i17;
            sparseArray.append(i17, jVar);
            x3.i(new l91.i(l91.h.f296799c, "MicroMsg.AppBrand.PendingIntentPoster"), 12000L);
            i16 = l91.h.f296799c;
        }
        cVar.f296790f = i16;
        Class cls = cVar.f296788d.f83866k;
        m2.j("MicroMsg.AppBrand.AppBrandPreLoadingLogic", "onNeedPreLoadingUI: triggerService = " + cls.getCanonicalName(), null);
        String canonicalName = cls.getCanonicalName();
        kotlin.jvm.internal.o.d(canonicalName);
        ComponentName component = cVar.f296786b.getComponent();
        if (component == null || (className = component.getClassName()) == null) {
            className = "";
        }
        AppBrandInitConfigWC appBrandInitConfigWC = cVar.f296787c;
        Class<AppBrandPreLoadingForPluginUI> cls2 = appBrandInitConfigWC.Y ? AppBrandPreLoadingForPluginUI.class : cVar.f296788d.f83867l;
        Context context = cVar.f296785a;
        Intent intent = new Intent(context, cls2);
        m2.j("MicroMsg.AppBrand.AppBrandPreLoadingLogic", "startPreLoadingActivity, ctx = " + context, null);
        intent.putExtra("MicroMsg.AppBrandPreLoadingLogic.name", appBrandInitConfigWC.f72849e);
        intent.putExtra("MicroMsg.AppBrandPreLoadingLogic.icon", appBrandInitConfigWC.f72850f);
        intent.putExtra("MicroMsg.AppBrandPreLoadingLogic.serviceName", canonicalName);
        intent.putExtra("MicroMsg.AppBrandPreLoadingLogic.intentKey", cVar.f296790f);
        intent.putExtra("MicroMsg.AppBrandPreLoadingLogic.targetActivityName", className);
        intent.putExtra("MicroMsg.AppBrandPreLoadingLogic.splashFlavor", 5);
        intent.putExtra("MicroMsg.AppBrandPreLoadingLogic.appId", appBrandInitConfigWC.f72848d);
        intent.putExtra("MicroMsg.AppBrandPreLoadingLogic.scene", cVar.f296789e.f82713f);
        intent.putExtra("MicroMsg.AppBrandPreLoadingLogic.versionInfo", appBrandInitConfigWC.N);
        intent.putExtra("MicroMsg.AppBrandPreLoadingLogic.appServiceType", appBrandInitConfigWC.f28816z);
        intent.addFlags(268435456);
        Context context2 = cVar.f296785a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/loading/AppBrandPreLoadingLogic", "startPreLoadingActivity", "(Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context2, "com/tencent/mm/plugin/appbrand/loading/AppBrandPreLoadingLogic", "startPreLoadingActivity", "(Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        if (context instanceof Activity) {
            ((t8) ((bd) uc.f.a(bd.class))).k((Activity) context, appBrandInitConfigWC);
        }
        ah0.v.L("MicroMsg.AppBrand.AppBrandPreLoadingLogic:startService:".concat(canonicalName), false, new l91.b(cVar, canonicalName), 2, null);
        cVar.f296787c.X1 = cls.getCanonicalName();
        m2.j("MicroMsg.AppBrandProcessesManager", "onStartWxaApp--END-- strategy:" + this.f83875g + ", app:" + this.f83876h, null);
    }
}
