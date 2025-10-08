package com.tencent.mm.plugin.webview.model;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.wx_extension.service.ToolsProcessIPCService;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.s34;
import wq4.u34;
import wq4.y34;

/* loaded from: classes9.dex */
public final class d4 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArraySet f172796e = new CopyOnWriteArraySet();

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArraySet f172795d = new CopyOnWriteArraySet();

    /* renamed from: f, reason: collision with root package name */
    public final dm.j f172797f = new e4(this);

    public boolean a(String str, String str2, n0 n0Var) {
        g4 g4VarCa = com.tencent.mm.plugin.webview.modeltools.z.Ca();
        g4VarCa.getClass();
        WebViewJSSDKFileItem webViewJSSDKFileItem = null;
        if (x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewJSSDKFileItemManager", "getItemByServerId error, media id is null or nil", null);
        } else {
            Iterator it = g4VarCa.f172863a.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WebViewJSSDKFileItem webViewJSSDKFileItem2 = (WebViewJSSDKFileItem) it.next();
                String str3 = webViewJSSDKFileItem2.f172707h;
                if (str3 == null) {
                    str3 = "";
                }
                if (str3.equals(str2)) {
                    webViewJSSDKFileItem = webViewJSSDKFileItem2;
                    break;
                }
            }
        }
        if (webViewJSSDKFileItem != null) {
            webViewJSSDKFileItem.f172703d = str;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewFileChooserCdnService", "the file item has alreay in local : appid : %s, serverId : %s, localId : %s", str, str2, webViewJSSDKFileItem.f172704e);
            n0Var.a(true, 0, webViewJSSDKFileItem.f172704e, webViewJSSDKFileItem.f172707h, null, null);
            return true;
        }
        rg0.j1.d().a(1035, this);
        rg0.j1.d().g(new x0(str, str2));
        if (n0Var != null) {
            this.f172795d.add(n0Var);
        }
        return true;
    }

    public void b(m0 m0Var) {
        CopyOnWriteArraySet copyOnWriteArraySet = this.f172796e;
        if (copyOnWriteArraySet == null || m0Var == null || copyOnWriteArraySet.contains(m0Var)) {
            return;
        }
        copyOnWriteArraySet.add(m0Var);
    }

    public boolean c(String str, String str2, int i16, int i17, int i18, n0 n0Var) {
        WebViewJSSDKFileItem webViewJSSDKFileItemB = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(str2);
        if (webViewJSSDKFileItemB == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewFileChooserCdnService", "addUploadTask get webview file chooser item  by local id failed : %s", str2);
            return false;
        }
        webViewJSSDKFileItemB.f172703d = str;
        if (n0Var != null) {
            this.f172795d.add(n0Var);
        }
        if (i17 == 202 || i17 == 214 || i17 == 215) {
            webViewJSSDKFileItemB.f172717u = false;
        }
        webViewJSSDKFileItemB.f172715s = true;
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_WebViewJSSDKCdnService_2";
        lVar.f214949f = this.f172797f;
        lVar.f214948e = true;
        lVar.field_mediaId = webViewJSSDKFileItemB.f172708i;
        lVar.field_fullpath = webViewJSSDKFileItemB.f172706g;
        lVar.field_fileType = i16;
        lVar.field_talker = "weixin";
        lVar.field_priority = 2;
        if (i16 == 10011 || i17 == 214) {
            lVar.field_needStorage = true;
        } else {
            lVar.field_needStorage = false;
        }
        lVar.field_isStreamMedia = false;
        lVar.field_appType = i17;
        lVar.field_bzScene = i18;
        lVar.field_force_aeskeycdn = true;
        lVar.field_trysafecdn = false;
        lVar.field_thumbpath = webViewJSSDKFileItemB.f172705f;
        boolean zFa = ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).fa(lVar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewFileChooserCdnService", "summersafecdn add upload cdn task : %b, force_aeskeycdn: %b, trysafecdn: %b, localid : %s ", Boolean.valueOf(zFa), Boolean.valueOf(lVar.field_force_aeskeycdn), Boolean.valueOf(lVar.field_trysafecdn), str2);
        return zFa;
    }

    public boolean d(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewFileChooserCdnService", "cancelDownloadTask get webview file chooser item  by local id : %s", str);
        ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ga(str);
        return true;
    }

    public boolean e(String str) {
        WebViewJSSDKFileItem webViewJSSDKFileItemB = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(str);
        if (webViewJSSDKFileItemB == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewFileChooserCdnService", "cancelUploadTask get webview file chooser item  by local id failed : %s", str);
            return false;
        }
        ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ma(webViewJSSDKFileItemB.f172708i);
        return true;
    }

    public final synchronized void f(final boolean z16, final int i16, final int i17, final String str, final String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewFileChooserCdnService", "notifyProgressCallback, upload : %b, mediaType : %d, percent : %d, localId : %s, mediaId : %s", Boolean.valueOf(z16), Integer.valueOf(i16), Integer.valueOf(i17), str, str2);
        CopyOnWriteArraySet copyOnWriteArraySet = this.f172796e;
        if (copyOnWriteArraySet != null && copyOnWriteArraySet.size() > 0) {
            Iterator it = this.f172796e.iterator();
            while (it.hasNext()) {
                ((m0) it.next()).a(z16, i16, i17, str, str2);
            }
        }
        zq.g.b(o0.class, new zq.o() { // from class: com.tencent.mm.plugin.webview.model.d4$$a
            @Override // zq.o
            public final boolean a(zq.n nVar) throws JSONException {
                ((com.tencent.mm.plugin.webview.luggage.a) ((o0) nVar)).getClass();
                boolean z17 = z16;
                Boolean boolValueOf = Boolean.valueOf(z17);
                Integer numValueOf = Integer.valueOf(i16);
                int i18 = i17;
                Integer numValueOf2 = Integer.valueOf(i18);
                String str3 = str;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnProgressCallback", "onWebView cdn callback progress, upload : %b, mediaType : %d, percent : %d, localid : %s, mediaId : %s", boolValueOf, numValueOf, numValueOf2, str3, str2);
                if (!z17) {
                    return false;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(gl.d4.COL_LOCALID, str3);
                    jSONObject.put("percent", i18);
                    Bundle bundle = new Bundle();
                    bundle.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "onMediaFileUploadProgress");
                    bundle.putString("data", jSONObject.toString());
                    ((z30.k) ((com.tencent.mm.ipcinvoker.wx_extension.j0) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.j0.class))).getClass();
                    ToolsProcessIPCService.a(bundle, mj4.a.class, null);
                    return false;
                } catch (JSONException unused) {
                    return false;
                }
            }
        });
    }

    public final synchronized void g(boolean z16, int i16, String str, String str2, String str3, String str4) {
        CopyOnWriteArraySet copyOnWriteArraySet = this.f172795d;
        if (copyOnWriteArraySet != null && copyOnWriteArraySet.size() > 0) {
            Iterator it = this.f172795d.iterator();
            while (it.hasNext()) {
                ((n0) it.next()).a(z16, i16, str, str2, str3, str4);
            }
        }
    }

    public void h(n0 n0Var) {
        CopyOnWriteArraySet copyOnWriteArraySet = this.f172795d;
        if (copyOnWriteArraySet == null || n0Var == null) {
            return;
        }
        copyOnWriteArraySet.remove(n0Var);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        WebViewJSSDKFileItem webViewJSSDKFileItemD;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewFileChooserCdnService", "onSceneEnd, errType = %d, errCode = %d, funcType = %d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(n1Var.getType()));
        int type = n1Var.getType();
        if (type == 1034) {
            rg0.j1.d().s(1034, this);
            p1 p1Var = (p1) n1Var;
            String str2 = ((y34) p1Var.f172986d.f66621b.f66604a).f414876d;
            g4 g4VarCa = com.tencent.mm.plugin.webview.modeltools.z.Ca();
            String str3 = p1Var.f172989g;
            WebViewJSSDKFileItem webViewJSSDKFileItemB = g4VarCa.b(str3);
            Object[] objArr = new Object[4];
            objArr[0] = str2;
            String str4 = p1Var.f172988f;
            objArr[1] = str4;
            objArr[2] = str3;
            objArr[3] = Boolean.valueOf(webViewJSSDKFileItemB == null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewFileChooserCdnService", "get server server id : %s from server for appid : %s, localId = %s, item == null ? %b", objArr);
            if (i16 != 0 || i17 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewFileChooserCdnService", "upload cdn info failed", null);
                if (webViewJSSDKFileItemB != null) {
                    g(false, 0, webViewJSSDKFileItemB.f172704e, webViewJSSDKFileItemB.f172708i, null, null);
                    return;
                }
                return;
            }
            if (x8.K0(str4) || x8.K0(str2) || webViewJSSDKFileItemB == null) {
                return;
            }
            webViewJSSDKFileItemB.f172707h = str2;
            f(true, webViewJSSDKFileItemB.f172710n, 100, webViewJSSDKFileItemB.f172704e, str2);
            g(true, 0, webViewJSSDKFileItemB.f172704e, webViewJSSDKFileItemB.f172707h, webViewJSSDKFileItemB.f172714r.field_fileUrl, null);
            return;
        }
        if (type != 1035) {
            return;
        }
        rg0.j1.d().s(1035, this);
        x0 x0Var = (x0) n1Var;
        String str5 = x0Var.f173124g;
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewFileChooserCdnService", "download cdn info failed", null);
            g(false, 0, null, str5, null, null);
            return;
        }
        s34 s34Var = ((u34) x0Var.f173121d.f66621b.f66604a).f411286d;
        Object[] objArr2 = new Object[3];
        String str6 = x0Var.f173123f;
        objArr2[0] = str6;
        objArr2[1] = str5;
        objArr2[2] = Boolean.valueOf(s34Var == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewFileChooserCdnService", "appid = %s, serverId = %s, cdninfo == null ? %b", objArr2);
        if (x8.K0(str6) || x8.K0(str5) || s34Var == null) {
            return;
        }
        String str7 = s34Var.f409567f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewFileChooserCdnService", "cdn info type = %s", str7);
        if (x8.K0(str7)) {
            return;
        }
        if (str7.toLowerCase().equals("voice")) {
            HashMap map = j5.f172926a;
            webViewJSSDKFileItemD = h4.c("_USER_FOR_WEBVIEW_JSAPI" + nt0.v1.a(str6, System.currentTimeMillis()));
        } else if (str7.toLowerCase().equals("video")) {
            webViewJSSDKFileItemD = h4.b(j5.c(System.currentTimeMillis() + ""));
        } else {
            webViewJSSDKFileItemD = h4.d(j5.c(System.currentTimeMillis() + ""));
        }
        webViewJSSDKFileItemD.f172715s = false;
        webViewJSSDKFileItemD.f172703d = str6;
        webViewJSSDKFileItemD.f172707h = str5;
        if (webViewJSSDKFileItemD.f172714r == null) {
            webViewJSSDKFileItemD.f172714r = new f4();
        }
        f4 f4Var = webViewJSSDKFileItemD.f172714r;
        f4Var.field_aesKey = s34Var.f409566e;
        f4Var.field_fileId = s34Var.f409565d;
        f4Var.field_fileLength = s34Var.f409568g;
        com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKFileItemD);
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_WebViewJSSDKCdnService_1";
        lVar.f214949f = this.f172797f;
        lVar.f214948e = false;
        lVar.field_mediaId = webViewJSSDKFileItemD.f172708i;
        lVar.field_fullpath = webViewJSSDKFileItemD.f172706g;
        f4 f4Var2 = webViewJSSDKFileItemD.f172714r;
        lVar.field_totalLen = f4Var2.field_fileLength;
        lVar.field_fileType = 5;
        lVar.field_fileId = f4Var2.field_fileId;
        lVar.field_aesKey = f4Var2.field_aesKey;
        lVar.field_priority = 2;
        lVar.field_needStorage = false;
        lVar.field_isStreamMedia = false;
        boolean zAa = ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).aa(lVar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewFileChooserCdnService", "add download cdn task : %b, localid : %s", Boolean.valueOf(zAa), webViewJSSDKFileItemD.f172707h);
        if (zAa) {
            return;
        }
        g(false, 0, null, null, null, null);
    }
}
