package p31;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f324069d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f324070e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q0 f324071f;

    public v(q0 q0Var, JSONObject jSONObject, t0 t0Var) {
        this.f324071f = q0Var;
        this.f324069d = jSONObject;
        this.f324070e = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONObject jSONObject = this.f324069d;
        try {
            m2.j("MicroMsg.GameRecorderMgr", "hy: trigger editorRemove " + jSONObject.toString(), null);
            this.f324071f.f324048c.editorRemove(jSONObject.toString().getBytes(), new u(this));
        } catch (Exception e16) {
            this.f324070e.a(1, -1, "editorRemove error: " + e16.getMessage(), null);
        }
    }
}
