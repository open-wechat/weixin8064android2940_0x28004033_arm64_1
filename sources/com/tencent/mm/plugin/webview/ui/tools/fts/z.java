package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.g9;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f174672d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseSOSWebViewUI f174673e;

    public z(BaseSOSWebViewUI baseSOSWebViewUI, Map map) {
        this.f174673e = baseSOSWebViewUI;
        this.f174672d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseSOSWebViewUI baseSOSWebViewUI = this.f174673e;
        baseSOSWebViewUI.getClass();
        Map map = this.f174672d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSOSWebViewUI", "openSearchWebView %s", map.toString());
        int iD = com.tencent.mm.plugin.websearch.o1.d(map, "type", 0);
        HashMap map2 = new HashMap();
        map2.put("toViewType", "suggestion");
        String strB = g9.b(new JSONObject(map2).toString());
        String str = (String) map.get("tagId");
        String str2 = (String) map.get("sessionId");
        int iD2 = com.tencent.mm.plugin.websearch.o1.d(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        String inEditTextQuery = baseSOSWebViewUI.f174193s4.getInEditTextQuery();
        String strE = com.tencent.mm.plugin.websearch.o1.e(map, "searchId");
        Intent intent = new Intent();
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        intent.putExtra("neverGetA8Key", true);
        intent.putExtra("key_load_js_without_delay", true);
        intent.putExtra("ftsQuery", inEditTextQuery);
        intent.putExtra("ftsType", iD);
        intent.putExtra("ftsbizscene", iD2);
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        Map mapC = mh4.l2.c(iD2, false, iD, strB);
        HashMap map3 = (HashMap) mapC;
        map3.put("query", g9.b(inEditTextQuery));
        map3.put("searchId", strE);
        map3.put("isHomePage", String.valueOf(1));
        map3.put("isSug", "1");
        if (!TextUtils.isEmpty(str2)) {
            map3.put("sessionId", str2);
            intent.putExtra("sessionId", str2);
        }
        String str3 = (String) map.get("subSessionId");
        map3.put("subSessionId", str3);
        intent.putExtra("subSessionId", str3);
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        intent.putExtra("rawUrl", mh4.l2.e(mapC, 0));
        intent.putExtra("ftsQuery", inEditTextQuery);
        intent.putExtra("tabId", str);
        intent.putExtra("key_load_js_without_delay", true);
        intent.putExtra("ftsneedkeyboard", true);
        intent.putExtra("key_search_icon_and_hint_fix_default", true);
        intent.putExtra("ftsInitToSearch", true);
        intent.putExtra("hideSearchInput", false);
        oq4.l.y(com.tencent.mm.sdk.platformtools.a3.f181960a, intent);
    }
}
