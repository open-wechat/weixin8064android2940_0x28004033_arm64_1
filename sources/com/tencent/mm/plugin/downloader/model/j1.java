package com.tencent.mm.plugin.downloader.model;

import android.content.Context;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class j1 {
    public static void a(boolean z16, JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        boolean z17 = false;
        if (z16) {
            if (((ud0.i) ((ud0.l) bv4.n0.c(ud0.l.class))).fa(iw1.d0.clicfg_download_game_ignore_network, false)) {
                z17 = true;
            }
        }
        if (z17 && w4.s(a3.f181960a) && !w4.y(a3.f181960a)) {
            try {
                jSONObject.put("network_tips", 1);
            } catch (JSONException unused) {
            }
        }
    }

    public static JSONObject b(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("state", str);
            jSONObject.put(com.tencent.mm.plugin.appbrand.jsapi.appdownload.h1.NAME, "ok");
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGameDownloadManager", e16.getMessage(), null);
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(android.content.Context r16, com.tencent.mm.plugin.downloader_app.model.a r17, boolean r18, hx.z1 r19) {
        /*
            Method dump skipped, instructions count: 485
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.downloader.model.j1.c(android.content.Context, com.tencent.mm.plugin.downloader_app.model.a, boolean, hx.z1):void");
    }

    public static void d(com.tencent.mm.plugin.downloader_app.model.a aVar, hx.z1 z1Var, boolean z16, boolean z17) {
        aVar.f91882l = z16;
        ((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).aa(aVar, new m1(aVar, z17, z1Var));
    }

    public static void e(Context context, long j16, boolean z16, hx.z1 z1Var) {
        os1.a aVarC = m0.c(j16);
        if (aVarC == null) {
            z1Var.a("fail", null);
            return;
        }
        ns1.b.c(12, new ns1.c(aVarC.field_appId, aVarC.field_scene, aVarC.field_downloadId, "", null, 1));
        PBool pBool = new PBool();
        JSONObject jSONObject = new JSONObject();
        ts1.r rVar = (ts1.r) bv4.n0.c(ts1.r.class);
        String str = aVarC.field_appId;
        y1 y1Var = new y1(pBool, aVarC, z16, z1Var);
        z1 z1Var2 = new z1(pBool, jSONObject, j16, aVarC, context, z1Var);
        a2 a2Var = new a2(pBool, z1Var);
        ss1.k kVar = (ss1.k) rVar;
        kVar.getClass();
        if (((ud0.i) ((ud0.l) bv4.n0.c(ud0.l.class))).fa(iw1.d0.clicfg_download_game_ignore_network, false)) {
            androidx.appcompat.app.i0 i0Var = new androidx.appcompat.app.i0(context, R.style.fd);
            i0Var.v(1);
            i0Var.setCancelable(false);
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.cgp, (ViewGroup) null);
            i0Var.setContentView(viewInflate);
            viewInflate.findViewById(R.id.d2u).setOnClickListener(new ss1.e(kVar, i0Var, a2Var, str));
            viewInflate.findViewById(R.id.d2x).setOnClickListener(new ss1.f(kVar, i0Var, y1Var, str));
            viewInflate.findViewById(R.id.d2t).setOnClickListener(new ss1.g(kVar, i0Var, z1Var2, str));
            i0Var.show();
        } else {
            PBool pBool2 = new PBool();
            com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(context);
            f0Var.g(R.string.goy);
            f0Var.d(R.string.goz);
            f0Var.f(R.string.gox);
            ss1.h hVar = new ss1.h(kVar, pBool2, y1Var, str);
            com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
            aVar.E = hVar;
            f0Var.e(R.string.gov);
            aVar.F = new ss1.i(kVar, z1Var2, pBool2, str);
            aVar.A = true;
            aVar.G = new ss1.j(kVar, a2Var, pBool2, str);
            f0Var.h();
        }
        vs1.a.b(15, 1502, 1, 1, str, "", "");
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void f(android.content.Context r9, long r10, boolean r12, boolean r13, boolean r14, hx.z1 r15) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.downloader.model.j1.f(android.content.Context, long, boolean, boolean, boolean, hx.z1):void");
    }

    public static void g(os1.a aVar, boolean z16, boolean z17, boolean z18, hx.z1 z1Var) {
        ((ca4.t) ((ab0.q) bv4.n0.c(ab0.q.class))).aa("LuggageGameWebViewUI_resumeGameDownloadTask");
        ts1.s sVar = (ts1.s) bv4.n0.c(ts1.s.class);
        long j16 = aVar.field_downloadId;
        x1 x1Var = new x1(z17, z16, z18, z1Var);
        ((ss1.q) sVar).getClass();
        os1.a aVarC = m0.c(j16);
        if (aVarC == null) {
            x1Var.a(ts1.a.FAIL, j16);
            return;
        }
        aVarC.field_extInfo = ss1.q.ga(aVarC.field_extInfo);
        m0.k(aVarC);
        com.tencent.mm.plugin.downloader_app.model.o.g(aVarC, z16, x1Var);
    }

    public static void h(Context context, long j16, boolean z16, hx.z1 z1Var) {
        os1.a aVarC = m0.c(j16);
        if (aVarC == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGameDownloadManager", "fail, invalid downloadId = " + j16, null);
            z1Var.a("fail", null);
            return;
        }
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(context);
        String string = context.getString(R.string.l5y);
        com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
        aVar.f198315a = string;
        aVar.f198335s = context.getString(R.string.nyr);
        f0Var.f(R.string.gox);
        aVar.E = new t1(aVarC, z16, z1Var);
        f0Var.e(R.string.nyq);
        aVar.F = new v1(aVarC, z16, z1Var);
        aVar.A = false;
        f0Var.h();
    }

    public static void i(final Context context, final os1.a aVar, final hx.z1 z1Var) {
        if (Build.VERSION.SDK_INT >= 30) {
            ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.downloader.model.j1$$b
                @Override // java.lang.Runnable
                public final void run() {
                    hx.z1 z1Var2 = z1Var;
                    os1.a aVar2 = aVar;
                    rs1.l.f(context, aVar2, new w1(z1Var2, aVar2));
                }
            });
        } else {
            rd5.u0 u0Var = rd5.t0.f344539d;
            Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.downloader.model.j1$$a
                @Override // java.lang.Runnable
                public final void run() {
                    hx.z1 z1Var2 = z1Var;
                    os1.a aVar2 = aVar;
                    rs1.l.f(context, aVar2, new w1(z1Var2, aVar2));
                }
            };
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(runnable, 100L, false);
        }
    }

    public static void j(Context context, com.tencent.mm.plugin.downloader_app.model.a aVar, hx.z1 z1Var) {
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(context);
        String string = context.getString(R.string.l5y);
        com.tencent.mm.ui.widget.dialog.a aVar2 = f0Var.f198396b;
        aVar2.f198315a = string;
        String string2 = context.getString(R.string.nyr);
        if (aVar.f91877g > 0) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.a49, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(R.id.czx)).setText(string2);
            TextView textView = (TextView) viewInflate.findViewById(R.id.czw);
            StringBuilder sb6 = new StringBuilder(context.getString(R.string.nys));
            int length = sb6.length();
            float f16 = aVar.f91877g;
            float f17 = f16 / 1.0737418E9f;
            String str = f17 >= 1.0f ? String.format("%.1fGB", Float.valueOf(f17)) : String.format("%.1fMB", Float.valueOf(f16 / 1048576.0f));
            sb6.append(str);
            SpannableString spannableString = new SpannableString(sb6);
            Object obj = u3.j.f369215a;
            spannableString.setSpan(new ForegroundColorSpan(u3.f.a(context, R.color.su)), length, str.length() + length, 18);
            textView.setText(spannableString);
            aVar2.L = viewInflate;
        } else {
            aVar2.f198335s = string2;
        }
        f0Var.f(R.string.gox);
        aVar2.E = new k1(aVar, z1Var);
        f0Var.e(R.string.nyq);
        aVar2.F = new l1(aVar, z1Var);
        aVar2.A = false;
        f0Var.h();
    }
}
