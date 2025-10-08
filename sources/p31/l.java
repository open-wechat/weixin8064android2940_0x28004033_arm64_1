package p31;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f324019d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f324020e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q0 f324021f;

    public l(q0 q0Var, JSONObject jSONObject, t0 t0Var) {
        this.f324021f = q0Var;
        this.f324019d = jSONObject;
        this.f324020e = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONObject jSONObject = this.f324019d;
        try {
            m2.j("MicroMsg.GameRecorderMgr", "hy: trigger editorGetTrack " + jSONObject.toString(), null);
            this.f324021f.f324048c.editorGetTrack(jSONObject.toString().getBytes(), new k(this));
        } catch (Exception e16) {
            this.f324020e.a(1, -1, "editorGetTrack error: " + e16.getMessage(), null);
        }
    }
}
