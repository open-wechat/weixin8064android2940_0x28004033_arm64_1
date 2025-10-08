package ri;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class n implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        try {
            ki.b bVar = (ki.b) pg.d.d().a(ki.b.class);
            if (bVar == null) {
                return;
            }
            String strA = si.f.a();
            boolean zH = si.a.h();
            String str = com.tencent.matrix.lifecycle.owners.f0.f34153v;
            JSONObject jSONObject = new JSONObject();
            vi.d.d(jSONObject, pg.d.d().f326958b);
            jSONObject.put("detail", mi.a.LAG_IDLE_HANDLER);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, str);
            jSONObject.put("threadStack", strA);
            jSONObject.put("isProcessForeground", zH);
            yh.d0 d0Var = new yh.d0();
            d0Var.f436677b = "Trace_EvilMethod";
            d0Var.f436679d = jSONObject;
            bVar.d(d0Var);
            vi.j.b("Matrix.IdleHandlerLagTracer", "happens idle handler Lag : %s ", jSONObject.toString());
        } catch (Throwable th6) {
            vi.j.b("Matrix.IdleHandlerLagTracer", "Matrix error, error = " + th6.getMessage(), new Object[0]);
        }
    }
}
