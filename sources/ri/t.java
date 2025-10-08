package ri;

import android.os.Looper;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f346087d;

    public t(u uVar) {
        this.f346087d = uVar;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        String str = com.tencent.matrix.lifecycle.owners.f0.f34132a;
        String str2 = com.tencent.matrix.lifecycle.owners.f0.f34153v;
        boolean z16 = com.tencent.matrix.lifecycle.owners.f0.f34152u;
        this.f346087d.getClass();
        boolean z17 = com.tencent.matrix.lifecycle.owners.f0.f34152u;
        try {
            ki.b bVar = (ki.b) pg.d.d().a(ki.b.class);
            if (bVar == null) {
                return;
            }
            String strE = (z17 || !this.f346087d.f346090g.f298257n) ? si.f.e(Looper.getMainLooper().getThread().getStackTrace()) : "";
            JSONObject jSONObject = new JSONObject();
            vi.d.d(jSONObject, pg.d.d().f326958b);
            jSONObject.put("detail", mi.a.LAG);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, str2);
            jSONObject.put("sceneChanging", z16);
            jSONObject.put("threadStack", strE);
            jSONObject.put("isProcessForeground", z17);
            yh.d0 d0Var = new yh.d0();
            d0Var.f436677b = "Trace_EvilMethod";
            d0Var.f436679d = jSONObject;
            bVar.d(d0Var);
            vi.j.b("Matrix.AnrTracer", "happens lag : %s, scene : %s ", strE, str2);
        } catch (JSONException e16) {
            vi.j.b("Matrix.AnrTracer", "[JSONException error: %s", e16);
        }
    }
}
