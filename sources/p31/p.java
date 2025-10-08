package p31;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f324038d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f324039e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q0 f324040f;

    public p(q0 q0Var, JSONObject jSONObject, t0 t0Var) {
        this.f324040f = q0Var;
        this.f324038d = jSONObject;
        this.f324039e = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONObject jSONObject = this.f324038d;
        try {
            m2.j("MicroMsg.GameRecorderMgr", "hy: trigger editorUpdateTrack " + jSONObject.toString(), null);
            this.f324040f.f324048c.editorUpdateTrack(jSONObject.toString().getBytes(), new o(this));
        } catch (Exception e16) {
            this.f324039e.a(1, -1, "editorUpdateTrack error: " + e16.getMessage(), null);
        }
    }
}
