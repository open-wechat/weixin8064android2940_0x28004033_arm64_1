package com.tencent.mm.plugin.appbrand.report.model;

import com.tencent.mm.plugin.appbrand.report.l2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public final class j0 {

    /* renamed from: a */
    public i0 f82908a;

    /* renamed from: b */
    public int f82909b;

    /* renamed from: c */
    public String f82910c;

    /* renamed from: d */
    public long f82911d;

    /* renamed from: e */
    public h0 f82912e;

    public void a() {
        if (this.f82908a == null || this.f82912e == null) {
            return;
        }
        m2.j("MicroMsg.AppBrand.kv_13917", "report " + toString(), null);
        boolean z16 = x8.f182599a;
        this.f82911d = System.currentTimeMillis();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13917, l2.a(Integer.valueOf(this.f82908a.f82907d), Integer.valueOf(this.f82909b), this.f82910c, Long.valueOf(this.f82911d), null, Integer.valueOf(this.f82912e.f82898d)));
    }

    public String toString() {
        return "kv_13917{scene=" + this.f82908a.f82907d + ", appCount=" + this.f82909b + ", nearbyListId='" + this.f82910c + "', clickTime=" + this.f82911d + ", sceneNote='null', openType=" + this.f82912e.f82898d + '}';
    }
}
