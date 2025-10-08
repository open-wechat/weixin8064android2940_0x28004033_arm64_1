package com.tencent.mm.plugin.appbrand.task;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.ui.t8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f83897d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.processes.x f83898e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.processes.s f83899f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s0 f83900g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AppBrandInitConfigWC f83901h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ j f83902i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Intent f83903m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f83904n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ AppBrandStatObject f83905o;

    public o0(String str, com.tencent.luggage.sdk.processes.x xVar, com.tencent.luggage.sdk.processes.s sVar, s0 s0Var, AppBrandInitConfigWC appBrandInitConfigWC, j jVar, Intent intent, AppCompatActivity appCompatActivity, AppBrandStatObject appBrandStatObject) {
        this.f83897d = str;
        this.f83898e = xVar;
        this.f83899f = sVar;
        this.f83900g = s0Var;
        this.f83901h = appBrandInitConfigWC;
        this.f83902i = jVar;
        this.f83903m = intent;
        this.f83904n = appCompatActivity;
        this.f83905o = appBrandStatObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("onStartWxaApp try with LauncherUI.startActivity ");
        String str = this.f83897d;
        sb6.append(str);
        sb6.append(" strategy:");
        com.tencent.luggage.sdk.processes.x xVar = this.f83898e;
        sb6.append(xVar);
        sb6.append(", app:");
        com.tencent.luggage.sdk.processes.s sVar = this.f83899f;
        sb6.append(sVar);
        m2.j("MicroMsg.AppBrandProcessesManager", sb6.toString(), null);
        s0 s0Var = this.f83900g;
        j jVar = this.f83902i;
        AppBrandInitConfigWC appBrandInitConfigWC = this.f83901h;
        Intent intent = this.f83903m;
        s0.C(s0Var, appBrandInitConfigWC, jVar, intent);
        AppCompatActivity appCompatActivity = this.f83904n;
        appCompatActivity.startActivityForResult(intent, -1, null);
        appBrandInitConfigWC.R1 = this.f83905o;
        t8.INSTANCE.k(appCompatActivity, appBrandInitConfigWC);
        m2.j("MicroMsg.AppBrandProcessesManager", "onStartWxaApp--END-- try with LauncherUI.startActivity " + str + " strategy:" + xVar + ", app:" + sVar, null);
    }
}
