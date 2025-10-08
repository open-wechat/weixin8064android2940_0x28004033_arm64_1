package com.tencent.mm.modelimage;

import com.tencent.mm.sdk.platformtools.MMNativeJpeg;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes7.dex */
public class e1 implements hu0.m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f66902a;

    public e1(c1 c1Var) {
        this.f66902a = c1Var;
    }

    @Override // hu0.m0
    public void a(hu0.j1 j1Var) {
        c1 c1Var = this.f66902a;
        com.tencent.mm.sdk.platformtools.m2.j(c1Var.f66825d, "CdnPLCJavaHelperListener %s %s %s", Long.valueOf(c1Var.f66835q), j1Var.f264993a, Integer.valueOf(j1Var.f264995c));
        int iOrdinal = j1Var.f264993a.ordinal();
        long j16 = c1Var.f66829h;
        if (iOrdinal != 0) {
            long j17 = c1Var.f66831m;
            String str = c1Var.f66825d;
            if (iOrdinal == 1) {
                boolean z16 = j1Var.f265000h;
                i8 i8Var = c1Var.f66836r;
                if (z16) {
                    e0 e0VarI2 = c2.ya().i2(Long.valueOf(j17));
                    if (e0VarI2.f66883h == 1) {
                        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        g0Var.idkeyStat(198L, 26L, e0VarI2.f66879d, false);
                        g0Var.idkeyStat(198L, 27L, 1L, false);
                        g0Var.idkeyStat(198L, d3.E4(i8Var != null ? i8Var.V0() : "") ? 29L : 28L, 1L, false);
                    } else {
                        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        g0Var2.idkeyStat(198L, 21L, e0VarI2.f66879d, false);
                        g0Var2.idkeyStat(198L, 22L, 1L, false);
                        g0Var2.idkeyStat(198L, d3.E4(i8Var != null ? i8Var.V0() : "") ? 24L : 23L, 1L, false);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j(str, "CdnPLCJavaHelperListener copy link img success %s %s %s %s", Long.valueOf(j17), c1Var.f66842x, Integer.valueOf(e0VarI2.f66878c), Integer.valueOf(c1Var.f66843y));
                    c1Var.f66843y = (int) w6.l(c1Var.f66842x);
                    int i16 = c1Var.f66843y;
                    c1Var.L(e0VarI2, i16, i16, 0, null);
                    return;
                }
                e0 e0VarI22 = c2.ya().i2(Long.valueOf(j17));
                if (j1Var.f264998f != null) {
                    if (e0VarI22.f66883h == 1) {
                        com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        g0Var3.idkeyStat(198L, 26L, e0VarI22.f66879d, false);
                        g0Var3.idkeyStat(198L, 27L, 1L, false);
                        g0Var3.idkeyStat(198L, d3.E4(i8Var != null ? i8Var.V0() : "") ? 29L : 28L, 1L, false);
                    } else {
                        com.tencent.mm.plugin.report.service.g0 g0Var4 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        g0Var4.idkeyStat(198L, 21L, e0VarI22.f66879d, false);
                        g0Var4.idkeyStat(198L, 22L, 1L, false);
                        g0Var4.idkeyStat(198L, d3.E4(i8Var != null ? i8Var.V0() : "") ? 24L : 23L, 1L, false);
                    }
                    if (j1Var.f264998f.field_convert2baseline) {
                        com.tencent.mm.sdk.platformtools.m2.j(str, "cdntra need convert2baseline. file:%s", c1Var.f66842x);
                        com.tencent.mm.sdk.platformtools.m2.j(str, "convert result:%b", Boolean.valueOf(MMNativeJpeg.Convert2Baseline(c1Var.f66842x, 60)));
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, "CdnPLCJavaHelperListener download img success %s %s %s %s", Long.valueOf(j17), c1Var.f66842x, Integer.valueOf(e0VarI22.f66878c), Integer.valueOf(c1Var.f66843y));
                c1Var.f66843y = (int) w6.l(c1Var.f66842x);
                int i17 = c1Var.f66843y;
                c1Var.L(e0VarI22, i17, i17, 0, null);
                return;
            }
            if (iOrdinal == 2) {
                dm.f fVar = j1Var.f264997e;
                if (fVar != null) {
                    long j18 = fVar.field_finishedLength;
                    long j19 = fVar.field_toltalLength;
                    if (j18 == j19) {
                        com.tencent.mm.sdk.platformtools.m2.j(str, "cdntra ignore progress 100%% %s", Integer.valueOf(c1Var.f66843y));
                        return;
                    }
                    if (!c1Var.f66844z) {
                        c1Var.f66844z = fVar.field_mtlnotify;
                    }
                    if (j19 > 0) {
                        int iIntValue = Long.valueOf(j19).intValue();
                        c1Var.f66843y = iIntValue;
                        com.tencent.mm.sdk.platformtools.m2.s(str, "CdnPLCJavaHelperListener progress modify totallen:%d", Integer.valueOf(iIntValue));
                    }
                    e0 e0VarI23 = c2.ya().i2(Long.valueOf(j17));
                    com.tencent.mm.sdk.platformtools.m2.j(str, "CdnPLCJavaHelperListener progress %s/%s imgOffset:%s", Long.valueOf(j1Var.f264997e.field_finishedLength), Long.valueOf(j1Var.f264997e.field_toltalLength), Integer.valueOf(e0VarI23.f66878c));
                    int i18 = c1Var.f66843y;
                    int i19 = e0VarI23.f66878c;
                    c1Var.L(e0VarI23, i18, i19, (int) (j1Var.f264997e.field_finishedLength - i19), null);
                    return;
                }
                return;
            }
            if (iOrdinal == 6 || iOrdinal == 7) {
                r0.c(j16, new g73.c());
                r0.a(j16);
                c1Var.f66827f.onSceneEnd(3, -1, "", c1Var);
                return;
            } else if (iOrdinal != 10) {
                return;
            }
        }
        r0.c(j16, new g73.c());
        r0.a(j16);
        c1Var.f66827f.onSceneEnd(3, j1Var.f264995c, "", c1Var);
    }
}
