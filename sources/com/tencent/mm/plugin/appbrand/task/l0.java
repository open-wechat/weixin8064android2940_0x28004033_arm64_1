package com.tencent.mm.plugin.appbrand.task;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.ui.t8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f83878d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandInitConfigWC f83879e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f83880f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Intent f83881g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AppBrandStatObject f83882h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Activity f83883i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.processes.x f83884m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.processes.s f83885n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(s0 s0Var, AppBrandInitConfigWC appBrandInitConfigWC, j jVar, Intent intent, AppBrandStatObject appBrandStatObject, Activity activity, com.tencent.luggage.sdk.processes.x xVar, com.tencent.luggage.sdk.processes.s sVar) {
        super(1);
        this.f83878d = s0Var;
        this.f83879e = appBrandInitConfigWC;
        this.f83880f = jVar;
        this.f83881g = intent;
        this.f83882h = appBrandStatObject;
        this.f83883i = activity;
        this.f83884m = xVar;
        this.f83885n = sVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Activity it = (Activity) obj;
        kotlin.jvm.internal.o.g(it, "it");
        s0 s0Var = this.f83878d;
        AppBrandInitConfigWC appBrandInitConfigWC = this.f83879e;
        j jVar = this.f83880f;
        Intent intent = this.f83881g;
        s0.C(s0Var, appBrandInitConfigWC, jVar, intent);
        it.startActivityForResult(intent, -1, null);
        appBrandInitConfigWC.R1 = this.f83882h;
        t8.INSTANCE.k(this.f83883i, appBrandInitConfigWC);
        m2.j("MicroMsg.AppBrandProcessesManager", "onStartWxaApp--END-- by LaunchInBackgroundGuard strategy:" + this.f83884m + ", app:" + this.f83885n, null);
        return oh5.f0.f319900a;
    }
}
