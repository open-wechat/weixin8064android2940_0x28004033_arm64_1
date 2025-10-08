package p31;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f324010d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f324011e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q0 f324012f;

    public j(q0 q0Var, JSONObject jSONObject, t0 t0Var) {
        this.f324012f = q0Var;
        this.f324010d = jSONObject;
        this.f324011e = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONObject jSONObject = this.f324010d;
        try {
            m2.j("MicroMsg.GameRecorderMgr", "hy: trigger editorCreate " + jSONObject.toString(), null);
            this.f324012f.f324048c.editorCreate(jSONObject.toString().getBytes(), new i(this));
        } catch (Exception e16) {
            this.f324011e.a(1, -1, "editorCreate error: " + e16.getMessage(), null);
        }
    }
}
