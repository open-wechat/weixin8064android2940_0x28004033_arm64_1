package iv2;

import com.tencent.mm.sdk.platformtools.x8;
import hx.z1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b0 implements z1 {

    /* renamed from: a */
    public final /* synthetic */ c0 f272648a;

    public b0(c0 c0Var) {
        this.f272648a = c0Var;
    }

    @Override // hx.z1
    public void a(String str, JSONObject jSONObject) throws JSONException {
        boolean zK0 = x8.K0(str);
        c0 c0Var = this.f272648a;
        if (!zK0) {
            c0Var.f134947f.a(str);
        } else if (jSONObject != null) {
            c0Var.f134947f.d(jSONObject, false);
        } else {
            c0Var.f134947f.b();
        }
    }
}
