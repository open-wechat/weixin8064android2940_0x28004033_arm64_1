package ki4;

import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import eo.r0;
import gl.d4;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class k implements fi4.f {

    /* renamed from: r, reason: collision with root package name */
    public static final j f290406r = new j(null);

    /* renamed from: a, reason: collision with root package name */
    public final y f290407a;

    /* renamed from: b, reason: collision with root package name */
    public final String f290408b;

    /* renamed from: c, reason: collision with root package name */
    public final h f290409c;

    /* renamed from: d, reason: collision with root package name */
    public final JSONObject f290410d;

    /* renamed from: e, reason: collision with root package name */
    public final String f290411e;

    /* renamed from: f, reason: collision with root package name */
    public final String f290412f;

    /* renamed from: g, reason: collision with root package name */
    public final int f290413g;

    /* renamed from: h, reason: collision with root package name */
    public final long f290414h;

    /* renamed from: i, reason: collision with root package name */
    public final int f290415i;

    /* renamed from: j, reason: collision with root package name */
    public final JSONArray f290416j;

    /* renamed from: k, reason: collision with root package name */
    public final JSONArray f290417k;

    /* renamed from: l, reason: collision with root package name */
    public final JSONObject f290418l;

    /* renamed from: m, reason: collision with root package name */
    public final String f290419m;

    /* renamed from: n, reason: collision with root package name */
    public final String f290420n;

    /* renamed from: o, reason: collision with root package name */
    public final String f290421o;

    /* renamed from: p, reason: collision with root package name */
    public final Integer f290422p;

    /* renamed from: q, reason: collision with root package name */
    public int f290423q;

    public k(JSONObject jSONObject, JSONObject jSONObject2, y session, String requestId, h boxData) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(requestId, "requestId");
        kotlin.jvm.internal.o.g(boxData, "boxData");
        this.f290407a = session;
        this.f290408b = requestId;
        this.f290409c = boxData;
        JSONObject jSONObject3 = jSONObject == null ? jSONObject2 : jSONObject;
        this.f290410d = jSONObject3;
        String strOptString2 = jSONObject != null ? jSONObject.optString(d4.COL_ID) : null;
        if (strOptString2 == null) {
            strOptString2 = UUID.randomUUID().toString();
            kotlin.jvm.internal.o.f(strOptString2, "toString(...)");
        }
        this.f290411e = strOptString2;
        if (jSONObject == null || (strOptString = jSONObject.optString("hotword")) == null) {
            strOptString = jSONObject2 != null ? jSONObject2.optString("nickname") : null;
            if (strOptString == null) {
                strOptString = "";
            }
        }
        this.f290412f = strOptString;
        this.f290413g = jSONObject != null ? jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) : 101;
        this.f290414h = jSONObject != null ? jSONObject.optLong(AppMeasurement.Param.TIMESTAMP) : jSONObject2 != null ? jSONObject2.optLong(AppMeasurement.Param.TIMESTAMP) : 0L;
        this.f290415i = jSONObject != null ? jSONObject.optInt("businesstype") : 0;
        this.f290416j = jSONObject3 != null ? jSONObject3.optJSONArray("checkboxes") : null;
        this.f290417k = jSONObject3 != null ? jSONObject3.optJSONArray("extReqParams") : null;
        JSONObject jSONObjectOptJSONObject3 = jSONObject != null ? jSONObject.optJSONObject("extLocalInfo") : null;
        this.f290418l = jSONObjectOptJSONObject3;
        this.f290419m = (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject3.optJSONObject("historyUploadExtInfo")) == null) ? null : jSONObjectOptJSONObject2.optString("parentSearchIDKV");
        this.f290420n = (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("historyUploadExtInfo")) == null) ? null : jSONObjectOptJSONObject.optString("uploadFileIconName");
        if (jSONObject != null) {
            ii4.a.b(jSONObject, "opType");
        }
        this.f290421o = jSONObject2 != null ? ii4.a.d(jSONObject2, d4.COL_USERNAME) : null;
        if (jSONObject2 != null) {
            ii4.a.d(jSONObject2, "headUrl");
        }
        this.f290422p = jSONObject2 != null ? ii4.a.b(jSONObject2, "type") : null;
        if (jSONObject2 != null) {
            ii4.a.b(jSONObject2, "verifyFlag");
        }
    }

    public final hi4.c a(hi4.d dVar) {
        JSONObject jSONObject;
        y yVar = this.f290407a;
        ci4.i iVar = yVar.f290471c;
        if (iVar == null || (jSONObject = ((ci4.p) iVar).v()) == null) {
            jSONObject = new JSONObject();
        }
        String str = yVar.f229609a;
        String str2 = this.f290408b;
        String strA = this.f290409c.f().a();
        String strC = c();
        int i16 = this.f290415i;
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return new hi4.c(str, null, str2, 0L, dVar, strA, strC, 0, 0, null, 0, 3, 0, i16, string, 6026, null);
    }

    public final String c() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f290423q);
        sb6.append('|');
        sb6.append(this.f290423q);
        sb6.append('|');
        String str = this.f290412f;
        sb6.append(r0.b(str, ProtocolPackage.ServerEncoding));
        sb6.append('|');
        String str2 = this.f290421o;
        if (!(str2 == null || str2.length() == 0)) {
            str = str2;
        }
        sb6.append(r0.b(str, ProtocolPackage.ServerEncoding));
        sb6.append("|1||");
        sb6.append(this.f290413g);
        sb6.append('_');
        sb6.append(this.f290415i);
        sb6.append("||title|");
        Integer num = this.f290422p;
        sb6.append(num != null ? num.intValue() : 0);
        return sb6.toString();
    }

    public final JSONObject d(JSONArray jSONArray, String str) {
        String strOptString;
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        for (int i16 = 0; i16 < length; i16++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
            if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("key")) != null && kotlin.jvm.internal.o.b(str, strOptString)) {
                return jSONObjectOptJSONObject;
            }
        }
        return null;
    }

    @Override // gi4.g
    public String v() {
        return this.f290412f + '-' + this.f290411e;
    }

    @Override // gi4.g
    public void w() {
        this.f290407a.f229610b.d("history-" + this.f290408b + '-' + this.f290412f, a(hi4.d.f262001f));
    }
}
