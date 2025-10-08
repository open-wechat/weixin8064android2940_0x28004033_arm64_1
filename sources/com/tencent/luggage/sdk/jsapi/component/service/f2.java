package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.udr.api.BatchCheckParameterModel;
import com.tencent.mm.udr.api.WxUdrResource;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class f2 {
    public f2(kotlin.jvm.internal.i iVar) {
    }

    public final void a(z1 info) {
        kotlin.jvm.internal.o.g(info, "info");
        ArrayList arrayListB = b(info);
        m2.j("Luggage.WAUDRLogic", "checkAsync info:" + info + " check for depend libs, checkList: " + arrayListB, null);
        if (arrayListB.isEmpty()) {
            return;
        }
        ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).aa(new BatchCheckParameterModel(ph5.c0.d("ilinkres_14beccb0"), ph5.b1.d(new oh5.l("ilinkres_14beccb0", arrayListB)), 0, null), new c2(info));
    }

    public final ArrayList b(z1 z1Var) {
        String str = z1Var.f29083a;
        ArrayList arrayList = new ArrayList();
        f2 f2Var = g2.f28937a;
        WxUdrResource wxUdrResourceMa = ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma("ilinkres_14beccb0", z1Var.f29083a);
        int i16 = wxUdrResourceMa != null ? wxUdrResourceMa.version : 0;
        if (i16 <= 0 || i16 < z1Var.f29084b) {
            arrayList.add(str);
        }
        return arrayList;
    }

    public final String c(z1 info) {
        kotlin.jvm.internal.o.g(info, "info");
        return ((r4) ((oh5.n) g2.f28938b).getValue()).getString(info.f29083a + info.f29084b, "");
    }
}
