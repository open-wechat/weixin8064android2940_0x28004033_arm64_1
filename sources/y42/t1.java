package y42;

import gl.d4;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.it3;

/* loaded from: classes2.dex */
public final class t1 implements j11.p0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f429715d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0 f429716e;

    public t1(String str, l0 l0Var) {
        this.f429715d = str;
        this.f429716e = l0Var;
    }

    @Override // j11.p0
    public final String a() throws JSONException {
        String string;
        JSONObject jSONObject = new JSONObject();
        String str = this.f429715d;
        String str2 = "";
        if (str == null || str.length() == 0) {
            str = "";
        }
        jSONObject.put(d4.COL_FINDEROBJECT, str);
        l0 l0Var = this.f429716e;
        it3 it3Var = l0Var.f429611c;
        if (it3Var != null && (string = it3Var.getString(3)) != null) {
            str2 = string;
        }
        jSONObject.put("finder_context", str2);
        Map map = l0Var.Z;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        return jSONObject.toString();
    }
}
