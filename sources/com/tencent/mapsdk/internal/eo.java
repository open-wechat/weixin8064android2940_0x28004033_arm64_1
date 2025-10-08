package com.tencent.mapsdk.internal;

import com.tencent.map.sdk.utilities.visualization.datamodels.WeightedLatLng;
import com.tencent.map.tools.json.JsonParser;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes11.dex */
public final class eo implements JsonParser.Deserializer<List<WeightedLatLng>> {
    private static List<WeightedLatLng> a(List<Double> list) {
        if (list.size() < 3) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new WeightedLatLng(new LatLng(list.get(0).doubleValue(), list.get(1).doubleValue()), list.get(2).doubleValue()));
        for (int i16 = 3; i16 < list.size(); i16 += 3) {
            WeightedLatLng weightedLatLng = (WeightedLatLng) arrayList.get((i16 / 3) - 1);
            double dDoubleValue = weightedLatLng.getPoint().latitude + (list.get(i16).doubleValue() / 1000000.0d);
            double dDoubleValue2 = weightedLatLng.getPoint().longitude + (list.get(i16 + 1).doubleValue() / 1000000.0d);
            arrayList.add(new WeightedLatLng(new LatLng(dDoubleValue, dDoubleValue2), weightedLatLng.getIntensity() + (list.get(i16 + 2).doubleValue() / 100.0d)));
        }
        return arrayList;
    }

    @Override // com.tencent.map.tools.json.JsonParser.Deserializer
    public final /* synthetic */ List<WeightedLatLng> deserialize(Object obj, String str, Object obj2) {
        if (obj2 == null || !(obj2 instanceof JSONArray)) {
            return null;
        }
        JSONArray jSONArray = (JSONArray) obj2;
        if (jSONArray.length() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            arrayList.add(Double.valueOf(jSONArray.optDouble(i16)));
        }
        return a((List<Double>) arrayList);
    }

    private static List<WeightedLatLng> a(Object obj) {
        if (obj != null && (obj instanceof JSONArray)) {
            JSONArray jSONArray = (JSONArray) obj;
            if (jSONArray.length() > 0) {
                ArrayList arrayList = new ArrayList();
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    arrayList.add(Double.valueOf(jSONArray.optDouble(i16)));
                }
                return a((List<Double>) arrayList);
            }
        }
        return null;
    }
}
