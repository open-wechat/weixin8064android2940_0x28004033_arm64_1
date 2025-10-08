package com.tencent.mm.plugin.appbrand.appusage;

import java.util.LinkedList;
import java.util.Locale;
import wq4.eg6;
import wq4.xz6;

/* loaded from: classes8.dex */
public final class k implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ l3 f72084a;

    /* renamed from: b */
    public final /* synthetic */ l f72085b;

    /* renamed from: c */
    public final /* synthetic */ LinkedList f72086c;

    public k(l3 l3Var, l lVar, LinkedList linkedList) {
        this.f72084a = l3Var;
        this.f72085b = lVar;
        this.f72086c = linkedList;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        StringBuilder sb6 = new StringBuilder("updateWxaStarRecord, onResponse reason=[");
        l3 l3Var = this.f72084a;
        sb6.append(l3Var.f72103d);
        sb6.append("], cgi=[");
        sb6.append(fVar == null ? "null" : String.format(Locale.US, "%d %d %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b), fVar.f66522c));
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCollectionModifyQueue[collection]", sb6.toString(), null);
        boolean zB = ha1.a.b(fVar);
        LinkedList linkedList = this.f72086c;
        l lVar = this.f72085b;
        if (zB) {
            xz6 xz6Var = ((eg6) fVar.f66523d).f398194d;
            int i16 = l3Var.f72103d;
            if (xz6Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandCollectionModifyQueue[collection]", "updateWxaStarRecord, onResponse reason=[" + i16 + "] NULL wxa_resp", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCollectionModifyQueue[collection]", "updateWxaStarRecord, onResponse reason=[" + i16 + "], ErrCode=" + ((eg6) fVar.f66523d).f398194d.f414777d, null);
                if (((eg6) fVar.f66523d).f398194d.f414777d != 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCollectionModifyQueue[collection]", "jacob updateWxaStarRecord fail due to errcode = " + ((eg6) fVar.f66523d).f398194d.f414777d + ", errMsg = " + ((eg6) fVar.f66523d).f398194d.f414778e, null);
                    if (((eg6) fVar.f66523d).f398194d.f414777d == -2) {
                        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                }
                int i17 = ((eg6) fVar.f66523d).f398194d.f414777d;
                if (i17 != 0) {
                    if (i17 != 10001) {
                        t5.a(v5.f72193a, 0, 0, null, 7, null);
                    } else {
                        l.da(lVar, linkedList);
                    }
                }
            }
        } else {
            l.da(lVar, linkedList);
        }
        return oh5.f0.f319900a;
    }
}
