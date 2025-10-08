package com.tencent.mapsdk.internal;

import android.text.TextUtils;
import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.JsonParser;
import com.tencent.map.tools.json.annotation.Json;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngDeserializer;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes11.dex */
public final class px extends JsonComposer {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = "detail")
    public d f32245a;

    public static final class a extends JsonComposer {

        /* renamed from: a, reason: collision with root package name */
        @Json(name = "aoi_latitude")
        String f32246a;

        /* renamed from: b, reason: collision with root package name */
        @Json(name = "aoi_longitude")
        String f32247b;

        /* renamed from: c, reason: collision with root package name */
        @Json(name = "area")
        b f32248c;

        public final String toString() {
            StringBuffer stringBuffer = new StringBuffer("PoiArea{latitude=");
            stringBuffer.append(this.f32246a);
            stringBuffer.append(", longitude=");
            stringBuffer.append(this.f32247b);
            stringBuffer.append(", area=");
            stringBuffer.append(this.f32248c);
            stringBuffer.append('}');
            return stringBuffer.toString();
        }
    }

    public static final class b extends JsonComposer implements JsonParser.Deserializer<List<List<LatLng>>> {

        /* renamed from: a, reason: collision with root package name */
        @Json(name = "type")
        String f32249a;

        /* renamed from: b, reason: collision with root package name */
        @Json(deserializer = b.class, name = "coordinates")
        List<List<LatLng>> f32250b;

        private static List<List<LatLng>> a(Object obj) throws JSONException {
            ArrayList arrayList = null;
            if (obj == null) {
                return null;
            }
            if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i16 = 0; i16 < length; i16++) {
                    Object obj2 = jSONArray.get(i16);
                    ArrayList arrayList2 = new ArrayList();
                    if (obj2 instanceof JSONArray) {
                        JSONArray jSONArray2 = (JSONArray) obj2;
                        int length2 = jSONArray2.length();
                        for (int i17 = 0; i17 < length2; i17++) {
                            Object obj3 = jSONArray2.get(i17);
                            if (obj3 instanceof JSONArray) {
                                JSONArray jSONArray3 = (JSONArray) obj3;
                                if (jSONArray3.length() == 2) {
                                    arrayList2.add(new LatLng(jSONArray3.optDouble(1), jSONArray3.optDouble(0)));
                                }
                            }
                        }
                        if (arrayList2.size() != length2) {
                            LogUtil.d("coordinates's data deserialize error!!");
                        }
                    }
                    arrayList.add(arrayList2);
                }
                if (arrayList.size() != length) {
                    LogUtil.d("coordinates's area deserialize error!!");
                }
            }
            return arrayList;
        }

        @Override // com.tencent.map.tools.json.JsonParser.Deserializer
        public final /* synthetic */ List<List<LatLng>> deserialize(Object obj, String str, Object obj2) throws JSONException {
            if (obj2 == null || !(obj2 instanceof JSONArray)) {
                return null;
            }
            JSONArray jSONArray = (JSONArray) obj2;
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                Object obj3 = jSONArray.get(i16);
                ArrayList arrayList2 = new ArrayList();
                if (obj3 instanceof JSONArray) {
                    JSONArray jSONArray2 = (JSONArray) obj3;
                    int length2 = jSONArray2.length();
                    for (int i17 = 0; i17 < length2; i17++) {
                        Object obj4 = jSONArray2.get(i17);
                        if (obj4 instanceof JSONArray) {
                            JSONArray jSONArray3 = (JSONArray) obj4;
                            if (jSONArray3.length() == 2) {
                                arrayList2.add(new LatLng(jSONArray3.optDouble(1), jSONArray3.optDouble(0)));
                            }
                        }
                    }
                    if (arrayList2.size() != length2) {
                        LogUtil.d("coordinates's data deserialize error!!");
                    }
                }
                arrayList.add(arrayList2);
            }
            if (arrayList.size() != length) {
                LogUtil.d("coordinates's area deserialize error!!");
            }
            return arrayList;
        }

        public final String toString() {
            int[] iArr;
            List<List<LatLng>> list = this.f32250b;
            int i16 = 0;
            if (list != null) {
                int size = list.size();
                iArr = new int[size];
                while (i16 < size) {
                    iArr[i16] = this.f32250b.get(i16).size();
                    i16++;
                }
                i16 = size;
            } else {
                iArr = null;
            }
            StringBuffer stringBuffer = new StringBuffer("AreaData{type='");
            stringBuffer.append(this.f32249a);
            stringBuffer.append("', coordinates=");
            stringBuffer.append(i16);
            stringBuffer.append("#");
            stringBuffer.append(Arrays.toString(iArr));
            stringBuffer.append('}');
            return stringBuffer.toString();
        }
    }

    public static class c extends JsonComposer {

        /* renamed from: a, reason: collision with root package name */
        @Json(name = "fill_color")
        String f32251a;

        /* renamed from: b, reason: collision with root package name */
        @Json(name = "stroke_color")
        String f32252b;

        /* renamed from: c, reason: collision with root package name */
        @Json(name = "stroke_width")
        int f32253c;

        public final String toString() {
            StringBuffer stringBuffer = new StringBuffer("AoiStyle{fillColor='");
            stringBuffer.append(this.f32251a);
            stringBuffer.append("', strokeColor='");
            stringBuffer.append(this.f32252b);
            stringBuffer.append("', strokeWidth=");
            stringBuffer.append(this.f32253c);
            stringBuffer.append('}');
            return stringBuffer.toString();
        }
    }

    public static class d extends JsonComposer {

        /* renamed from: a, reason: collision with root package name */
        @Json(ignore = true)
        public int f32254a = -1;

        /* renamed from: b, reason: collision with root package name */
        @Json(name = "uid")
        String f32255b;

        /* renamed from: c, reason: collision with root package name */
        @Json(name = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME)
        String f32256c;

        /* renamed from: d, reason: collision with root package name */
        @Json(name = "alias")
        String f32257d;

        /* renamed from: e, reason: collision with root package name */
        @Json(name = "type")
        String f32258e;

        /* renamed from: f, reason: collision with root package name */
        @Json(name = "styles")
        List<e> f32259f;

        /* renamed from: g, reason: collision with root package name */
        @Json(name = "shinei_id")
        String f32260g;

        /* renamed from: h, reason: collision with root package name */
        @Json(deserializer = LatLngDeserializer.class, name = oa.b.LOCATION)
        LatLng f32261h;

        /* renamed from: i, reason: collision with root package name */
        @Json(name = "aoi_info")
        a f32262i;

        /* renamed from: j, reason: collision with root package name */
        @Json(name = "sub_pois")
        public List<d> f32263j;

        public final String a() {
            return !TextUtils.isEmpty(this.f32257d) ? this.f32257d : this.f32256c;
        }

        public final String toString() {
            StringBuffer stringBuffer = new StringBuffer("PoiDetail{displayId=");
            stringBuffer.append(this.f32254a);
            stringBuffer.append(", poiId='");
            stringBuffer.append(this.f32255b);
            stringBuffer.append("', name='");
            stringBuffer.append(this.f32256c);
            stringBuffer.append("', alias='");
            stringBuffer.append(this.f32257d);
            stringBuffer.append("', type='");
            stringBuffer.append(this.f32258e);
            stringBuffer.append("', poiStyles=");
            stringBuffer.append(this.f32259f);
            stringBuffer.append(", indoorId='");
            stringBuffer.append(this.f32260g);
            stringBuffer.append("', point=");
            stringBuffer.append(this.f32261h);
            stringBuffer.append(", poiArea=");
            stringBuffer.append(this.f32262i);
            stringBuffer.append(", subPois=");
            stringBuffer.append(this.f32263j);
            stringBuffer.append('}');
            return stringBuffer.toString();
        }
    }

    public static class e extends JsonComposer {

        /* renamed from: a, reason: collision with root package name */
        @Json(ignore = true)
        BitmapDescriptor f32264a;

        /* renamed from: b, reason: collision with root package name */
        @Json(ignore = true)
        BitmapDescriptor f32265b;

        /* renamed from: c, reason: collision with root package name */
        @Json(name = "style_class")
        int f32266c;

        /* renamed from: d, reason: collision with root package name */
        @Json(name = "icon_url")
        String f32267d;

        /* renamed from: e, reason: collision with root package name */
        @Json(name = "icon_type")
        int f32268e;

        /* renamed from: f, reason: collision with root package name */
        @Json(name = "font_color")
        String f32269f;

        /* renamed from: g, reason: collision with root package name */
        @Json(name = "font_size")
        int f32270g;

        /* renamed from: h, reason: collision with root package name */
        @Json(name = "font_stroke_color")
        String f32271h;

        /* renamed from: i, reason: collision with root package name */
        @Json(name = "font_stroke_width")
        int f32272i;

        /* renamed from: j, reason: collision with root package name */
        @Json(name = oa.b.LEVEL)
        int f32273j;

        /* renamed from: k, reason: collision with root package name */
        @Json(name = "zindex")
        int f32274k;

        /* renamed from: l, reason: collision with root package name */
        @Json(name = "aoi")
        c f32275l;

        public final String toString() {
            StringBuffer stringBuffer = new StringBuffer("PoiStyle{icon=");
            stringBuffer.append(this.f32264a);
            stringBuffer.append(", type=");
            stringBuffer.append(this.f32266c);
            stringBuffer.append(", iconUrl='");
            stringBuffer.append(this.f32267d);
            stringBuffer.append("', iconDisplayType=");
            stringBuffer.append(this.f32268e);
            stringBuffer.append(", fontColor='");
            stringBuffer.append(this.f32269f);
            stringBuffer.append("', fontSize=");
            stringBuffer.append(this.f32270g);
            stringBuffer.append(", fontStrokeColor='");
            stringBuffer.append(this.f32271h);
            stringBuffer.append("', fontStrokeWidth=");
            stringBuffer.append(this.f32272i);
            stringBuffer.append(", level=");
            stringBuffer.append(this.f32273j);
            stringBuffer.append(", zindex=");
            stringBuffer.append(this.f32274k);
            stringBuffer.append(", aoiStyle=");
            stringBuffer.append(this.f32275l);
            stringBuffer.append('}');
            return stringBuffer.toString();
        }
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("AoiInfo{poiDetail=");
        stringBuffer.append(this.f32245a);
        stringBuffer.append('}');
        return stringBuffer.toString();
    }
}
