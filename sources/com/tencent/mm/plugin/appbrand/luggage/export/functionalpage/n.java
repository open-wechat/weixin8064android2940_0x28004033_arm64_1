package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.qd;

/* loaded from: classes8.dex */
public class n extends h7 implements x {
    public n() {
        super(m.class);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.h7, com.tencent.luggage.sdk.jsapi.component.b, com.tencent.mm.plugin.appbrand.page.p5
    public void A1() {
        try {
            super.A1();
        } catch (NullPointerException unused) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.h7, com.tencent.luggage.sdk.jsapi.component.b
    public void Y1() {
        this.H.setNavHidden(false);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.h7, com.tencent.mm.plugin.appbrand.page.p5
    public boolean l1() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.h7
    public void t2() {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.h7, com.tencent.mm.plugin.appbrand.page.p5, com.tencent.mm.plugin.appbrand.jsapi.c0
    /* renamed from: u2, reason: merged with bridge method [inline-methods] */
    public t getRuntime() {
        return (t) super.T1();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.h7, com.tencent.mm.plugin.appbrand.page.p5
    public void z0(qd qdVar) {
        super.z0(qdVar);
        this.H.setNavHidden(true);
    }
}
