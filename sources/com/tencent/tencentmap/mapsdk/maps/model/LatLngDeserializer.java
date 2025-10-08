package com.tencent.tencentmap.mapsdk.maps.model;

import com.tencent.map.tools.json.JsonParser;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONStringer;

/* loaded from: classes11.dex */
public class LatLngDeserializer implements JsonParser.Deserializer<LatLng> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tencent.map.tools.json.JsonParser.Deserializer
    public LatLng deserialize(Object obj, String str, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (obj2 instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj2;
            return new LatLng(jSONObject.optDouble("lat"), jSONObject.optDouble("lng"));
        }
        if (obj2 instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj2;
            if (jSONArray.length() < 2) {
                return null;
            }
            return jSONArray.length() > 2 ? new LatLng(jSONArray.getDouble(0), jSONArray.getDouble(1), jSONArray.getDouble(2)) : new LatLng(jSONArray.getDouble(0), jSONArray.getDouble(1));
        }
        if (!(obj2 instanceof JSONStringer) && !(obj2 instanceof String)) {
            return null;
        }
        String[] strArrSplit = obj2.toString().split(",");
        if (strArrSplit.length < 2) {
            return null;
        }
        return strArrSplit.length > 2 ? new LatLng(Double.parseDouble(strArrSplit[0]), Double.parseDouble(strArrSplit[1]), Double.parseDouble(strArrSplit[2])) : new LatLng(Double.parseDouble(strArrSplit[0]), Double.parseDouble(strArrSplit[1]));
    }
}
