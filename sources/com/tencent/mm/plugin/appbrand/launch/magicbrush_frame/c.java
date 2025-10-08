package com.tencent.mm.plugin.appbrand.launch.magicbrush_frame;

import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.report.i2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public final class c extends b91.c {

    /* renamed from: d, reason: collision with root package name */
    public final WAMagicBrushFrameLaunchParams f79388d;

    /* renamed from: e, reason: collision with root package name */
    public final String f79389e;

    /* renamed from: f, reason: collision with root package name */
    public final AppBrandStatObject f79390f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f79391g;

    public c(WAMagicBrushFrameLaunchParams launchParams) {
        kotlin.jvm.internal.o.g(launchParams, "launchParams");
        this.f79388d = launchParams;
        i2 i2Var = i2.f82800b;
        boolean z16 = x8.f182599a;
        this.f79389e = i2Var.b(System.currentTimeMillis());
        i2Var.a();
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        appBrandStatObject.f82713f = 1255;
        this.f79390f = appBrandStatObject;
        this.f79391g = oh5.h.a(new b(this));
    }
}
