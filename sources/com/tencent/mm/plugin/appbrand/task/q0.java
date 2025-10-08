package com.tencent.mm.plugin.appbrand.task;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.luggage.sdk.launching.ActivityStarterIpcDelegate;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.ui.t8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f83961d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f83962e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBrandInitConfigWC f83963f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j f83964g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Intent f83965h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ AppBrandStatObject f83966i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ y0 f83967m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Context f83968n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.processes.x f83969o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.processes.s f83970p;

    public q0(Activity activity, s0 s0Var, AppBrandInitConfigWC appBrandInitConfigWC, j jVar, Intent intent, AppBrandStatObject appBrandStatObject, y0 y0Var, Context context, com.tencent.luggage.sdk.processes.x xVar, com.tencent.luggage.sdk.processes.s sVar) {
        this.f83961d = activity;
        this.f83962e = s0Var;
        this.f83963f = appBrandInitConfigWC;
        this.f83964g = jVar;
        this.f83965h = intent;
        this.f83966i = appBrandStatObject;
        this.f83967m = y0Var;
        this.f83968n = context;
        this.f83969o = xVar;
        this.f83970p = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        j jVar = this.f83964g;
        s0 s0Var = this.f83962e;
        AppBrandInitConfigWC appBrandInitConfigWC = this.f83963f;
        Intent intent = this.f83965h;
        Activity activity = this.f83961d;
        if (activity != null) {
            s0.C(s0Var, appBrandInitConfigWC, jVar, intent);
            activity.startActivityForResult(intent, -1, null);
            appBrandInitConfigWC.R1 = this.f83966i;
            t8.INSTANCE.k(activity, appBrandInitConfigWC);
            str = "Activity(" + activity + ')';
        } else {
            y0 y0Var = this.f83967m;
            if (y0Var.f84006f != null) {
                if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_appbrand_open_by_h5_intent_forward, 1) == 1) {
                    s0.C(s0Var, appBrandInitConfigWC, jVar, intent);
                    ActivityStarterIpcDelegate activityStarterIpcDelegate = y0Var.f84006f;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(activityStarterIpcDelegate, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/task/AppBrandProcessesManager$onStartWxaApp$7", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    activityStarterIpcDelegate.b((Intent) arrayList.get(0));
                    ie0.a.f(activityStarterIpcDelegate, "com/tencent/mm/plugin/appbrand/task/AppBrandProcessesManager$onStartWxaApp$7", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    str = "ActivityStarterIpcDelegate";
                } else {
                    s0.C(s0Var, appBrandInitConfigWC, jVar, intent);
                    s0.D(this.f83962e, this.f83968n, this.f83965h, this.f83967m, this.f83969o, this.f83970p);
                }
            } else {
                s0.C(s0Var, appBrandInitConfigWC, jVar, intent);
                s0.D(this.f83962e, this.f83968n, this.f83965h, this.f83967m, this.f83969o, this.f83970p);
            }
            str = "super";
        }
        m2.j("MicroMsg.AppBrandProcessesManager", "onStartWxaApp--END-- method:" + str + ", strategy:" + this.f83969o + ", app:" + this.f83970p, null);
    }
}
