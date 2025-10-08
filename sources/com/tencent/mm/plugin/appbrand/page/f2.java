package com.tencent.mm.plugin.appbrand.page;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class f2 implements com.tencent.mm.plugin.appbrand.jsapi.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p5 f81515a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f81516b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i2 f81517c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f81518d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f81519e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x1 f81520f;

    public f2(x1 x1Var, p5 p5Var, AtomicBoolean atomicBoolean, i2 i2Var, long j16, String str) {
        this.f81520f = x1Var;
        this.f81515a = p5Var;
        this.f81516b = atomicBoolean;
        this.f81517c = i2Var;
        this.f81518d = j16;
        this.f81519e = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z
    public void onReady() {
        this.f81515a.u0(this);
        boolean z16 = this.f81516b.get();
        i2 i2Var = this.f81517c;
        x1 x1Var = this.f81520f;
        if (z16) {
            i2Var.run();
        } else {
            x1Var.post(i2Var);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMultiplePage", "Tab[%s][%s] onReady received, time: %d", x1Var.getAppId(), this.f81519e, Long.valueOf(System.currentTimeMillis() - this.f81518d));
    }
}
