package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import com.tencent.mm.ipcinvoker.wx_extension.service.ToolsProcessIPCService;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.z7;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class j3 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {

    /* renamed from: e, reason: collision with root package name */
    public final ns1.c f131282e = new ns1.c();

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01fd, code lost:
    
        r11.write(r6, 0, r2);
        r7 = r7 + r2;
        r26 = r4;
        r4 = r31;
        r2 = 1048576;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0209, code lost:
    
        r4 = r26;
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x020c, code lost:
    
        r11.flush();
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x020f, code lost:
    
        if (r7 != r4) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0211, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0213, code lost:
    
        r2 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0214, code lost:
    
        if (r2 != false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0229, code lost:
    
        r3 = r3 + r0[1];
        r12 = r12 + r0[2];
        r1.getChannel().position(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0238, code lost:
    
        r6 = r4;
        r7 = r13;
        r4 = r29;
        r5 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0242, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x018d, code lost:
    
        r30 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01c5, code lost:
    
        r29 = r4;
        r30 = r5;
        r3 = r3 + r8;
        r12 = r12 + r8;
        r4 = r0[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01d6, code lost:
    
        if ((r3 + r4) <= r24) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01d8, code lost:
    
        r4 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01db, code lost:
    
        r4 = r4;
        r2 = 1048576;
        r6 = new byte[1048576];
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01e0, code lost:
    
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01e4, code lost:
    
        if (r7 >= r4) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01e6, code lost:
    
        r22 = r4 - r7;
        r31 = r4;
        r4 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01ed, code lost:
    
        if (r22 <= r4) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01f0, code lost:
    
        r4 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01f2, code lost:
    
        r2 = (int) r4;
        r4 = r26;
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01f6, code lost:
    
        r2 = r4.read(r6, 0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01fa, code lost:
    
        if (r2 >= 0) goto L101;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void f(com.tencent.mm.plugin.game.luggage.jsapi.j3 r33, android.content.Context r34, java.lang.String r35, java.lang.String r36, dv2.b r37) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 843
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.luggage.jsapi.j3.f(com.tencent.mm.plugin.game.luggage.jsapi.j3, android.content.Context, java.lang.String, java.lang.String, dv2.b):void");
    }

    public static final void g(j3 j3Var, Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        j3Var.getClass();
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        PackageInfo packageInfoA = zc1.b.a(context, str);
        if (packageInfoA == null) {
            com.tencent.mm.sdk.platformtools.m2.j("patchApkChannel", "getFileMd5 failed pkgInfo = null", null);
            q5Var.a("get pkgInfo failed", null);
        } else {
            ((rd5.t0) rd5.t0.f344539d).g(new d3(j3Var, str, packageInfoA));
            q5Var.a(null, null);
        }
    }

    public static final void h(j3 j3Var, String str, String str2, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var, Context context) {
        j3Var.getClass();
        if (str == null || str.length() == 0) {
            q5Var.a("patchDownloadUrl is null or empty", null);
        } else {
            ((rd5.t0) rd5.t0.f344539d).g(new i3(j3Var, str, str2, context));
            q5Var.a(null, null);
        }
    }

    @Override // zc.c
    public String b() {
        return "patchApkChannel";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        if (q5Var == null) {
            return;
        }
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        ((rd5.t0) rd5.t0.f344539d).g(new h3(jSONObjectE, q5Var, this, context));
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }

    public final void i(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("pkgName", str);
            jSONObject.put("state", str2);
            Bundle bundle = new Bundle();
            bundle.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "wxdownload:state_change");
            bundle.putString("data", jSONObject.toString());
            ((z30.k) ((com.tencent.mm.ipcinvoker.wx_extension.j0) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.j0.class))).getClass();
            ToolsProcessIPCService.a(bundle, mj4.a.class, null);
            com.tencent.mm.plugin.game.luggage.jsevent.o.f131383a.a(bundle);
        } catch (JSONException unused) {
        }
    }

    public final void j(ns1.c cVar, dv2.b bVar) {
        bVar.field_appId = cVar.f314004a;
        bVar.field_scene = cVar.f314005b;
        bVar.field_ssid = cVar.f314021r;
        bVar.field_noticeId = cVar.f314020q;
        bVar.field_uiarea = cVar.f314019p;
        bVar.field_extInfo = cVar.f314016m;
        bVar.field_userSessionId = cVar.f314023t;
    }

    public final String k(String str) {
        String str2 = wk5.i0.r(str, ".", "", false) + System.currentTimeMillis() + ".apk";
        String str3 = q7.b("gameDownload") + "/gameApk/";
        z7 z7VarA = z7.a(str3);
        String str4 = z7VarA.f199965f;
        if (str4 != null) {
            String strK = e8.k(str4, false, false);
            if (!str4.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        String str5 = str3 + str2;
        com.tencent.mm.sdk.platformtools.m2.j("patchApkChannel", "gamelog.jsapi, apkCopy,new apk path  = " + str5, null);
        return str5;
    }
}
