package q51;

import android.graphics.Color;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import io.flutter.plugin.editing.SpellCheckPlugin;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class k extends b {
    public static final int CTRL_INDEX = 134;
    public static final String NAME = "addMapLines";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        r51.z1 z1Var;
        int i17;
        boolean z16;
        r51.z1 z1Var2;
        String str3;
        String str4;
        Class<l21.e> cls;
        k kVar = this;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar2 = lVar;
        Class<l21.e> cls2 = l21.e.class;
        String str5 = "segmentTexts";
        String str6 = "colorList";
        String str7 = "";
        super.A(lVar, jSONObject, i16);
        String str8 = "MicroMsg.JsApiAddMapLines";
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiAddMapLines", "data is null", null);
            lVar2.a(i16, kVar.o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiAddMapLines", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiAddMapLines", "mapView is null, return", null);
            lVar2.a(i16, kVar.o("fail:mapview is null"));
            return;
        }
        try {
            if (!jSONObject.has("lines")) {
                str = "MicroMsg.JsApiAddMapLines";
                try {
                    m2.e(str, "data has not lines info", null);
                    String strO = o("ok");
                    r51.n1 n1Var = (r51.n1) y2VarE;
                    n1Var.getClass();
                    C(lVar, i16, strO, true, n1Var instanceof r81.h);
                } catch (Exception e16) {
                    e = e16;
                    kVar = this;
                    m2.e(str, "parse lines error, exception : %s", e);
                    String strO2 = kVar.o("fail:internal error");
                    r51.n1 n1Var2 = (r51.n1) y2VarE;
                    n1Var2.getClass();
                    C(lVar, i16, strO2, false, n1Var2 instanceof r81.h);
                    return;
                }
            }
            try {
                if (jSONObject.optBoolean("clear", true)) {
                    ((r51.n1) y2VarE).K();
                }
                JSONArray jSONArray = new JSONArray(jSONObject.optString("lines"));
                int i18 = 0;
                while (i18 < jSONArray.length()) {
                    JSONObject jSONObject2 = (JSONObject) jSONArray.get(i18);
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray2 = new JSONArray(jSONObject2.optString("points"));
                    int i19 = 0;
                    while (i19 < jSONArray2.length()) {
                        try {
                            JSONObject jSONObject3 = jSONArray2.getJSONObject(i19);
                            JSONArray jSONArray3 = jSONArray2;
                            ArrayList arrayList2 = arrayList;
                            double dF = x8.F(jSONObject3.optString("latitude"), 0.0d);
                            double dF2 = x8.F(jSONObject3.optString("longitude"), 0.0d);
                            int i26 = i18;
                            JSONObject jSONObject4 = jSONObject2;
                            int i27 = i19;
                            JSONArray jSONArray4 = jSONArray;
                            arrayList2.add(new j(this, dF, dF2));
                            i19 = i27 + 1;
                            arrayList = arrayList2;
                            jSONObject2 = jSONObject4;
                            jSONArray = jSONArray4;
                            i18 = i26;
                            jSONArray2 = jSONArray3;
                        } catch (Exception e17) {
                            e = e17;
                            kVar = this;
                            str = str8;
                            m2.e(str, "parse lines error, exception : %s", e);
                            String strO22 = kVar.o("fail:internal error");
                            r51.n1 n1Var22 = (r51.n1) y2VarE;
                            n1Var22.getClass();
                            C(lVar, i16, strO22, false, n1Var22 instanceof r81.h);
                            return;
                        }
                    }
                    ArrayList arrayList3 = arrayList;
                    int i28 = i18;
                    JSONObject jSONObject5 = jSONObject2;
                    JSONArray jSONArray5 = jSONArray;
                    ArrayList arrayList4 = new ArrayList();
                    if (jSONObject5.has(str6)) {
                        JSONArray jSONArray6 = new JSONArray(jSONObject5.optString(str6));
                        for (int i29 = 0; i29 < jSONArray6.length(); i29++) {
                            String string = jSONArray6.getString(i29);
                            int color = Color.parseColor("#000000");
                            try {
                                color = zc1.z.l(string);
                            } catch (Exception unused) {
                            }
                            arrayList4.add(Integer.valueOf(color));
                        }
                        if (arrayList4.size() > 0 && arrayList4.size() < arrayList3.size() - 1) {
                            int iIntValue = ((Integer) arrayList4.get(arrayList4.size() - 1)).intValue();
                            for (int size = arrayList4.size(); size < arrayList3.size() - 1; size++) {
                                arrayList4.add(Integer.valueOf(iIntValue));
                            }
                        } else if (arrayList4.size() > arrayList3.size() && arrayList3.size() > 0) {
                            for (int size2 = arrayList4.size() - 1; size2 > arrayList3.size() - 1; size2--) {
                                arrayList4.remove(size2);
                            }
                        }
                        m2.j(str8, "colorList size:%d ", Integer.valueOf(arrayList4.size()));
                    }
                    String strOptString = jSONObject5.optString(d4.COL_ID);
                    String strOptString2 = jSONObject5.optString("color", str7);
                    int color2 = Color.parseColor("#000000");
                    try {
                        color2 = zc1.z.l(strOptString2);
                    } catch (Exception unused2) {
                    }
                    int iOptInt = jSONObject5.optInt("style", -1);
                    int iJ = zc1.z.j(jSONObject5, "width", 0);
                    boolean zOptBoolean = jSONObject5.optBoolean("dottedLine", false);
                    String strOptString3 = jSONObject5.optString("borderColor", str7);
                    int color3 = Color.parseColor("#000000");
                    try {
                        color3 = zc1.z.l(strOptString3);
                    } catch (Exception unused3) {
                    }
                    int i36 = color3;
                    String str9 = str6;
                    str2 = str8;
                    try {
                        int iJ2 = zc1.z.j(jSONObject5, "borderWidth", 0);
                        try {
                            boolean zOptBoolean2 = jSONObject5.optBoolean("arrowLine", false);
                            String strOptString4 = jSONObject5.optString("arrowIconPath", str7);
                            String strOptString5 = jSONObject5.optString("revisedArrowIconPath", str7);
                            Class<l21.e> cls3 = cls2;
                            int iJ3 = zc1.z.j(jSONObject5, "arrowGap", 0);
                            String strOptString6 = jSONObject5.optString(oa.b.LEVEL);
                            if (jSONObject5.has("textStyle")) {
                                try {
                                    z1Var = new r51.z1();
                                    i17 = iJ3;
                                    String strOptString7 = jSONObject5.optString("textColor", str7);
                                    int color4 = Color.parseColor("#000000");
                                    try {
                                        color4 = zc1.z.l(strOptString7);
                                    } catch (Exception unused4) {
                                    }
                                    z1Var.f342369a = color4;
                                    String strOptString8 = jSONObject5.optString("strokeColor", str7);
                                    int color5 = Color.parseColor("#FFFFFF");
                                    try {
                                        color5 = zc1.z.l(strOptString8);
                                    } catch (Exception unused5) {
                                    }
                                    z1Var.f342370b = color5;
                                    z1Var.f342371c = jSONObject5.optInt("fontSize", 14);
                                } catch (Exception e18) {
                                    e = e18;
                                    kVar = this;
                                    str = str2;
                                    m2.e(str, "parse lines error, exception : %s", e);
                                    String strO222 = kVar.o("fail:internal error");
                                    r51.n1 n1Var222 = (r51.n1) y2VarE;
                                    n1Var222.getClass();
                                    C(lVar, i16, strO222, false, n1Var222 instanceof r81.h);
                                    return;
                                }
                            } else {
                                i17 = iJ3;
                                z1Var = null;
                            }
                            ArrayList arrayList5 = new ArrayList();
                            if (jSONObject5.has(str5)) {
                                str4 = str7;
                                JSONArray jSONArray7 = new JSONArray(jSONObject5.optString(str5));
                                str3 = str5;
                                int i37 = 0;
                                while (i37 < jSONArray7.length()) {
                                    JSONObject jSONObject6 = jSONArray7.getJSONObject(i37);
                                    JSONArray jSONArray8 = jSONArray7;
                                    r51.y1 y1Var = new r51.y1();
                                    r51.z1 z1Var3 = z1Var;
                                    y1Var.f342365a = jSONObject6.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                                    boolean z17 = zOptBoolean2;
                                    y1Var.f342366b = jSONObject6.optInt(SpellCheckPlugin.START_INDEX_KEY, 0);
                                    y1Var.f342367c = jSONObject6.optInt(SpellCheckPlugin.END_INDEX_KEY, 0);
                                    arrayList5.add(y1Var);
                                    i37++;
                                    jSONArray7 = jSONArray8;
                                    z1Var = z1Var3;
                                    zOptBoolean2 = z17;
                                }
                                z16 = zOptBoolean2;
                                z1Var2 = z1Var;
                            } else {
                                z16 = zOptBoolean2;
                                z1Var2 = z1Var;
                                str3 = str5;
                                str4 = str7;
                            }
                            r51.a2 a2Var = new r51.a2();
                            a2Var.f342056a = strOptString;
                            a2Var.f342068m = iOptInt;
                            ArrayList arrayList6 = new ArrayList();
                            a2Var.f342057b = arrayList6;
                            arrayList6.addAll(arrayList3);
                            a2Var.f342070o = arrayList4;
                            a2Var.f342072q = jSONObject5.optBoolean("enableGradient", false);
                            a2Var.f342058c = color2;
                            a2Var.f342059d = iJ;
                            a2Var.f342060e = zOptBoolean;
                            a2Var.f342061f = i36;
                            a2Var.f342062g = iJ2;
                            boolean z18 = z16;
                            a2Var.f342063h = z18;
                            a2Var.f342069n = i17;
                            if (z18) {
                                cls = cls3;
                                try {
                                    a2Var.f342064i = ((l21.e) lVar.B(cls)).Z(lVar, strOptString4);
                                    a2Var.f342065j = ((l21.e) lVar.B(cls)).Z(lVar, strOptString5);
                                } catch (Exception e19) {
                                    e = e19;
                                    kVar = this;
                                    str = str2;
                                    m2.e(str, "parse lines error, exception : %s", e);
                                    String strO2222 = kVar.o("fail:internal error");
                                    r51.n1 n1Var2222 = (r51.n1) y2VarE;
                                    n1Var2222.getClass();
                                    C(lVar, i16, strO2222, false, n1Var2222 instanceof r81.h);
                                    return;
                                }
                            } else {
                                cls = cls3;
                            }
                            String strOptString9 = jSONObject5.optString("buildingId");
                            String strOptString10 = jSONObject5.optString("floorName");
                            a2Var.f342066k = strOptString9;
                            a2Var.f342067l = strOptString10;
                            a2Var.f342071p = strOptString6;
                            a2Var.f342073r = z1Var2;
                            a2Var.f342074s = arrayList5;
                            ((r51.n1) y2VarE).p(a2Var, (l21.d) lVar.B(l21.d.class));
                            cls2 = cls;
                            lVar2 = lVar;
                            jSONArray = jSONArray5;
                            str6 = str9;
                            str8 = str2;
                            str7 = str4;
                            str5 = str3;
                            i18 = i28 + 1;
                        } catch (Exception e26) {
                            e = e26;
                        }
                    } catch (Exception e27) {
                        e = e27;
                    }
                }
                String strO3 = o("ok");
                r51.n1 n1Var3 = (r51.n1) y2VarE;
                n1Var3.getClass();
                C(lVar, i16, strO3, true, n1Var3 instanceof r81.h);
            } catch (Exception e28) {
                e = e28;
                str2 = str8;
            }
        } catch (Exception e29) {
            e = e29;
        }
    }
}
