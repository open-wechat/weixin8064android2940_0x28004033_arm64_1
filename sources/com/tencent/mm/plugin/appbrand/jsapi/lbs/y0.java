package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.os.Looper;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes8.dex */
public final class y0 {

    /* renamed from: b */
    public cb1.w0 f76696b;

    /* renamed from: d */
    public Runnable f76698d;

    /* renamed from: a */
    public long f76695a = 0;

    /* renamed from: c */
    public final q3 f76697c = new q3(Looper.getMainLooper());

    public void a(AppBrandRuntime appBrandRuntime) {
        m2.j("MicroMsg.LbsBlinkHelper", "startBlinkSubTitle", null);
        zc1.k0.b(new u0(this, appBrandRuntime));
    }

    public void b(AppBrandRuntime appBrandRuntime) {
        m2.j("MicroMsg.LbsBlinkHelper", "stopBlinkSubTitle", null);
        zc1.k0.b(new w0(this));
    }

    public void c() {
        m2.j("MicroMsg.LbsBlinkHelper", "stopBlinkSubTitleImmediately", null);
        zc1.k0.b(new x0(this));
    }
}
