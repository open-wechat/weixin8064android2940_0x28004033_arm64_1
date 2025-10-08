package p31;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f324052d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f324053e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q0 f324054f;

    public r(q0 q0Var, JSONObject jSONObject, t0 t0Var) {
        this.f324054f = q0Var;
        this.f324052d = jSONObject;
        this.f324053e = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONObject jSONObject = this.f324052d;
        try {
            m2.j("MicroMsg.GameRecorderMgr", "hy: trigger editorRemoveTrack " + jSONObject.toString(), null);
            this.f324054f.f324048c.editorDelTrack(jSONObject.toString().getBytes(), new q(this));
        } catch (Exception e16) {
            this.f324053e.a(1, -1, "editorRemoveTrack error: " + e16.getMessage(), null);
        }
    }
}
