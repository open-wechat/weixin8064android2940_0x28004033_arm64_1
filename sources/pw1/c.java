package pw1;

import android.util.Base64;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class c {
    public final String a(Map map, String str, String str2, String str3) {
        if (!ym5.l.e(str) && !ym5.l.e(str2)) {
            String str4 = str + "_" + str2;
            if (map != null && map.containsKey(str4)) {
                return (String) map.get(str4);
            }
        }
        return str3;
    }

    public ww1.b b(String str, qy1.a aVar) throws NumberFormatException {
        String str2;
        if (ym5.l.e(str) || aVar == null) {
            return null;
        }
        kw1.i.a("EdgeComputingConfigParser", "[EdgeComputingConfigParser] parseNewScriptExptConfig configID : " + str);
        try {
            int i16 = Integer.parseInt(a(aVar.f340907r, "ECDataSourceType", str, "0"));
            int i17 = Integer.parseInt(a(aVar.f340907r, "ECDataSourceID", str, "0"));
            int i18 = Integer.parseInt(a(aVar.f340907r, "ECReportID", str, "0"));
            int i19 = Integer.parseInt(a(aVar.f340907r, "ECIsInstantReport", str, "0"));
            int i26 = Integer.parseInt(a(aVar.f340907r, "ECIsRepeat", str, "1"));
            int i27 = Integer.parseInt(a(aVar.f340907r, "ECRunPeriod", str, "0"));
            int i28 = Integer.parseInt(a(aVar.f340907r, "ECDbExpireTime", str, "0"));
            String strA = a(aVar.f340907r, "ECScriptMD5", str, "");
            String strA2 = a(aVar.f340907r, "ECScriptUrl", str, "");
            str2 = "EdgeComputingConfigParser";
            try {
                int i29 = Integer.parseInt(a(aVar.f340907r, "ECReportMethod", str, "0"));
                JSONArray jSONArray = new JSONArray(a(aVar.f340907r, "ECFields", str, ""));
                if (!ym5.l.e(strA2) && !ym5.l.e(strA)) {
                    ww1.b bVar = new ww1.b();
                    bVar.f417760a = str;
                    bVar.f417761b = i16;
                    bVar.f417762c = i17;
                    bVar.f417763d = i18;
                    bVar.f417765f = i19;
                    bVar.f417766g = i26;
                    bVar.f417767h = i27;
                    bVar.f417768i = i28;
                    bVar.f417773n = strA;
                    bVar.f417771l = strA2;
                    bVar.f417769j = i29;
                    bVar.f417764e = new ArrayList();
                    if (jSONArray.length() > 0) {
                        ww1.a aVar2 = new ww1.a();
                        aVar2.f417757a = 0;
                        aVar2.f417759c = "report_time_ec";
                        aVar2.f417758b = 2;
                        bVar.f417764e.add(aVar2);
                        for (int i36 = 0; i36 < jSONArray.length(); i36++) {
                            ww1.a aVarC = c(jSONArray.getJSONObject(i36));
                            if (aVarC != null) {
                                bVar.f417764e.add(aVarC);
                            }
                        }
                        Collections.sort(bVar.f417764e, new a(this));
                    }
                    xw1.a.f(true);
                    return bVar;
                }
                return null;
            } catch (Exception e16) {
                e = e16;
                xw1.a.f(false);
                m2.e(str2, "[EdgeComputingConfigParser] parseScriptJsonConfig throw Exception : " + e.getMessage(), null);
                return null;
            }
        } catch (Exception e17) {
            e = e17;
            str2 = "EdgeComputingConfigParser";
        }
    }

    public final ww1.a c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        kw1.i.a("EdgeComputingConfigParser", "[EdgeComputingConfigParser] parseNewScriptFieldConfig fieldConfigJson : " + jSONObject.toString());
        try {
            int iOptInt = jSONObject.optInt(d4.COL_ID, 0);
            String strOptString = jSONObject.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "");
            String strOptString2 = jSONObject.optString("type", "");
            if (!ym5.l.e(strOptString) && !ym5.l.e(strOptString2) && iOptInt > 21) {
                ww1.a aVar = new ww1.a();
                aVar.f417757a = iOptInt - 21;
                aVar.f417759c = strOptString == null ? null : strOptString.toLowerCase();
                if (ym5.l.c("unsigned int", strOptString2) || ym5.l.c("long long", strOptString2)) {
                    aVar.f417758b = 2;
                } else if (ym5.l.c("char[1024]", strOptString2)) {
                    aVar.f417758b = 0;
                } else if (ym5.l.c("int", strOptString2)) {
                    aVar.f417758b = 1;
                }
                return aVar;
            }
            return null;
        } catch (Exception e16) {
            m2.e("EdgeComputingConfigParser", "[EdgeComputingConfigParser] parseNewScriptFieldConfig throw Exception : " + e16.getMessage() + ", fieldConfigJson : " + jSONObject.toString(), null);
            return null;
        }
    }

    public ww1.c d(String str, qy1.a aVar) throws NumberFormatException {
        if (!ym5.l.e(str) && aVar != null) {
            kw1.i.a("EdgeComputingConfigParser", "[EdgeComputingConfigParser] parseNewSqlExptConfig configID : " + str);
            try {
                int i16 = Integer.parseInt(a(aVar.f340907r, "ECReportID", str, "0"));
                String strA = a(aVar.f340907r, "ECScriptUrl", str, "");
                String strA2 = a(aVar.f340907r, "ECDbPath", str, "");
                String strA3 = a(aVar.f340907r, "ECScriptMD5", str, "");
                int i17 = Integer.parseInt(a(aVar.f340907r, "ECReportMethod", str, "0"));
                if (i16 > 0 && !ym5.l.e(strA) && !ym5.l.e(strA3)) {
                    ww1.c cVar = new ww1.c();
                    cVar.f417774a = str;
                    cVar.f417778e = strA2;
                    cVar.f417777d = strA;
                    cVar.f417781h = strA3;
                    cVar.f417775b = i16;
                    cVar.f417779f = i17;
                    xw1.a.i(true);
                    return cVar;
                }
                return null;
            } catch (Exception e16) {
                xw1.a.i(false);
                m2.e("EdgeComputingConfigParser", "[EdgeComputingConfigParser] parseSqlJsonConfig throw Exception : " + e16.getMessage(), null);
            }
        }
        return null;
    }

    public final ww1.a e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        kw1.i.a("EdgeComputingConfigParser", "[EdgeComputingConfigParser] parseScriptFieldConfig fieldConfigJson : " + jSONObject.toString());
        try {
            int iOptInt = jSONObject.optInt(oa.b.INDEX, 0);
            String strOptString = jSONObject.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "");
            int iOptInt2 = jSONObject.optInt("type", 0);
            if (ym5.l.e(strOptString)) {
                return null;
            }
            ww1.a aVar = new ww1.a();
            aVar.f417757a = iOptInt;
            aVar.f417759c = strOptString == null ? null : strOptString.toLowerCase();
            aVar.f417758b = iOptInt2;
            return aVar;
        } catch (Exception e16) {
            m2.e("EdgeComputingConfigParser", "[EdgeComputingConfigParser] parseScriptFieldConfig throw Exception : " + e16.getMessage() + ", fieldConfigJson : " + jSONObject.toString(), null);
            return null;
        }
    }

    public ww1.b f(String str, String str2) {
        String str3;
        if (ym5.l.e(str) || ym5.l.e(str2)) {
            return null;
        }
        kw1.i.a("EdgeComputingConfigParser", "[EdgeComputingConfigParser] parseScriptJsonConfig configID : " + str + ", json : " + str2);
        try {
            JSONObject jSONObject = new JSONObject(str2);
            int iOptInt = jSONObject.optInt("dataSourceType", 0);
            int iOptInt2 = jSONObject.optInt("dataSourceID", 0);
            int iOptInt3 = jSONObject.optInt("reportID", 0);
            int iOptInt4 = jSONObject.optInt("isInstantReport", 0);
            int iOptInt5 = jSONObject.optInt("isRepeat", 1);
            int iOptInt6 = jSONObject.optInt("runPeriod", 0);
            int iOptInt7 = jSONObject.optInt("dbExpireTime", 0);
            int iOptInt8 = jSONObject.optInt("reportMethod", 0);
            String strOptString = jSONObject.optString("scriptMD5", "");
            str3 = "EdgeComputingConfigParser";
            try {
                String strOptString2 = jSONObject.optString("script", "");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("fields");
                if (!ym5.l.e(strOptString2) && !ym5.l.e(strOptString)) {
                    ww1.b bVar = new ww1.b();
                    bVar.f417760a = str;
                    bVar.f417761b = iOptInt;
                    bVar.f417762c = iOptInt2;
                    bVar.f417763d = iOptInt3;
                    bVar.f417765f = iOptInt4;
                    bVar.f417766g = iOptInt5;
                    bVar.f417767h = iOptInt6;
                    bVar.f417768i = iOptInt7;
                    bVar.f417769j = iOptInt8;
                    bVar.f417773n = strOptString;
                    bVar.f417770k = new String(Base64.decode(strOptString2, 0), rv.f32703b);
                    bVar.f417772m = str2;
                    bVar.f417764e = new ArrayList();
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                        ww1.a aVar = new ww1.a();
                        aVar.f417757a = 0;
                        aVar.f417759c = "report_time_ec";
                        aVar.f417758b = 2;
                        bVar.f417764e.add(aVar);
                        for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                            ww1.a aVarE = e(jSONArrayOptJSONArray.getJSONObject(i16));
                            if (aVarE != null) {
                                bVar.f417764e.add(aVarE);
                            }
                        }
                        Collections.sort(bVar.f417764e, new b(this));
                    }
                    xw1.a.f(true);
                    return bVar;
                }
                return null;
            } catch (Exception e16) {
                e = e16;
                xw1.a.f(false);
                m2.e(str3, "[EdgeComputingConfigParser] parseScriptJsonConfig throw Exception : " + e.getMessage() + ", json : " + str2, null);
                return null;
            }
        } catch (Exception e17) {
            e = e17;
            str3 = "EdgeComputingConfigParser";
        }
    }

    public ww1.c g(String str, String str2) {
        if (!ym5.l.e(str) && !ym5.l.e(str2)) {
            kw1.i.a("EdgeComputingConfigParser", "[EdgeComputingConfigParser] parseSqlJsonConfig configID : " + str + ", json : " + str2);
            try {
                JSONObject jSONObject = new JSONObject(str2);
                int iOptInt = jSONObject.optInt("reportID", 0);
                String strOptString = jSONObject.optString("sql", "");
                String strOptString2 = jSONObject.optString("dbPath", "");
                String strOptString3 = jSONObject.optString("sqlMD5", "");
                int iOptInt2 = jSONObject.optInt("reportMethod", 0);
                if (iOptInt > 0 && !ym5.l.e(strOptString) && !ym5.l.e(strOptString3)) {
                    ww1.c cVar = new ww1.c();
                    cVar.f417774a = str;
                    cVar.f417778e = strOptString2;
                    cVar.f417776c = strOptString;
                    cVar.f417781h = strOptString3;
                    cVar.f417775b = iOptInt;
                    cVar.f417779f = iOptInt2;
                    cVar.f417780g = str2;
                    xw1.a.i(true);
                    return cVar;
                }
                return null;
            } catch (Exception e16) {
                xw1.a.i(false);
                m2.e("EdgeComputingConfigParser", "[EdgeComputingConfigParser] parseSqlJsonConfig throw Exception : " + e16.getMessage() + ", json : " + str2, null);
            }
        }
        return null;
    }
}
