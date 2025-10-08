package d81;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final String f208940a;

    /* renamed from: b, reason: collision with root package name */
    public static final String f208941b;

    /* renamed from: c, reason: collision with root package name */
    public static final String f208942c;

    static {
        String string;
        String string2;
        String string3;
        String string4 = "{}";
        try {
            string = new JSONObject().put("err_msg", "system:function_not_exist").toString();
        } catch (JSONException unused) {
            string = "{}";
        }
        kotlin.jvm.internal.o.d(string);
        f208940a = string;
        try {
            string2 = new JSONObject().put("err_msg", "system:invalid_data").toString();
        } catch (JSONException unused2) {
            string2 = "{}";
        }
        kotlin.jvm.internal.o.d(string2);
        f208941b = string2;
        try {
            string3 = new JSONObject().put("err_msg", "system:invalid_api").toString();
        } catch (JSONException unused3) {
            string3 = "{}";
        }
        kotlin.jvm.internal.o.d(string3);
        f208942c = string3;
        try {
            string4 = new JSONObject().put("err_msg", "system:access_denied").toString();
        } catch (JSONException unused4) {
        }
        kotlin.jvm.internal.o.d(string4);
    }
}
