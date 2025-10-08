package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKVideoItem;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class p0 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    public static final void f(p0 p0Var, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) throws JSONException {
        ArrayList arrayList;
        ArrayList<vt2.g1> arrayList2;
        p0Var.getClass();
        com.tencent.mm.plugin.game.p0 p0Var2 = (com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class));
        p0Var2.getClass();
        List listR0 = ((yu2.d) ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).fa()).R0(rg0.j1.b().j());
        if (x8.L0(listR0)) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            Iterator it = ((ArrayList) listR0).iterator();
            while (it.hasNext()) {
                arrayList.add(p0Var2.Pa((yu2.a) it.next()));
            }
        }
        if (arrayList != null) {
            arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (w6.k(((vt2.g1) obj).f386071d)) {
                    arrayList2.add(obj);
                }
            }
        } else {
            arrayList2 = null;
        }
        StringBuilder sb6 = new StringBuilder("gamelog.jsapi, JsApiGetLocalMiniGameVideo , allVideoList.size = ");
        sb6.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
        sb6.append("  fileExistVideoList.size = ");
        sb6.append(arrayList2 != null ? Integer.valueOf(arrayList2.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("getLocalMiniGameVideo", sb6.toString(), null);
        if (arrayList2 == null || arrayList2.isEmpty()) {
            q5Var.a(null, null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (vt2.g1 g1Var : arrayList2) {
            kotlin.jvm.internal.o.d(g1Var);
            jSONArray.put(p0Var.g(g1Var));
        }
        jSONObject.put("result", jSONArray);
        q5Var.a(null, jSONObject);
    }

    @Override // zc.c
    public String b() {
        return "getLocalMiniGameVideo";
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
        ((rd5.t0) rd5.t0.f344539d).g(new o0(jSONObjectE, this, q5Var));
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }

    public final JSONObject g(vt2.g1 g1Var) throws JSONException {
        String path = g1Var.f386071d;
        kotlin.jvm.internal.o.f(path, "path");
        WebViewJSSDKVideoItem webViewJSSDKVideoItemB = com.tencent.mm.plugin.webview.model.h4.b(path);
        ((n90.e) ((com.tencent.mm.feature.sight.api.o) bv4.n0.c(com.tencent.mm.feature.sight.api.o.class))).getClass();
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(path, true);
        if (bVarC != null) {
            webViewJSSDKVideoItemB.f172722w = bVarC.a();
            int i16 = bVarC.f152643n;
            if (i16 == 90 || i16 == 270) {
                webViewJSSDKVideoItemB.f172712p = bVarC.f152633d;
                webViewJSSDKVideoItemB.f172713q = bVarC.f152632c;
            } else {
                webViewJSSDKVideoItemB.f172712p = bVarC.f152632c;
                webViewJSSDKVideoItemB.f172713q = bVarC.f152633d;
            }
            webViewJSSDKVideoItemB.f172711o = (int) w6.l(path);
        }
        com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKVideoItemB);
        WebViewJSSDKFileItem webViewJSSDKFileItemD = com.tencent.mm.plugin.webview.model.h4.d(g1Var.f386074g);
        com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKFileItemD);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appId", g1Var.f386069b);
        jSONObject.put("appName", g1Var.f386070c);
        String str = g1Var.f386075h;
        if (str == null) {
            str = "";
        }
        jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str);
        String str2 = g1Var.f386076i;
        jSONObject.put("desc", str2 != null ? str2 : "");
        jSONObject.put("creatTime", g1Var.f386072e);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(gl.d4.COL_LOCALID, webViewJSSDKVideoItemB.f172704e);
        jSONObject2.put("videoId", g1Var.f386068a);
        jSONObject2.put("duration", g1Var.f386073f);
        jSONObject2.put("width", webViewJSSDKVideoItemB.f172712p);
        jSONObject2.put("height", webViewJSSDKVideoItemB.f172713q);
        jSONObject2.put("thumbLocalId", webViewJSSDKFileItemD.f172704e);
        jSONObject2.put("configJson", g1Var.f386077j);
        jSONObject.put("videoInfo", jSONObject2);
        return jSONObject;
    }
}
