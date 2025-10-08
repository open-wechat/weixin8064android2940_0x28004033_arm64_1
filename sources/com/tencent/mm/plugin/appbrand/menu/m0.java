package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class m0 extends ba1.a {
    public m0() {
        super(4);
    }

    public static boolean d(h7 h7Var) {
        return (h7Var.U0(4) == null || h7Var.U0(4).f81031c || s31.b.a(h7Var.T1())) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x005c  */
    @Override // ba1.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.content.Context r10, com.tencent.mm.plugin.appbrand.page.p5 r11, tw4.g4 r12, java.lang.String r13) {
        /*
            r9 = this;
            com.tencent.mm.plugin.appbrand.page.h7 r11 = (com.tencent.mm.plugin.appbrand.page.h7) r11
            com.tencent.mm.plugin.appbrand.k6 r13 = r11.T1()
            com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC r13 = r13.i0()
            android.content.Context r0 = r11.getF139119d()
            r1 = 0
            r2 = 1
            if (r13 == 0) goto L23
            if (r0 != 0) goto L15
            goto L23
        L15:
            long r3 = r13.f28826p0
            r5 = 64
            long r3 = r3 & r5
            r5 = 0
            int r13 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r13 <= 0) goto L21
            goto L23
        L21:
            r13 = r1
            goto L24
        L23:
            r13 = r2
        L24:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r13)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r3 = "MicroMsg.MenuDelegate_ShareToTimeline"
            java.lang.String r4 = "isShow isPermissionDenied:%b"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r0)
            r13 = r13 ^ r2
            if (r13 == 0) goto L61
            int r4 = r9.f13712a
            r13 = 2131756513(0x7f1005e1, float:1.9143936E38)
            java.lang.String r5 = r10.getString(r13)
            r6 = 2131689840(0x7f0f0170, float:1.9008707E38)
            r7 = 0
            boolean r13 = d(r11)
            if (r13 == 0) goto L5c
            com.tencent.mm.plugin.appbrand.k6 r11 = r11.T1()
            boolean r11 = s31.b.a(r11)
            if (r11 != 0) goto L5c
            java.util.Map r11 = g11.j.f235055a
            boolean r10 = r10 instanceof com.tencent.mm.plugin.appbrand.ad.ui.AppBrandAdUI
            if (r10 == 0) goto L5a
            goto L5c
        L5a:
            r8 = r1
            goto L5d
        L5c:
            r8 = r2
        L5d:
            r3 = r12
            r3.j(r4, r5, r6, r7, r8)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.menu.m0.a(android.content.Context, com.tencent.mm.plugin.appbrand.page.p5, tw4.g4, java.lang.String):void");
    }

    @Override // ba1.a
    public void c(Context context, p5 p5Var, String str, t0 t0Var) {
        h7 h7Var = (h7) p5Var;
        m2.j("MicroMsg.MenuDelegate_ShareToTimeline", "performItemClick", null);
        AppBrandSysConfigWC appBrandSysConfigWCI0 = h7Var.T1().i0();
        l0 l0Var = new l0();
        HashMap map = new HashMap();
        String strV0 = h7Var.V0();
        if (x8.K0(strV0)) {
            strV0 = appBrandSysConfigWCI0.f258266d;
        }
        map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, strV0);
        map.put(ConstantsKinda.INTENT_LITEAPP_PATH, h7Var.f1());
        l0Var.v((com.tencent.mm.plugin.appbrand.service.c0) h7Var.T1().f70473p, h7Var.getComponentId());
        l0Var.t(map);
        l0Var.m();
        com.tencent.mm.plugin.appbrand.report.s0.e(str, h7Var.e1(), 41, "", x8.i1(), 1, 0);
    }
}
