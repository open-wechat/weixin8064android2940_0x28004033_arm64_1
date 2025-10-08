package qf5;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f336563d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f336564e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f336565f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n f336566g;

    public f(n nVar, m mVar, String str, int i16) {
        this.f336566g = nVar;
        this.f336563d = mVar;
        this.f336564e = str;
        this.f336565f = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        String str = this.f336564e;
        c cVar = (c) this.f336563d;
        tf5.c.b("WxaRouter.WxaRouter", "invoke releaseEngine timeout. destroy engine: %d", Integer.valueOf(cVar.f336554b));
        if (!cVar.f336553a) {
            n.a(cVar.f336556d, cVar.f336555c);
            cVar.f336553a = true;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(oa.b.METHOD, str);
            jSONObject.put("timeout", this.f336565f);
        } catch (JSONException unused) {
        }
        l lVar = this.f336566g.f336592m;
        if (lVar != null) {
            lVar.dataReporting("invokeMethodTimeout", jSONObject.toString(), "");
        }
        tf5.c.c("WxaRouter.WxaRouter", "invokeMethod %s timeout", str);
    }
}
