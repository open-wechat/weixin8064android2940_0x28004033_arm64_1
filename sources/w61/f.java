package w61;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g f389124d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.service.x f389125e;

    /* renamed from: f */
    public final /* synthetic */ JSONObject f389126f;

    /* renamed from: g */
    public final /* synthetic */ int f389127g;

    public f(g gVar, com.tencent.luggage.sdk.jsapi.component.service.x xVar, JSONObject jSONObject, int i16) {
        this.f389124d = gVar;
        this.f389125e = xVar;
        this.f389126f = jSONObject;
        this.f389127g = i16;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        s sVar;
        oh5.g gVar = q.f389145a;
        g gVar2 = this.f389124d;
        r1 category = gVar2.C();
        f51.d dVar = f51.f.f225952g;
        kotlin.jvm.internal.o.g(category, "category");
        com.tencent.luggage.sdk.jsapi.component.service.x env = this.f389125e;
        kotlin.jvm.internal.o.g(env, "env");
        JSONObject data = this.f389126f;
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("MicroMsg.AppBrand.SmCryptoInvoker", "invoke, data: " + data, null);
        try {
            String string = data.getString("type");
            Object obj = ((Map) ((oh5.n) q.f389145a).getValue()).get(category);
            kotlin.jvm.internal.o.d(obj);
            a aVar = (a) ((Map) obj).get(string);
            if (aVar == null) {
                sVar = new s(dVar, null, 2, null);
            } else {
                sVar = aVar.a(new r(env, data));
                m2.j("MicroMsg.AppBrand.SmCryptoInvoker", "invoke, result: " + sVar, null);
            }
        } catch (JSONException unused) {
            sVar = new s(dVar, null, 2, null);
        }
        env.a(this.f389127g, gVar2.p(null, sVar.f389156a, sVar.f389157b));
    }
}
