package kc;

import com.tencent.kinda.gen.VoidCallback;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class b extends VoidCallback {

    /* renamed from: a, reason: collision with root package name */
    public final ic.d f288289a;

    public b(ic.d dVar) {
        this.f288289a = dVar;
    }

    @Override // com.tencent.kinda.gen.VoidCallback
    public void call() throws JSONException {
        ic.d dVar = this.f288289a;
        if (dVar != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("type", "delay");
            dVar.a(c.i(d.f288290a, jSONObject, null, 2, null), true, false);
        }
    }
}
