package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class e8 implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ g8 f73582d;

    public e8(g8 g8Var) {
        this.f73582d = g8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (!this.f73582d.f73756b.q0()) {
            k6 k6Var = this.f73582d.f73756b;
            k6Var.f79162j2 = new sd(k6Var);
            if (((Boolean) ((oh5.n) this.f73582d.f73756b.f79162j2.f83443b).getValue()).booleanValue()) {
                this.f73582d.f73756b.f79163k2 = new ts4.a(2, new Runnable() { // from class: com.tencent.mm.plugin.appbrand.e8$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.tencent.mm.plugin.appbrand.service.c0 c0Var;
                        boolean zHasNext;
                        ModulePkgInfo modulePkgInfo;
                        e8 e8Var = this.f73583d;
                        if (e8Var.f73582d.f73756b.N1()) {
                            return;
                        }
                        e8Var.f73582d.f73756b.getClass();
                        boolean z16 = false;
                        e8Var.f73582d.f73756b.c("mEarlyNotifyServicePackageReadyLatch callback", new Object[0]);
                        h3 h3Var = e8Var.f73582d.f73756b.f79161i2;
                        if (h3Var == null || (c0Var = h3Var.f73823h) == null) {
                            return;
                        }
                        c0Var.D = e8Var.f73582d.f73756b;
                        e8Var.f73582d.f73756b.K1();
                        c0Var.f76749m.addAll(e8Var.f73582d.f73756b.D);
                        LinkedList linkedList = new LinkedList();
                        WxaPkgWrappingInfo wxaPkgWrappingInfo = e8Var.f73582d.f73756b.i0().f258277r;
                        wxaPkgWrappingInfo.getClass();
                        Iterator it = null;
                        while (true) {
                            if (z16) {
                                if (it == null) {
                                    it = wxaPkgWrappingInfo.f71039g.iterator();
                                }
                                zHasNext = it.hasNext();
                            } else {
                                zHasNext = true;
                            }
                            if (!zHasNext) {
                                break;
                            }
                            if (z16) {
                                modulePkgInfo = (ModulePkgInfo) it.next();
                            } else {
                                z16 = true;
                                modulePkgInfo = wxaPkgWrappingInfo;
                            }
                            if (com.tencent.mm.vfs.w6.k(modulePkgInfo.pkgPath())) {
                                if (modulePkgInfo.independent) {
                                    linkedList.addFirst(modulePkgInfo.name);
                                } else {
                                    linkedList.addLast(modulePkgInfo.name);
                                }
                            }
                        }
                        if (linkedList.isEmpty()) {
                            return;
                        }
                        if (c0Var.L instanceof com.tencent.luggage.sdk.jsapi.component.service.n) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandServiceLU", "setIsEarlySendSubPackageReadyAllowed %b, id:%d", Boolean.TRUE, Integer.valueOf(c0Var.hashCode()));
                            com.tencent.luggage.sdk.jsapi.component.service.k1 k1Var = ((com.tencent.luggage.sdk.jsapi.component.service.n) c0Var.L).f28986r;
                            k1Var.f28972b = true;
                            if (k1Var.f28971a.f28987s) {
                                k1Var.a();
                            }
                            com.tencent.mm.plugin.appbrand.jsapi.i iVar = c0Var.f76755s;
                            if (iVar == null || (iVar instanceof com.tencent.mm.plugin.appbrand.jsapi.r)) {
                                c0Var.f76755s = new com.tencent.luggage.sdk.jsapi.component.service.o1((com.tencent.luggage.sdk.jsapi.component.service.n) c0Var.L);
                            } else {
                                nh5.a.g(null, iVar instanceof com.tencent.luggage.sdk.jsapi.component.service.o1);
                            }
                        }
                        Iterator it5 = linkedList.iterator();
                        while (it5.hasNext()) {
                            c0Var.h((String) it5.next());
                        }
                    }
                });
            }
        }
        return oh5.f0.f319900a;
    }
}
