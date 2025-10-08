package qy1;

import android.util.Base64;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import gl.y2;
import ht4.e0;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class c extends y2 implements e {
    public static final e0 I = y2.initAutoDBInfo(y2.class);
    public HashMap H = null;

    @Override // qy1.e
    public HashMap B() {
        HashMap map = this.H;
        if (map != null) {
            return map;
        }
        HashMap map2 = null;
        if (!x8.K0(this.field_exptContent)) {
            try {
                Object obj = new JSONObject(this.field_exptContent).get("Args");
                if (obj == null) {
                    return null;
                }
                HashMap map3 = new HashMap();
                try {
                    if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                            E0(map3, jSONArray.getJSONObject(i16), true);
                        }
                    } else if (obj instanceof JSONObject) {
                        E0(map3, (JSONObject) obj, true);
                    }
                    map2 = map3;
                } catch (Exception e16) {
                    e = e16;
                    map2 = map3;
                    m2.e("MicroMsg.ExptItem", "get expt item error [%s] exptId[%d]", e.toString(), Integer.valueOf(this.field_exptId));
                    this.H = map2;
                    return map2;
                }
            } catch (Exception e17) {
                e = e17;
            }
        }
        this.H = map2;
        return map2;
    }

    public final String D0(String str) {
        if (x8.K0(str)) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder(8192);
        int length = str.length();
        int i16 = 0;
        while (i16 < length) {
            char cCharAt = str.charAt(i16);
            if (cCharAt != '^') {
                sb6.append(cCharAt);
                i16++;
            } else {
                int i17 = i16 + 1;
                if (str.charAt(i17) != '^') {
                    int i18 = i16 + 3;
                    String strSubstring = str.substring(i17, i18);
                    int i19 = 0;
                    for (int i26 = 0; i26 < 2; i26++) {
                        i19 *= 64;
                        int iCharAt = strSubstring.charAt(i26);
                        if (iCharAt < 32 || iCharAt > 95) {
                            break;
                        }
                        i19 += iCharAt - 32;
                    }
                    String str2 = str.charAt(i18) + "";
                    int i27 = 0;
                    for (int i28 = 0; i28 < 1; i28++) {
                        i27 *= 64;
                        int iCharAt2 = str2.charAt(i28);
                        if (iCharAt2 < 32 || iCharAt2 > 95) {
                            break;
                        }
                        i27 += iCharAt2 - 32;
                    }
                    int i29 = i27 + 5;
                    int length2 = (sb6.length() - i19) - i29;
                    sb6.append((CharSequence) sb6, length2, i29 + length2);
                    i16 += 4;
                } else {
                    sb6.append("^");
                    i16 += 2;
                }
            }
        }
        return sb6.toString();
    }

    public final void E0(HashMap map, JSONObject jSONObject, boolean z16) {
        byte[] bArrDecode;
        if (jSONObject == null || map == null) {
            return;
        }
        String strOptString = jSONObject.optString("Key");
        String strOptString2 = jSONObject.optString("Val");
        if (x8.K0(strOptString) || x8.K0(strOptString2)) {
            return;
        }
        if (z16 && (bArrDecode = Base64.decode(strOptString2, 0)) != null && bArrDecode.length > 0) {
            if (bArrDecode.length <= 1048576) {
                try {
                    CharBuffer charBufferDecode = Charset.forName(rv.f32703b).decode(ByteBuffer.wrap(bArrDecode));
                    strOptString2 = String.valueOf(charBufferDecode.array(), 0, charBufferDecode.limit());
                } catch (Error | Exception unused) {
                }
            } else {
                m2.e("MicroMsg.ExptItem", "data length more 1M don't parse, reset value. key[%s]", strOptString);
                ql3.f.INSTANCE.idkeyStat(863L, 16L, 1L, false);
                strOptString2 = "";
            }
        }
        map.put(strOptString, strOptString2);
    }

    public boolean F0() {
        int i16 = this.field_subType;
        if (!(i16 == 1)) {
            if (!(i16 == 2)) {
                if (!(i16 == 3)) {
                    if (!(i16 == 4)) {
                        if (!(i16 == 5)) {
                            if (!(i16 == 6)) {
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    public boolean G0() {
        if (this.field_exptSeq < 0) {
            return false;
        }
        long jI1 = x8.i1();
        if (jI1 < this.field_startTime) {
            return false;
        }
        long j16 = this.field_endTime;
        return j16 <= 0 || jI1 <= j16;
    }

    public boolean I0() {
        HashMap map = this.H;
        if (map == null || map.size() <= 0) {
            return false;
        }
        HashMap map2 = this.H;
        StringBuilder sb6 = new StringBuilder("jsoncfg_param_");
        sb6.append(this.field_exptId);
        sb6.append("_report");
        return x8.O((String) map2.get(sb6.toString()), 0) > 0;
    }

    public String J0() {
        String string = "MicroMsg.ExptItem";
        String str = "";
        if (!F0()) {
            return "";
        }
        HashMap map = this.H;
        if (map == null || map.size() <= 0) {
            B();
        }
        HashMap map2 = this.H;
        if (map2 != null && map2.size() > 0) {
            String str2 = "jsoncfg_param_" + this.field_exptId + "_";
            int iO = x8.O((String) map2.get(str2 + "size"), 0);
            if (iO <= 0) {
                return "";
            }
            StringBuilder sb6 = new StringBuilder();
            for (int i16 = 0; i16 < iO; i16++) {
                sb6.append((String) map2.get(str2 + i16));
            }
            String string2 = sb6.toString();
            try {
                if (x8.O((String) map2.get(str2 + "decompress"), 0) > 0) {
                    String strD0 = D0(string2);
                    String strA = z2.a(strD0);
                    String str3 = (String) map2.get(str2 + "md5");
                    if (strA == null || !strA.equalsIgnoreCase(str3)) {
                        ql3.f.INSTANCE.idkeyStat(863L, 12L, 1L, false);
                        m2.e("MicroMsg.ExptItem", "to session config but md5 not right deJson[%s] json[%s]", strD0, string2);
                    } else {
                        str = strD0;
                    }
                } else {
                    string = sb6.toString();
                    str = string;
                }
            } catch (Exception e16) {
                m2.n(string, e16, "tosession config e[%s]", e16.toString());
            }
        }
        return str;
    }

    @Override // qy1.e
    public String L(String str, String str2) {
        return String.format("%d,%d,%d,%d,%d,%s,%s,%d", Integer.valueOf(this.field_exptId), Integer.valueOf(this.field_groupId), Integer.valueOf(this.field_exptSeq), Long.valueOf(this.field_startTime), Long.valueOf(this.field_endTime), str, str2, Long.valueOf(this.field_bucketSrc));
    }

    @Override // qy1.e
    public int e0() {
        return this.field_exptId;
    }

    @Override // gl.y2, ht4.f0
    public e0 getDBInfo() {
        return I;
    }

    @Override // qy1.e
    public boolean n0() {
        int i16 = this.field_exptType;
        if (i16 == 4 || i16 == 10) {
            return false;
        }
        return i16 == 2 || i16 == 130 || (i16 & 2) != 0;
    }

    public String toString() {
        return "{ Id: " + this.field_exptId + " group: " + this.field_groupId + " seq: " + this.field_exptSeq + " checksum: " + this.field_exptCheckSum + " startTime: " + this.field_startTime + " endTime: " + this.field_endTime + " content: " + this.field_exptContent + " type: " + this.field_exptType + " subtype: " + this.field_subType + " bucketSrc: " + this.field_bucketSrc + " }";
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0094 A[Catch: Exception -> 0x009b, TryCatch #0 {Exception -> 0x009b, blocks: (B:24:0x000c, B:26:0x005d, B:28:0x0074, B:30:0x0096, B:29:0x0094), top: B:36:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean y0(java.lang.String r13) {
        /*
            r12 = this;
            java.lang.String r0 = "_subtype"
            java.lang.String r1 = "jsoncfg_param_"
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r13)
            r3 = 0
            if (r2 == 0) goto Lc
            return r3
        Lc:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L9b
            r2.<init>(r13)     // Catch: java.lang.Exception -> L9b
            r12.toString()     // Catch: java.lang.Exception -> L9b
            r12.field_exptContent = r13     // Catch: java.lang.Exception -> L9b
            java.lang.String r4 = "ExptId"
            int r4 = r2.optInt(r4)     // Catch: java.lang.Exception -> L9b
            r12.field_exptId = r4     // Catch: java.lang.Exception -> L9b
            java.lang.String r4 = "GroupId"
            int r4 = r2.optInt(r4)     // Catch: java.lang.Exception -> L9b
            r12.field_groupId = r4     // Catch: java.lang.Exception -> L9b
            java.lang.String r4 = "ExptSequence"
            int r4 = r2.optInt(r4)     // Catch: java.lang.Exception -> L9b
            r12.field_exptSeq = r4     // Catch: java.lang.Exception -> L9b
            java.lang.String r4 = "StartTime"
            long r4 = r2.optLong(r4)     // Catch: java.lang.Exception -> L9b
            r12.field_startTime = r4     // Catch: java.lang.Exception -> L9b
            java.lang.String r4 = "EndTime"
            long r4 = r2.optLong(r4)     // Catch: java.lang.Exception -> L9b
            r12.field_endTime = r4     // Catch: java.lang.Exception -> L9b
            java.lang.String r4 = "ExptType"
            int r4 = r2.optInt(r4)     // Catch: java.lang.Exception -> L9b
            r12.field_exptType = r4     // Catch: java.lang.Exception -> L9b
            java.lang.String r4 = "ExptCheckSum"
            java.lang.String r4 = r2.optString(r4)     // Catch: java.lang.Exception -> L9b
            r12.field_exptCheckSum = r4     // Catch: java.lang.Exception -> L9b
            java.lang.String r4 = "BucketSrc"
            long r4 = r2.optLong(r4)     // Catch: java.lang.Exception -> L9b
            r12.field_bucketSrc = r4     // Catch: java.lang.Exception -> L9b
            r12.B()     // Catch: java.lang.Exception -> L9b
            java.util.HashMap r2 = r12.H     // Catch: java.lang.Exception -> L9b
            if (r2 == 0) goto L94
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L9b
            r4.<init>(r1)     // Catch: java.lang.Exception -> L9b
            int r5 = r12.field_exptId     // Catch: java.lang.Exception -> L9b
            r4.append(r5)     // Catch: java.lang.Exception -> L9b
            r4.append(r0)     // Catch: java.lang.Exception -> L9b
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Exception -> L9b
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Exception -> L9b
            if (r2 == 0) goto L94
            java.util.HashMap r2 = r12.H     // Catch: java.lang.Exception -> L9b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L9b
            r4.<init>(r1)     // Catch: java.lang.Exception -> L9b
            int r1 = r12.field_exptId     // Catch: java.lang.Exception -> L9b
            r4.append(r1)     // Catch: java.lang.Exception -> L9b
            r4.append(r0)     // Catch: java.lang.Exception -> L9b
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L9b
            java.lang.Object r0 = r2.get(r0)     // Catch: java.lang.Exception -> L9b
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L9b
            int r0 = com.tencent.mm.sdk.platformtools.x8.O(r0, r3)     // Catch: java.lang.Exception -> L9b
            r12.field_subType = r0     // Catch: java.lang.Exception -> L9b
            goto L96
        L94:
            r12.field_subType = r3     // Catch: java.lang.Exception -> L9b
        L96:
            r12.toString()     // Catch: java.lang.Exception -> L9b
            r13 = 1
            return r13
        L9b:
            r0 = move-exception
            ql3.f r4 = ql3.f.INSTANCE
            r5 = 863(0x35f, double:4.264E-321)
            r7 = 5
            r9 = 1
            r11 = 0
            r4.idkeyStat(r5, r7, r9, r11)
            int r1 = r12.hashCode()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r0 = r0.toString()
            java.lang.Object[] r13 = new java.lang.Object[]{r1, r13, r0}
            java.lang.String r0 = "MicroMsg.ExptItem"
            java.lang.String r1 = "%d convertFrom [%s] error [%s]"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r13)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: qy1.c.y0(java.lang.String):boolean");
    }
}
