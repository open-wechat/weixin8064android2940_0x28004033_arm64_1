package com.tencent.mapsdk.internal;

import com.tencent.map.tools.json.JsonParser;
import com.tencent.map.tools.json.JsonUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class qg implements JsonParser {

    /* renamed from: a, reason: collision with root package name */
    public boolean f32363a;

    /* renamed from: b, reason: collision with root package name */
    public List<qi> f32364b;

    private boolean a() {
        return this.f32363a;
    }

    private List<qi> b() {
        return this.f32364b;
    }

    @Override // com.tencent.map.tools.json.JsonParser
    public void parse(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f32363a = jSONObject.optInt("enable", 0) == 1;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("layers");
            if (jSONArrayOptJSONArray != null) {
                this.f32364b = JsonUtils.parseToList(jSONArrayOptJSONArray, qi.class, new Object[0]);
            }
        }
    }
}
