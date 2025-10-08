package p31;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f324003d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f324004e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q0 f324005f;

    public h(q0 q0Var, JSONObject jSONObject, t0 t0Var) {
        this.f324005f = q0Var;
        this.f324003d = jSONObject;
        this.f324004e = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONObject jSONObject = this.f324003d;
        try {
            m2.j("MicroMsg.GameRecorderMgr", "hy: trigger remux " + jSONObject.toString(), null);
            this.f324005f.f324048c.remux(jSONObject.toString().getBytes(), new g(this));
        } catch (Exception e16) {
            this.f324004e.a(1, -1, "remux error: " + e16.getMessage(), new JSONObject());
        }
    }
}
