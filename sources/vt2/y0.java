package vt2;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class y0 {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f386126a = new HashMap();

    public y0(v0 v0Var) {
    }

    public void a(String str, JSONObject jSONObject) {
        w0 w0Var = (w0) this.f386126a.get(str);
        if (w0Var != null) {
            w0Var.b(jSONObject);
        }
    }
}
