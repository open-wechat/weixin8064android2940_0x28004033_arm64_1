package com.tencent.mm.plugin.scanner.ui;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import nt0.bc;

/* loaded from: classes13.dex */
public class q0 implements bc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProductUI f150273d;

    public q0(ProductUI productUI) {
        this.f150273d = productUI;
    }

    @Override // nt0.bc
    public void D0(com.tencent.mm.modelbase.p0 p0Var) {
        String strG = yy0.j1.g(p0Var.f66635a.f395287h);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.scanner.ProductUI", "lo-scanner-onRecieveMsg", null);
        go3.e3 e3Var = this.f150273d.f149974r;
        if (e3Var != null && !x8.K0(strG)) {
            Map mapC = da.c(strG, "sysmsg", null);
            String str = (String) mapC.get(".sysmsg.scanproductinfo.product.id");
            if (x8.K0(e3Var.field_productid) || !e3Var.field_productid.equals(str)) {
                StringBuilder sb6 = new StringBuilder("lo-scanner-doUpdateActionLogicByNewXml: product id not match, productId=");
                if (str == null) {
                    str = "";
                }
                sb6.append(str);
                sb6.append(", target=");
                sb6.append(e3Var.field_productid);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ProductUpdateLogic", sb6.toString(), null);
            } else {
                LinkedList linkedListB = com.tencent.mm.plugin.scanner.model.b.b(mapC, ".sysmsg.scanproductinfo.product");
                HashMap map = new HashMap();
                for (int i16 = 0; i16 < linkedListB.size(); i16++) {
                    LinkedList linkedList = ((com.tencent.mm.plugin.scanner.model.b) linkedListB.get(i16)).f149486f;
                    if (linkedList != null) {
                        for (int i17 = 0; i17 < linkedList.size(); i17++) {
                            com.tencent.mm.plugin.scanner.model.a aVar = (com.tencent.mm.plugin.scanner.model.a) linkedList.get(i17);
                            if (aVar != null) {
                                map.put(aVar.f149472t, aVar);
                            }
                        }
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ProductUpdateLogic", "lo-scanner-doUpdateActionLogicByNewXml: toUpdateSize=" + map.size(), null);
                com.tencent.mm.plugin.scanner.model.s0.b(e3Var.f254886a, map);
            }
        }
        com.tencent.mm.sdk.platformtools.x3.h(new p0(this));
    }

    @Override // nt0.bc
    public void U0(com.tencent.mm.modelbase.r0 r0Var) {
    }
}
