package com.tencent.mm.plugin.game.model;

import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKImageItem;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKVideoItem;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.y94;

/* loaded from: classes6.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final String f131921a = com.tencent.mm.plugin.game.commlib.util.m.b(com.tencent.mm.plugin.game.commlib.util.l.PERMANENT) + "hvmenu/";

    public static void a(List list, k kVar) {
        if (x8.L0(list)) {
            if (kVar != null) {
                i iVar = (i) kVar;
                String str = iVar.f131896a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameCommOpertionProcessor", "menu icon download complete! save menu data. appid:%s", str);
                ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).sa().R0("pb_game_hv_menu_" + str, iVar.f131897b);
                return;
            }
            return;
        }
        y94 y94Var = (y94) list.remove(0);
        if (y94Var == null || x8.K0(y94Var.f415013f)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameCommOpertionProcessor", "menu is null or thumburl is null", null);
            return;
        }
        String str2 = f131921a + rj.k.g(y94Var.f415013f.getBytes());
        wu0.f fVar = new wu0.f();
        fVar.f417281b = true;
        fVar.f417285f = str2;
        vu0.a.b().d(y94Var.f415013f, fVar.a(), new j(y94Var, list, kVar));
    }

    public static boolean b(String str) throws JSONException {
        if (x8.K0(str)) {
            return false;
        }
        com.tencent.mm.plugin.game.commlib.l lVar = (com.tencent.mm.plugin.game.commlib.l) ((qu2.e) bv4.n0.c(qu2.e.class));
        WebViewJSSDKFileItem webViewJSSDKVideoItem = null;
        byte[] bArrG0 = lVar.aa() == null ? null : lVar.aa().G0(str);
        if (bArrG0 != null && bArrG0.length != 0) {
            try {
                JSONObject jSONObject = new JSONObject(new String(bArrG0));
                int iOptInt = jSONObject.optInt("mediaType", 0);
                if (iOptInt == 1) {
                    webViewJSSDKVideoItem = new WebViewJSSDKImageItem();
                    webViewJSSDKVideoItem.d(jSONObject);
                } else if (iOptInt == 4) {
                    webViewJSSDKVideoItem = new WebViewJSSDKVideoItem();
                    webViewJSSDKVideoItem.d(jSONObject);
                }
            } catch (JSONException unused) {
            }
            if (webViewJSSDKVideoItem != null && w6.k(webViewJSSDKVideoItem.f172706g) && (x8.K0(webViewJSSDKVideoItem.f172705f) || w6.k(webViewJSSDKVideoItem.f172705f))) {
                com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKVideoItem);
                return true;
            }
        }
        return false;
    }
}
