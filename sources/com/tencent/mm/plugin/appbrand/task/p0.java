package com.tencent.mm.plugin.appbrand.task;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f83906d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f83907e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.processes.x f83908f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.processes.s f83909g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AppBrandInitConfigWC f83910h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ j f83911i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Intent f83912m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f83913n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ AppBrandStatObject f83914o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(AtomicBoolean atomicBoolean, s0 s0Var, com.tencent.luggage.sdk.processes.x xVar, com.tencent.luggage.sdk.processes.s sVar, AppBrandInitConfigWC appBrandInitConfigWC, j jVar, Intent intent, AppCompatActivity appCompatActivity, AppBrandStatObject appBrandStatObject) {
        super(1);
        this.f83906d = atomicBoolean;
        this.f83907e = s0Var;
        this.f83908f = xVar;
        this.f83909g = sVar;
        this.f83910h = appBrandInitConfigWC;
        this.f83911i = jVar;
        this.f83912m = intent;
        this.f83913n = appCompatActivity;
        this.f83914o = appBrandStatObject;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String reason = (String) obj;
        kotlin.jvm.internal.o.g(reason, "reason");
        if (!this.f83906d.getAndSet(true)) {
            s0 s0Var = this.f83907e;
            s0Var.v(new o0(reason, this.f83908f, this.f83909g, s0Var, this.f83910h, this.f83911i, this.f83912m, this.f83913n, this.f83914o));
        }
        return oh5.f0.f319900a;
    }
}
