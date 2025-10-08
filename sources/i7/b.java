package i7;

import com.appaac.haptic.sync.VibrationPattern;
import d7.m;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public long f267645a = -1;

    /* renamed from: b, reason: collision with root package name */
    public final JSONArray f267646b;

    /* renamed from: c, reason: collision with root package name */
    public final JSONObject f267647c;

    /* renamed from: d, reason: collision with root package name */
    public final String f267648d;

    /* renamed from: e, reason: collision with root package name */
    public final h7.a f267649e;

    /* renamed from: f, reason: collision with root package name */
    public final g7.a f267650f;

    public b(String str, h7.a aVar) {
        this.f267646b = null;
        this.f267647c = null;
        try {
            this.f267648d = str;
            JSONObject jSONObject = new JSONObject(str);
            try {
                this.f267647c = jSONObject.getJSONObject("Pattern");
            } catch (JSONException unused) {
                this.f267646b = jSONObject.getJSONArray("PatternList");
            }
        } catch (Exception e16) {
            e16.getMessage();
        }
        this.f267649e = aVar;
        int i16 = aVar.f259505h;
        if (i16 <= 0 || aVar.f259504g == null) {
            return;
        }
        String strC = m.c(aVar.f259498a, i16);
        if (strC != null && strC.length() > 0) {
            this.f267650f = m.f(m.c(aVar.f259498a, aVar.f259505h));
        }
        if (h7.a.a(this.f267650f)) {
            ((g7.c) this.f267650f.f236436b.get(0)).f236437a = aVar.f259505h;
        }
    }

    public VibrationPattern a(long j16) throws JSONException {
        long j17;
        if (j16 < 0) {
            return null;
        }
        this.f267645a = j16;
        JSONObject jSONObject = this.f267647c;
        JSONArray jSONArray = this.f267646b;
        if (jSONObject != null && jSONArray == null) {
            return new VibrationPattern("\"Pattern\":" + jSONObject.toString(), 1, 0);
        }
        if (jSONArray != null) {
            h7.a aVar = this.f267649e;
            if (aVar != null && aVar.f259505h > 0) {
                g7.a aVar2 = this.f267650f;
                if (h7.a.a(aVar2) && ((g7.c) aVar2.f236436b.get(0)).f236437a >= j16) {
                    if (!h7.a.a(aVar2)) {
                        return null;
                    }
                    g7.a aVar3 = new g7.a();
                    aVar3.f236435a = new g7.b();
                    ArrayList arrayList = new ArrayList();
                    aVar3.f236436b = arrayList;
                    arrayList.add(aVar2.f236436b.get(0));
                    StringBuilder sb6 = new StringBuilder(m.b(aVar3));
                    return new VibrationPattern(sb6.substring(sb6.indexOf("\"Pattern\""), sb6.lastIndexOf("}", sb6.lastIndexOf("}"))), 1, 0);
                }
            }
            int length = jSONArray.length();
            int i16 = 0;
            while (i16 < length) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i16);
                try {
                    j17 = jSONObject2.getLong("AbsoluteTime");
                } catch (JSONException unused) {
                    j17 = jSONObject2.getJSONObject("PatternDesc").getLong("AbsoluteTime");
                }
                if (j16 < j17) {
                    break;
                }
                i16++;
            }
            if (i16 >= 1) {
                return new VibrationPattern("\"Pattern\":" + jSONArray.getJSONObject(i16 - 1).getJSONArray("Pattern").toString(), 1, 0);
            }
        }
        return null;
    }

    public long b() throws JSONException {
        JSONArray jSONArray;
        long j16;
        if (this.f267647c == null && (jSONArray = this.f267646b) != null) {
            try {
                try {
                    int length = jSONArray.length();
                    for (int i16 = 0; i16 < length; i16++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i16);
                        try {
                            j16 = jSONObject.getLong("AbsoluteTime");
                        } catch (JSONException unused) {
                            j16 = jSONObject.getJSONObject("PatternDesc").getLong("AbsoluteTime");
                        }
                        if (this.f267645a < j16) {
                            return j16;
                        }
                    }
                } catch (Exception e16) {
                    e16.getMessage();
                }
            } catch (JSONException e17) {
                e17.getMessage();
            }
        }
        return -1L;
    }
}
