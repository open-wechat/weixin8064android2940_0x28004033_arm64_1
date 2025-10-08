package qy1;

import android.util.Base64;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class a implements e {

    /* renamed from: d, reason: collision with root package name */
    public int f340896d;

    /* renamed from: e, reason: collision with root package name */
    public int f340897e;

    /* renamed from: f, reason: collision with root package name */
    public int f340898f;

    /* renamed from: g, reason: collision with root package name */
    public int f340899g;

    /* renamed from: h, reason: collision with root package name */
    public String f340900h;

    /* renamed from: i, reason: collision with root package name */
    public long f340901i;

    /* renamed from: m, reason: collision with root package name */
    public long f340902m;

    /* renamed from: n, reason: collision with root package name */
    public int f340903n;

    /* renamed from: o, reason: collision with root package name */
    public int f340904o;

    /* renamed from: p, reason: collision with root package name */
    public String f340905p;

    /* renamed from: q, reason: collision with root package name */
    public int f340906q;

    /* renamed from: r, reason: collision with root package name */
    public HashMap f340907r = null;

    @Override // qy1.e
    public HashMap B() throws JSONException {
        HashMap map = this.f340907r;
        if (map != null) {
            return map;
        }
        HashMap map2 = null;
        if (!x8.K0(this.f340900h)) {
            try {
                Object obj = new JSONObject(this.f340900h).get("Args");
                if (obj == null) {
                    return null;
                }
                HashMap map3 = new HashMap();
                try {
                    if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                            b(map3, jSONArray.getJSONObject(i16), true);
                        }
                    } else if (obj instanceof JSONObject) {
                        b(map3, (JSONObject) obj, true);
                    }
                    map2 = map3;
                } catch (Exception e16) {
                    e = e16;
                    map2 = map3;
                    m2.e("MicroMsg.ExptAppItem", "get expt item error [%s] exptId[%d]", e.toString(), Integer.valueOf(this.f340896d));
                    this.f340907r = map2;
                    return map2;
                }
            } catch (Exception e17) {
                e = e17;
            }
        }
        this.f340907r = map2;
        return map2;
    }

    @Override // qy1.e
    public String L(String str, String str2) {
        return "";
    }

    public boolean a(String str) {
        if (x8.K0(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f340896d = jSONObject.optInt("ExptId");
            this.f340897e = jSONObject.optInt("GroupId");
            this.f340898f = jSONObject.optInt("ExptSequence");
            this.f340899g = jSONObject.optInt("UseFlag");
            this.f340900h = str;
            this.f340901i = jSONObject.optLong("StartTime");
            this.f340902m = jSONObject.optLong("EndTime");
            this.f340903n = jSONObject.optInt("ExptType");
            this.f340904o = jSONObject.optInt("SvrType");
            this.f340905p = jSONObject.optString("ExptCheckSum");
            B();
            toString();
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.ExptAppItem", "%d convertFrom [%s] error [%s]", Integer.valueOf(hashCode()), str, e16.toString());
            return false;
        }
    }

    public final void b(HashMap map, JSONObject jSONObject, boolean z16) {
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
                    strOptString2 = new String(bArrDecode, rv.f32703b);
                } catch (Error | Exception unused) {
                }
            } else {
                m2.e("MicroMsg.ExptAppItem", "data length more 1M don't parse, reset value. key[%s]", strOptString);
                strOptString2 = "";
            }
        }
        map.put(strOptString, strOptString2);
        if (strOptString != null) {
            if (x8.D0(strOptString, "ECSubType_" + this.f340896d)) {
                this.f340906q = Integer.parseInt(strOptString2);
            }
        }
    }

    public boolean c() {
        if (this.f340898f < 0) {
            return false;
        }
        long jI1 = x8.i1();
        if (jI1 < this.f340901i) {
            return false;
        }
        long j16 = this.f340902m;
        return j16 <= 0 || jI1 <= j16;
    }

    @Override // qy1.e
    public int e0() {
        return this.f340896d;
    }

    @Override // qy1.e
    public boolean n0() {
        return false;
    }

    public String toString() {
        return "ExptAppItem{exptId=" + this.f340896d + ", groupId=" + this.f340897e + ", exptSeq=" + this.f340898f + ", useFlag=" + this.f340899g + ", exptContent='" + this.f340900h + "', startTime=" + this.f340901i + ", endTime=" + this.f340902m + ", exptType=" + this.f340903n + ", svrType=" + this.f340904o + ", exptCheckSum='" + this.f340905p + "'}";
    }
}
