package ri;

import com.tencent.matrix.trace.tracer.TouchEventLagTracer;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class f0 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        try {
            if (System.currentTimeMillis() - TouchEventLagTracer.f34439f < 4000) {
                return;
            }
            vi.j.c("Matrix.TouchEventLagTracer", "onTouchEventLag report", new Object[0]);
            TouchEventLagTracer.f34439f = System.currentTimeMillis();
            ki.b bVar = (ki.b) pg.d.d().a(ki.b.class);
            if (bVar == null) {
                return;
            }
            String str = TouchEventLagTracer.f34440g;
            boolean zH = si.a.h();
            String str2 = com.tencent.matrix.lifecycle.owners.f0.f34153v;
            JSONObject jSONObject = new JSONObject();
            vi.d.d(jSONObject, pg.d.d().f326958b);
            jSONObject.put("detail", mi.a.LAG_TOUCH);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, str2);
            jSONObject.put("threadStack", str);
            jSONObject.put("isProcessForeground", zH);
            yh.d0 d0Var = new yh.d0();
            d0Var.f436677b = "Trace_EvilMethod";
            d0Var.f436679d = jSONObject;
            bVar.d(d0Var);
        } catch (Throwable th6) {
            vi.j.b("Matrix.TouchEventLagTracer", "Matrix error, error = " + th6.getMessage(), new Object[0]);
        }
    }
}
