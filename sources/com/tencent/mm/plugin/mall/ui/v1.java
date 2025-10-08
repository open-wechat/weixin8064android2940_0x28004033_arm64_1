package com.tencent.mm.plugin.mall.ui;

import tw4.g4;
import tw4.o4;

/* loaded from: classes10.dex */
public class v1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MallIndexUIv2 f139728d;

    public v1(MallIndexUIv2 mallIndexUIv2) {
        this.f139728d = mallIndexUIv2;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        int i16 = 0;
        while (true) {
            MallIndexUIv2 mallIndexUIv2 = this.f139728d;
            if (i16 >= mallIndexUIv2.N.size()) {
                return;
            }
            rf4.x0 x0Var = (rf4.x0) mallIndexUIv2.N.get(i16);
            g4Var.f(i16, x0Var.f345158a);
            int i17 = x0Var.f345159b;
            if (i17 == 9) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23388, 1, 1);
            } else if (i17 == 5) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23388, 1, 2);
            }
            i16++;
        }
    }
}
