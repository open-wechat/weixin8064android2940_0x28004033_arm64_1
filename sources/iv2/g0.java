package iv2;

import hx.z1;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class g0 implements z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ns1.c f272658a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f272659b;

    public g0(h0 h0Var, ns1.c cVar) {
        this.f272659b = h0Var;
        this.f272658a = cVar;
    }

    @Override // hx.z1
    public void a(String str, JSONObject jSONObject) {
        h0.y(this.f272659b, str, jSONObject, this.f272658a);
    }
}
