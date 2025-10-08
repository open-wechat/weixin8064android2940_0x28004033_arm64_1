package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.config.WxaExposedParams;
import com.tencent.mm.plugin.appbrand.ipc.MMToClientEvent;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.l9;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.xb;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h21.f5;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class c extends ba1.a {
    public c() {
        super(24);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0047  */
    @Override // ba1.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.content.Context r6, com.tencent.mm.plugin.appbrand.page.p5 r7, tw4.g4 r8, java.lang.String r9) {
        /*
            r5 = this;
            com.tencent.mm.plugin.appbrand.page.h7 r7 = (com.tencent.mm.plugin.appbrand.page.h7) r7
            com.tencent.mm.plugin.appbrand.menu.g1 r7 = com.tencent.mm.plugin.appbrand.menu.g1.f80999a
            java.lang.String r7 = com.tencent.mm.sdk.platformtools.k2.d()
            oh5.g r9 = com.tencent.mm.plugin.appbrand.menu.g1.f81001c
            r0 = r9
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            org.json.JSONObject r0 = (org.json.JSONObject) r0
            r1 = 0
            if (r0 == 0) goto L47
            java.lang.String r0 = r0.optString(r7)
            if (r0 == 0) goto L47
            int r2 = r0.length()
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L26
            r2 = r3
            goto L27
        L26:
            r2 = r4
        L27:
            if (r2 == 0) goto L3b
            oh5.n r9 = (oh5.n) r9
            java.lang.Object r9 = r9.getValue()
            org.json.JSONObject r9 = (org.json.JSONObject) r9
            if (r9 == 0) goto L3a
            java.lang.String r0 = "en"
            java.lang.String r0 = r9.optString(r0)
            goto L3b
        L3a:
            r0 = r1
        L3b:
            if (r0 == 0) goto L47
            int r9 = r0.length()
            if (r9 != 0) goto L44
            goto L45
        L44:
            r3 = r4
        L45:
            if (r3 == 0) goto L48
        L47:
            r0 = r1
        L48:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r2 = "feedbackWording#get, curLang: "
            r9.<init>(r2)
            r9.append(r7)
            java.lang.String r7 = ", "
            r9.append(r7)
            r9.append(r0)
            java.lang.String r7 = r9.toString()
            java.lang.String r9 = "MicroMsg.AppBrand.TradeGuaranteeMenuSetting"
            com.tencent.mm.sdk.platformtools.m2.j(r9, r7, r1)
            r7 = 2131689668(0x7f0f00c4, float:1.9008358E38)
            int r9 = r5.f13712a
            if (r0 == 0) goto La5
            boolean r2 = com.tencent.mm.ui.oj.C()
            if (r2 == 0) goto L7b
            oh5.g r2 = com.tencent.mm.plugin.appbrand.menu.g1.f81004f
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = (java.lang.String) r2
            goto L85
        L7b:
            oh5.g r2 = com.tencent.mm.plugin.appbrand.menu.g1.f81003e
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = (java.lang.String) r2
        L85:
            wt0.b r3 = wt0.d0.f417016a
            android.graphics.Bitmap r2 = r3.f(r2, r1)
            if (r2 != 0) goto L98
            java.lang.String r6 = "MicroMsg.MenuDelegate_Complaint"
            java.lang.String r2 = "attachTo, feedbackIcon is null"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r2, r1)
            r8.g(r9, r0, r7)
            goto Laf
        L98:
            android.graphics.drawable.BitmapDrawable r7 = new android.graphics.drawable.BitmapDrawable
            android.content.res.Resources r6 = r6.getResources()
            r7.<init>(r6, r2)
            r8.m(r9, r0, r7)
            goto Laf
        La5:
            r0 = 2131755843(0x7f100343, float:1.9142577E38)
            java.lang.String r6 = r6.getString(r0)
            r8.g(r9, r6, r7)
        Laf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.menu.c.a(android.content.Context, com.tencent.mm.plugin.appbrand.page.p5, tw4.g4, java.lang.String):void");
    }

    @Override // ba1.a
    public void c(Context context, p5 p5Var, String str, t0 t0Var) throws Throwable {
        xb xbVar;
        h7 h7Var = (h7) p5Var;
        if (vt0.h.f385975a.b(null, str)) {
            m2.j("MicroMsg.MenuDelegate_Complaint", "MenuDelegate_Complaint perform click, send event", null);
            z61.a aVar = new z61.a();
            HashMap map = new HashMap();
            map.put("event", 24);
            aVar.u((com.tencent.mm.plugin.appbrand.service.c0) h7Var.T1().f70473p);
            aVar.t(map);
            aVar.m();
            return;
        }
        AppBrandSysConfigWC appBrandSysConfigWCI0 = h7Var.T1().i0();
        String strB = com.tencent.mm.plugin.appbrand.complaint.c.b(h7Var);
        f5 f5Var = new f5();
        k6 host = h7Var.T1();
        s31.a aVar2 = s31.b.f351673a;
        kotlin.jvm.internal.o.g(host, "host");
        k6 k6Var = (!aVar2.c(host) || (xbVar = host.f70464e) == null) ? null : (k6) xbVar.getActiveRuntime();
        f5Var.f258179a = appBrandSysConfigWCI0.f258267e;
        f5Var.f258180b = k6Var == null ? "" : k6Var.f70470m;
        f5Var.f258188j = 3;
        f5Var.f258189k = h7Var.L == null ? "" : h7Var.f1();
        f5Var.f258186h = appBrandSysConfigWCI0.f258277r.f71036d;
        f5Var.f258185g = appBrandSysConfigWCI0.f258277r.pkgVersion;
        f5Var.f258191m = strB;
        if (com.tencent.mm.plugin.appbrand.report.quality.c.b(h7Var.getAppId(), true) != null) {
            f5Var.f258192n = com.tencent.mm.plugin.appbrand.report.quality.c.b(h7Var.getAppId(), true).f83042d;
        }
        ICommLibReader iCommLibReaderZ = h7Var.z();
        if (iCommLibReaderZ != null) {
            f5Var.f258195q = iCommLibReaderZ.i() + "";
            f5Var.f258196r = iCommLibReaderZ.Z0();
        }
        WxaExposedParams wxaExposedParamsA = f5Var.a();
        MMToClientEvent.x(h7Var.getAppId(), new h61.c(h7Var));
        Intent intent = new Intent();
        String strA = l9.a(wxaExposedParamsA);
        m2.j("MicroMsg.MenuDelegate_Complaint", "feedbackUrl:%s, wxaExposedParams:%s", strA, wxaExposedParamsA.toString());
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, context.getString(R.string.ph));
        intent.putExtra("rawUrl", strA);
        intent.putExtra("forceHideShare", true);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        com.tencent.mm.plugin.appbrand.report.s0.e(h7Var.getAppId(), h7Var.e1(), 31, "", x8.i1(), 1, 0);
    }
}
