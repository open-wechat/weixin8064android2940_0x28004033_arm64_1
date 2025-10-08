package of;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class g {

    /* renamed from: a */
    public final String f319240a;

    /* renamed from: b */
    public final boolean f319241b;

    /* renamed from: c */
    public final boolean f319242c;

    /* renamed from: d */
    public final boolean f319243d;

    /* renamed from: e */
    public final boolean f319244e;

    /* renamed from: f */
    public final int f319245f;

    public g(h hVar, String str) throws JSONException {
        JSONObject jSONObject;
        this.f319240a = "";
        this.f319241b = false;
        this.f319242c = false;
        this.f319243d = false;
        this.f319244e = false;
        this.f319245f = 0;
        m2.j("TextAreaInfo", "totalInfo:" + str, null);
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception unused) {
            m2.e("TextAreaInfo", "TextAreaInfo convert to json error", null);
            jSONObject = new JSONObject();
        }
        try {
            if (jSONObject.has("element-tag")) {
                jSONObject.getString("element-tag");
            }
        } catch (JSONException unused2) {
            m2.e("TextAreaInfo", "TextAreaInfo add elementTag error", null);
        }
        try {
            if (jSONObject.has("keyboard-type")) {
                this.f319240a = jSONObject.getString("keyboard-type");
            }
        } catch (JSONException unused3) {
            m2.e("TextAreaInfo", "TextAreaInfo add keyboardType error", null);
        }
        try {
            if (jSONObject.has("show-confirm-bar")) {
                this.f319241b = x8.y(jSONObject.getString("show-confirm-bar"), false);
            }
        } catch (JSONException unused4) {
            m2.e("TextAreaInfo", "TextAreaInfo get show-confirm-bar error", null);
        } catch (Exception unused5) {
            m2.e("TextAreaInfo", "TextAreaInfo get show-confirm-bar error", null);
        }
        try {
            if (jSONObject.has("password")) {
                this.f319242c = x8.y(jSONObject.getString("password"), false);
            }
        } catch (JSONException unused6) {
            m2.e("TextAreaInfo", "TextAreaInfo get password error", null);
        } catch (Exception unused7) {
            m2.e("TextAreaInfo", "TextAreaInfo get password error", null);
        }
        try {
            if (jSONObject.has("show-cover-view")) {
                this.f319243d = x8.y(jSONObject.getString("show-cover-view"), false);
            }
        } catch (JSONException unused8) {
            m2.e("TextAreaInfo", "TextAreaInfo get show-cover-view error", null);
        } catch (Exception unused9) {
            m2.e("TextAreaInfo", "TextAreaInfo get show-cover-view error", null);
        }
        try {
            if (jSONObject.has("confirm-hold")) {
                this.f319244e = x8.y(jSONObject.getString("confirm-hold"), false);
            }
        } catch (JSONException unused10) {
            m2.e("TextAreaInfo", "TextAreaInfo get confirm-hold error", null);
        } catch (Exception unused11) {
            m2.e("TextAreaInfo", "TextAreaInfo get confirm-hold error", null);
        }
        if (jSONObject.has("view-id")) {
            this.f319245f = jSONObject.optInt("view-id");
        }
    }
}
