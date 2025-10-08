package p31;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f324026d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f324027e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q0 f324028f;

    public n(q0 q0Var, JSONObject jSONObject, t0 t0Var) {
        this.f324028f = q0Var;
        this.f324026d = jSONObject;
        this.f324027e = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONObject jSONObject = this.f324026d;
        try {
            m2.j("MicroMsg.GameRecorderMgr", "hy: trigger editorCreateTrack " + jSONObject.toString(), null);
            this.f324028f.f324048c.editorAddTrack(jSONObject.toString().getBytes(), new m(this));
        } catch (Exception e16) {
            this.f324027e.a(1, -1, "editorCreateTrack error: " + e16.getMessage(), null);
        }
    }
}
