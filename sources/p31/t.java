package p31;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f324065d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f324066e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q0 f324067f;

    public t(q0 q0Var, JSONObject jSONObject, t0 t0Var) {
        this.f324067f = q0Var;
        this.f324065d = jSONObject;
        this.f324066e = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONObject jSONObject = this.f324065d;
        try {
            m2.j("MicroMsg.GameRecorderMgr", "hy: trigger editorExport " + jSONObject.toString(), null);
            this.f324067f.f324048c.editorExport(jSONObject.toString().getBytes(), new s(this));
        } catch (Exception e16) {
            this.f324066e.a(1, -1, "editorExport error: " + e16.getMessage(), null);
        }
    }
}
