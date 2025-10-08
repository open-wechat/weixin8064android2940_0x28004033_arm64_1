package com.tencent.mm.plugin.websearch;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f171680d;

    public w(d0 d0Var, Map map) {
        this.f171680d = map;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Map map = this.f171680d;
        if (map != null && map.size() > 0) {
            try {
                jSONObject.put("requestId", map.get("requestId"));
                jSONObject.put("searchId", map.get("searchId"));
                jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, map.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE));
                jSONObject.put("type", map.get("type"));
                jSONObject.put("url", map.get("url"));
                jSONObject.put("parentSearchID", map.get("parentSearchID"));
            } catch (JSONException e16) {
                m2.n("MicroMsg.WebSearch.FTSWebSearchLogic", e16, "", new Object[0]);
            }
        }
        m2.j("MicroMsg.WebSearch.FTSWebSearchLogic", "searchData, " + jSONObject.toString(), null);
        r4.H(a3.e()).putString("sos_fts_search_data_tmp", jSONObject.toString());
    }
}
