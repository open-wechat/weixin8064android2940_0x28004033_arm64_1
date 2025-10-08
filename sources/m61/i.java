package m61;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t8 f302791d;

    /* renamed from: e */
    public final /* synthetic */ int f302792e;

    /* renamed from: f */
    public final /* synthetic */ JSONObject f302793f;

    /* renamed from: g */
    public final /* synthetic */ p f302794g;

    public i(p pVar, t8 t8Var, int i16, JSONObject jSONObject) {
        this.f302794g = pVar;
        this.f302791d = t8Var;
        this.f302792e = i16;
        this.f302793f = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        t8 t8Var = this.f302791d;
        String appId = t8Var.getAppId();
        int i16 = this.f302792e;
        m2.j("MicroMsg.JsApiShowModal", "invoke after runtime initialized appId[%s] callbackId[%d]", appId, Integer.valueOf(i16));
        this.f302794g.A(t8Var, this.f302793f, i16);
    }
}
