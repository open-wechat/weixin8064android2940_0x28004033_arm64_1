package f03;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class m {

    /* renamed from: a */
    public final String f224853a;

    /* renamed from: b */
    public final String f224854b;

    /* renamed from: c */
    public final Integer f224855c;

    /* renamed from: d */
    public final Integer f224856d;

    /* renamed from: e */
    public final String f224857e;

    /* renamed from: f */
    public final boolean f224858f;

    /* renamed from: g */
    public final Boolean f224859g;

    /* renamed from: h */
    public final Integer f224860h;

    /* renamed from: i */
    public final Long f224861i;

    /* renamed from: j */
    public final String f224862j;

    /* renamed from: k */
    public final JSONObject f224863k;

    public m(JSONObject json) {
        kotlin.jvm.internal.o.g(json, "json");
        this.f224853a = "";
        this.f224854b = "";
        this.f224858f = true;
        String string = json.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        this.f224854b = string;
        m2.j("InputInfo", "totalInfo:" + string, null);
        String strOptString = json.optString("type");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        this.f224853a = strOptString;
        if (wk5.i0.w(strOptString, "LiteAppKeyboardType.", false)) {
            String strSubstring = strOptString.substring(20);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            this.f224853a = strSubstring;
        }
        if (json.has("confirmText")) {
            this.f224857e = json.getString("confirmText");
        }
        if (json.has("confirmColor")) {
            this.f224855c = Integer.valueOf(json.getInt("confirmColor"));
        }
        if (json.has("confirmBgColor")) {
            this.f224856d = Integer.valueOf(json.getInt("confirmBgColor"));
        }
        if (json.has("enableConfirm")) {
            this.f224858f = json.getBoolean("enableConfirm");
        }
        if (json.has("disableDarkMode")) {
            this.f224859g = Boolean.valueOf(json.getBoolean("disableDarkMode"));
        }
        if (json.has(d4.COL_ID)) {
            this.f224860h = Integer.valueOf(json.getInt(d4.COL_ID));
        }
        if (json.has("appUuid")) {
            this.f224861i = Long.valueOf(json.getLong("appUuid"));
        }
        if (json.has("pwdEncryptMode")) {
            this.f224862j = json.getString("pwdEncryptMode");
        }
        if (json.has(WxaLiteAppInfo.KEY_EXTRA_DATA)) {
            try {
                this.f224863k = new JSONObject(json.getString(WxaLiteAppInfo.KEY_EXTRA_DATA));
            } catch (JSONException unused) {
                m2.e("InputInfo", "extraData is invalid json object", null);
            }
        }
    }
}
