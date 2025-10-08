package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class r0 extends ba1.a {
    static {
        new p0(null);
    }

    public r0() {
        super(34);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x008a  */
    @Override // ba1.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.content.Context r7, com.tencent.mm.plugin.appbrand.page.p5 r8, tw4.g4 r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.menu.r0.a(android.content.Context, com.tencent.mm.plugin.appbrand.page.p5, tw4.g4, java.lang.String):void");
    }

    @Override // ba1.a
    public void c(Context context, p5 p5Var, String str, t0 t0Var) {
        h7 pageView = (h7) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        m2.j("MicroMsg.AppBrand.MenuDelegate_TradeComplaint", "performItemClick", null);
        b5 b5Var = (b5) bv4.n0.c(b5.class);
        if (b5Var != null) {
            j11.w0 w0Var = new j11.w0();
            k6 k6VarT1 = pageView.T1();
            w0Var.f275967k = k6VarT1 != null && true == k6VarT1.M1() ? 1085 : com.tencent.mm.plugin.appbrand.ad.jsapi.r.CTRL_INDEX;
            w0Var.f275950a = "gh_af04e9bb7e91@app";
            String str2 = String.format("/complaint/pages/addComplaint/addComplaint.html?guarantee=0&self=1&entry=native&scene=1000&appid=%s", Arrays.copyOf(new Object[]{str}, 1));
            kotlin.jvm.internal.o.f(str2, "format(...)");
            w0Var.f275960f = str2;
            ((oc) b5Var).Ia(context, w0Var);
        }
        com.tencent.mm.plugin.appbrand.report.s0.e(pageView.getAppId(), pageView.e1(), 51, "", x8.i1(), 1, 0);
    }
}
