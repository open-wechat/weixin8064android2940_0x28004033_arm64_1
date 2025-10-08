package qw1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;
import qy1.d;
import ym5.l;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: a */
    public final Map f340566a = new HashMap();

    /* renamed from: b */
    public final Map f340567b = new HashMap();

    /* renamed from: c */
    public final Map f340568c = new HashMap();

    /* renamed from: d */
    public final Map f340569d = new HashMap();

    public a() {
        String[] strArrSplit;
        String str;
        String[] strArrSplit2;
        String[] strArrSplit3;
        String[] strArrSplit4;
        r4 r4VarH = r4.H("mmkv_name_edge_computing_breaker_" + d.g().m());
        if (r4VarH == null) {
            return;
        }
        HashMap map = new HashMap();
        String string = r4VarH.getString("mmkv_key_script_config_recorder", "");
        char c16 = 0;
        char c17 = 1;
        String str2 = ",";
        if (!l.e(string) && (strArrSplit3 = string.split(";")) != null && strArrSplit3.length > 0) {
            int length = strArrSplit3.length;
            int i16 = 0;
            while (i16 < length) {
                String str3 = strArrSplit3[i16];
                try {
                    if (!l.e(str3) && (strArrSplit4 = str3.split(",")) != null && strArrSplit4.length > 0) {
                        map.put(strArrSplit4[c16], Long.valueOf(x8.U(strArrSplit4[c17], 0L)));
                    }
                } catch (Exception e16) {
                    m2.e("EdgeComputingConfigBreaker", "[EdgeComputingConfigBreaker] initRecorder scriptConfigRecorder throw Exception : " + e16.getMessage() + ", record : " + str3, null);
                }
                i16++;
                c16 = 0;
                c17 = 1;
            }
        }
        HashMap map2 = new HashMap();
        String string2 = r4VarH.getString("mmkv_key_sql_config_recorder", "");
        if (!l.e(string2) && (strArrSplit = string2.split(";")) != null && strArrSplit.length > 0) {
            int length2 = strArrSplit.length;
            int i17 = 0;
            while (i17 < length2) {
                String str4 = strArrSplit[i17];
                try {
                    if (l.e(str4) || (strArrSplit2 = str4.split(str2)) == null || strArrSplit2.length <= 0) {
                        str = str2;
                    } else {
                        try {
                            str = str2;
                            try {
                                map2.put(strArrSplit2[0], Long.valueOf(x8.U(strArrSplit2[1], 0L)));
                            } catch (Exception e17) {
                                e = e17;
                                m2.e("EdgeComputingConfigBreaker", "[EdgeComputingConfigBreaker] initRecorder sqlConfigRecorder throw Exception : " + e.getMessage() + ", record : " + str4, null);
                                i17++;
                                str2 = str;
                            }
                        } catch (Exception e18) {
                            e = e18;
                            str = str2;
                            m2.e("EdgeComputingConfigBreaker", "[EdgeComputingConfigBreaker] initRecorder sqlConfigRecorder throw Exception : " + e.getMessage() + ", record : " + str4, null);
                            i17++;
                            str2 = str;
                        }
                    }
                } catch (Exception e19) {
                    e = e19;
                    str = str2;
                }
                i17++;
                str2 = str;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (String str5 : map.keySet()) {
            if (jCurrentTimeMillis - ((Long) map.get(str5)).longValue() < 129600000) {
                ((HashMap) this.f340566a).put(str5, Long.valueOf(jCurrentTimeMillis));
                ((HashMap) this.f340568c).put(str5, Long.valueOf(jCurrentTimeMillis));
                m2.e("EdgeComputingConfigBreaker", "[EdgeComputingConfigBreaker] initRecorder errorScriptConfigRecord : " + str5 + ", time : " + jCurrentTimeMillis, null);
            }
        }
        for (String str6 : map2.keySet()) {
            if (jCurrentTimeMillis - ((Long) map2.get(str6)).longValue() < 129600000) {
                ((HashMap) this.f340567b).put(str6, Long.valueOf(jCurrentTimeMillis));
                ((HashMap) this.f340569d).put(str6, Long.valueOf(jCurrentTimeMillis));
                m2.e("EdgeComputingConfigBreaker", "[EdgeComputingConfigBreaker] initRecorder errorSqlConfigRecord : " + str6 + ", time : " + jCurrentTimeMillis, null);
            }
        }
        a();
    }

    public final void a() {
        r4 r4VarH = r4.H("mmkv_name_edge_computing_breaker_" + d.g().m());
        if (r4VarH == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        HashMap map = (HashMap) this.f340568c;
        for (String str : map.keySet()) {
            sb6.append(str);
            sb6.append(",");
            sb6.append(map.get(str));
            sb6.append(";");
        }
        r4VarH.putString("mmkv_key_script_config_recorder", sb6.toString());
        StringBuilder sb7 = new StringBuilder();
        HashMap map2 = (HashMap) this.f340569d;
        for (String str2 : map2.keySet()) {
            sb7.append(str2);
            sb7.append(",");
            sb7.append(map2.get(str2));
            sb7.append(";");
        }
        r4VarH.putString("mmkv_key_sql_config_recorder", sb7.toString());
    }
}
