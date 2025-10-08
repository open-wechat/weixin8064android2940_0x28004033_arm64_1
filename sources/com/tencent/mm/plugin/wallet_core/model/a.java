package com.tencent.mm.plugin.wallet_core.model;

import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class a {

    /* renamed from: a */
    public int f169787a;

    /* renamed from: b */
    public Orders.ShowInfo f169788b;

    public static a a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        a aVar = new a();
        aVar.f169787a = jSONObject.optInt(d4.COL_ID);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("show_info");
        if (jSONObjectOptJSONObject != null) {
            Orders.ShowInfo showInfo = new Orders.ShowInfo();
            showInfo.f169775d = jSONObjectOptJSONObject.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
            showInfo.f169776e = jSONObjectOptJSONObject.optString("value");
            showInfo.f169783o = jSONObjectOptJSONObject.optInt("value_attr");
            showInfo.f169777f = jSONObjectOptJSONObject.optString("name_color");
            showInfo.f169778g = jSONObjectOptJSONObject.optString("value_color");
            aVar.f169788b = showInfo;
        }
        return aVar;
    }
}
