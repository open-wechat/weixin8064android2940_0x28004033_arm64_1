package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes8.dex */
public abstract class pf {
    public static final com.tencent.mm.plugin.appbrand.page.p5 a(l lVar) {
        if (lVar == null) {
            return null;
        }
        if (lVar instanceof com.tencent.mm.plugin.appbrand.page.p5) {
            return (com.tencent.mm.plugin.appbrand.page.p5) lVar;
        }
        if (lVar instanceof com.tencent.mm.plugin.appbrand.t8) {
            return ((com.tencent.mm.plugin.appbrand.t8) lVar).l0();
        }
        return null;
    }

    public static final com.tencent.mm.plugin.appbrand.t8 b(l lVar) {
        if (lVar == null) {
            return null;
        }
        if (lVar instanceof com.tencent.mm.plugin.appbrand.page.p5) {
            return ((com.tencent.mm.plugin.appbrand.page.p5) lVar).c1();
        }
        if (lVar instanceof com.tencent.mm.plugin.appbrand.t8) {
            return (com.tencent.mm.plugin.appbrand.t8) lVar;
        }
        return null;
    }
}
