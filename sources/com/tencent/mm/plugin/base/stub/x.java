package com.tencent.mm.plugin.base.stub;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class x implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f88397d;

    public x(int i16) {
        this.f88397d = i16;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        int i18 = this.f88397d;
        m2.j("MicroMsg.WXBizLogic", "doPreloadMiniProgramTranslateLink, %d, %d, %s, cgiType=%d", numValueOf, numValueOf2, str, Integer.valueOf(i18));
        if (i16 != 0 || i17 != 0) {
            e0.b(false, i18);
            return 0;
        }
        e0.b(true, i18);
        if (i18 == 3) {
            h4 h4Var = (h4) bv4.n0.c(h4.class);
            r5 r5Var = r5.f83597u;
            h4Var.ng(r5Var);
            ((h4) bv4.n0.c(h4.class)).p7(r5Var);
        }
        return 0;
    }
}
