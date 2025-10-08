package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes.dex */
public final class qb extends db {
    @Override // java.util.concurrent.Callable
    public Object call() {
        if (!com.tencent.mm.wexnet.b0.f200978d) {
            com.tencent.mm.wexnet.x xVar = com.tencent.mm.wexnet.y.f201002a;
            int i16 = com.tencent.mm.sdk.platformtools.z.f182626k ? 109 : 108;
            String strFa = ((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).fa(i16, 1);
            String strMa = ((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).ma(i16, 1);
            int iGa = ((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).ga(i16, 1);
            String str = strFa == null ? "" : strFa;
            if (strMa == null) {
                strMa = "";
            }
            com.tencent.mm.wexnet.p pVar = com.tencent.mm.wexnet.p.f200993e;
            if (!str.equals("")) {
                ((rd5.t0) rd5.t0.f344539d).b(new com.tencent.mm.wexnet.a0(str, strMa, iGa, i16, 1, pVar), "XNetLibResHelper#processXnetSoResourceUpdate");
            }
        }
        return Boolean.TRUE;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.db
    public String f() {
        return "MicroMsg.AppBrand.PrepareStepCheckXNetSo";
    }
}
