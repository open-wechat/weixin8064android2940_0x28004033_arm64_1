package com.tencent.mapsdk.internal;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.map.tools.json.JsonParser;
import java.security.SecureRandom;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class qi implements JsonParser {

    /* renamed from: a, reason: collision with root package name */
    public String f32381a;

    /* renamed from: b, reason: collision with root package name */
    public String f32382b;

    /* renamed from: c, reason: collision with root package name */
    public int f32383c;

    /* renamed from: d, reason: collision with root package name */
    public int f32384d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f32385e;

    /* renamed from: f, reason: collision with root package name */
    private String f32386f;

    /* renamed from: g, reason: collision with root package name */
    private String[] f32387g;

    /* renamed from: h, reason: collision with root package name */
    private JSONObject f32388h;

    public final String a(int i16, int i17, int i18) {
        String[] strArr = this.f32387g;
        if (strArr == null || strArr.length == 0) {
            return this.f32386f;
        }
        String strReplace = this.f32386f.replace("{x}", String.valueOf(i16)).replace("{y}", String.valueOf(i17)).replace("{z}", String.valueOf(i18));
        for (String str : this.f32387g) {
            Object objOpt = this.f32388h.opt(str);
            if (objOpt instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) objOpt;
                int length = jSONArray.length() - 0;
                strReplace = strReplace.replace("{" + str + "}", jSONArray.optString(length > 0 ? new SecureRandom().nextInt(length) + 0 : 0, ""));
            } else if ((objOpt instanceof String) || (objOpt instanceof Number)) {
                strReplace = strReplace.replace("{" + str + "}", String.valueOf(objOpt));
            }
        }
        return strReplace;
    }

    @Override // com.tencent.map.tools.json.JsonParser
    public void parse(JSONObject jSONObject) {
        this.f32388h = jSONObject;
        if (jSONObject != null) {
            this.f32381a = jSONObject.optString("layerid");
            this.f32382b = jSONObject.optString(ProviderConstants.API_COLNAME_FEATURE_VERSION);
            this.f32386f = jSONObject.optString("url");
            this.f32383c = jSONObject.optInt("zoom_max", 20);
            this.f32384d = jSONObject.optInt("zoom_min", 1);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("params");
            if (jSONArrayOptJSONArray != null) {
                this.f32387g = new String[jSONArrayOptJSONArray.length()];
                for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                    this.f32387g[i16] = jSONArrayOptJSONArray.optString(i16);
                }
            }
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("CustomLayerModel{mLayerId='");
        stringBuffer.append(this.f32381a);
        stringBuffer.append("', mVersion='");
        stringBuffer.append(this.f32382b);
        stringBuffer.append("', mMaxZoomLevel=");
        stringBuffer.append(this.f32383c);
        stringBuffer.append(", mMinZoomLevel=");
        stringBuffer.append(this.f32384d);
        stringBuffer.append(", mUrl='");
        stringBuffer.append(this.f32386f);
        stringBuffer.append("', mParamsHolders=");
        String[] strArr = this.f32387g;
        stringBuffer.append(strArr == null ? "null" : Arrays.asList(strArr).toString());
        stringBuffer.append(", mVersionUpdated=");
        stringBuffer.append(this.f32385e);
        stringBuffer.append('}');
        return stringBuffer.toString();
    }
}
