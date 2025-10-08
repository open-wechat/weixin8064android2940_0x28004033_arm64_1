package com.tencent.mm.plugin.game.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    public long f131962a = 0;

    /* renamed from: b, reason: collision with root package name */
    public long f131963b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f131964c = -10;

    /* renamed from: d, reason: collision with root package name */
    public final List f131965d = new ArrayList();

    public static p a(String str) {
        p pVar = new p();
        if (x8.K0(str)) {
            return pVar;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            pVar.f131962a = jSONObject.optLong("startTime", 0L);
            pVar.f131963b = jSONObject.optLong("endTime", 0L);
            pVar.f131964c = jSONObject.optInt("basicType", -10);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("msgIdList");
            if (jSONArrayOptJSONArray != null) {
                for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                    ((ArrayList) pVar.f131965d).add(jSONArrayOptJSONArray.optString(i16));
                }
            }
        } catch (JSONException unused) {
        }
        return pVar;
    }
}
