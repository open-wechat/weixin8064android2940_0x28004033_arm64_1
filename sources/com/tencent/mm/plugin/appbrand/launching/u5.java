package com.tencent.mm.plugin.appbrand.launching;

import java.util.LinkedList;
import wq4.ke;
import wq4.l53;
import wq4.xi3;
import wq4.yi3;

/* loaded from: classes8.dex */
public final class u5 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.appcache.u f80357a;

    public u5(com.tencent.mm.plugin.appbrand.appcache.u uVar) {
        this.f80357a = uVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (!ha1.a.b(fVar)) {
            return com.tencent.mm.modelbase.f.a(fVar != null ? fVar.f66520a : -1, fVar != null ? fVar.f66521b : -1, fVar != null ? fVar.f66522c : null, null, null, fVar != null ? fVar.f66525f : null);
        }
        LinkedList resp_list = ((ke) fVar.f66523d).f403070d;
        kotlin.jvm.internal.o.f(resp_list, "resp_list");
        l53 l53Var = (l53) ph5.n0.X(resp_list);
        com.tencent.mm.plugin.appbrand.appcache.u uVar = this.f80357a;
        if (l53Var == null) {
            StringBuilder sb6 = new StringBuilder("wormholeForLegacyReleaseCode with ");
            xi3 xi3VarD = uVar.D();
            kotlin.jvm.internal.o.f(xi3VarD, "getRequest(...)");
            sb6.append(v5.f(xi3VarD));
            sb6.append(" useNewCgi=TRUE, get NULL respItem");
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.GetPkgDownloadUrlUnifiedCgiRouter", sb6.toString(), null);
            return com.tencent.mm.modelbase.f.a(-1, -1, null, null, null, this.f80357a);
        }
        yi3 yi3Var = new yi3();
        StringBuilder sb7 = new StringBuilder("wormholeForLegacyReleaseCode with ");
        xi3 xi3VarD2 = uVar.D();
        kotlin.jvm.internal.o.f(xi3VarD2, "getRequest(...)");
        sb7.append(v5.f(xi3VarD2));
        sb7.append(", get resp_list.size:");
        sb7.append(((ke) fVar.f66523d).f403070d.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.GetPkgDownloadUrlUnifiedCgiRouter", sb7.toString(), null);
        LinkedList<l53> resp_list2 = ((ke) fVar.f66523d).f403070d;
        kotlin.jvm.internal.o.f(resp_list2, "resp_list");
        for (l53 l53Var2 : resp_list2) {
            StringBuilder sb8 = new StringBuilder("wormholeForLegacyReleaseCode with ");
            xi3 xi3VarD3 = uVar.D();
            kotlin.jvm.internal.o.f(xi3VarD3, "getRequest(...)");
            sb8.append(v5.f(xi3VarD3));
            sb8.append(", get item[ errcode:");
            sb8.append(l53Var2.f403750d);
            sb8.append(", md5:");
            sb8.append(l53Var2.f403752f);
            sb8.append(", is_patch:");
            sb8.append(l53Var2.f403755i);
            sb8.append(", is_zstd:");
            sb8.append(l53Var2.f403756m);
            sb8.append(", url:");
            sb8.append(l53Var2.f403751e);
            sb8.append(" ]");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.GetPkgDownloadUrlUnifiedCgiRouter", sb8.toString(), null);
            yi3Var.f415241f = l53Var2.f403753g;
            if (l53Var2.f403756m) {
                yi3Var.f415245m = l53Var2.f403751e;
            } else if (l53Var2.f403755i) {
                yi3Var.f415242g = l53Var2.f403751e;
            } else {
                yi3Var.f415240e = l53Var2.f403751e;
            }
        }
        return com.tencent.mm.modelbase.f.a(fVar.f66520a, fVar.f66521b, fVar.f66522c, yi3Var, null, this.f80357a);
    }
}
