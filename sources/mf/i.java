package mf;

import com.tencent.mm.plugin.appbrand.widget.input.g6;
import com.tencent.mm.plugin.appbrand.widget.input.k4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class i {

    /* renamed from: a */
    public final String f304664a;

    /* renamed from: b */
    public final boolean f304665b;

    /* renamed from: c */
    public final boolean f304666c;

    /* renamed from: d */
    public final ge1.f f304667d;

    /* renamed from: e */
    public final boolean f304668e;

    public i(String json) throws JSONException {
        JSONObject jSONObject;
        kotlin.jvm.internal.o.g(json, "json");
        this.f304664a = "";
        this.f304667d = new ge1.f();
        m2.j("TextAreaInfo", "totalInfo:".concat(json), null);
        try {
            jSONObject = new JSONObject(json);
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
                String string = jSONObject.getString("keyboard-type");
                kotlin.jvm.internal.o.f(string, "getString(...)");
                this.f304664a = string;
                this.f304667d.R = string;
            }
        } catch (JSONException unused3) {
            m2.e("TextAreaInfo", "TextAreaInfo add keyboardType error", null);
        }
        try {
            if (jSONObject.has("cursor-spacing")) {
                this.f304667d.f237724y = Integer.valueOf(zc1.z.k(jSONObject, "cursor-spacing"));
            }
        } catch (NumberFormatException unused4) {
            m2.e("TextAreaInfo", "TextAreaInfo get cursor-spacing parseInt error", null);
        } catch (JSONException unused5) {
            m2.e("TextAreaInfo", "TextAreaInfo get cursor-spacing error", null);
        } catch (Exception unused6) {
            m2.e("TextAreaInfo", "TextAreaInfo get cursor-spacing parseInt error", null);
        }
        try {
            if (jSONObject.has("adjust-position")) {
                this.f304667d.B = Boolean.valueOf(x8.y(jSONObject.getString("adjust-position"), true));
            }
        } catch (JSONException unused7) {
            m2.e("TextAreaInfo", "TextAreaInfo get adjust-position error", null);
        } catch (Exception unused8) {
            m2.e("TextAreaInfo", "TextAreaInfo get adjust-position error", null);
        }
        try {
            if (jSONObject.has("show-confirm-bar")) {
                this.f304665b = x8.y(jSONObject.getString("show-confirm-bar"), false);
            }
        } catch (JSONException unused9) {
            m2.e("TextAreaInfo", "TextAreaInfo get show-confirm-bar error", null);
        } catch (Exception unused10) {
            m2.e("TextAreaInfo", "TextAreaInfo get show-confirm-bar error", null);
        }
        try {
            if (jSONObject.has("password")) {
                x8.y(jSONObject.getString("password"), false);
            }
        } catch (JSONException unused11) {
            m2.e("TextAreaInfo", "TextAreaInfo get password error", null);
        } catch (Exception unused12) {
            m2.e("TextAreaInfo", "TextAreaInfo get password error", null);
        }
        try {
            if (jSONObject.has("show-cover-view")) {
                this.f304666c = x8.y(jSONObject.getString("show-cover-view"), false);
            }
        } catch (JSONException unused13) {
            m2.e("TextAreaInfo", "TextAreaInfo get show-cover-view error", null);
        } catch (Exception unused14) {
            m2.e("TextAreaInfo", "TextAreaInfo get show-cover-view error", null);
        }
        try {
            if (jSONObject.has("confirm-hold")) {
                this.f304668e = x8.y(jSONObject.getString("confirm-hold"), false);
            }
        } catch (JSONException unused15) {
            m2.e("TextAreaInfo", "TextAreaInfo get confirm-hold error", null);
        } catch (Exception unused16) {
            m2.e("TextAreaInfo", "TextAreaInfo get confirm-hold error", null);
        }
        g6.d(jSONObject, this.f304667d);
        k4.d(jSONObject, this.f304667d);
    }
}
