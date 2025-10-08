package ml0;

import android.os.SystemClock;
import com.tencent.mm.matrix.o;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import yh.d0;

/* loaded from: classes11.dex */
public class h implements j {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f305760a = new ConcurrentHashMap();

    public boolean a(d0 d0Var) throws JSONException {
        if (!d0Var.f436680e.b().equals("Trace")) {
            return false;
        }
        JSONObject jSONObject = d0Var.f436679d;
        String str = d0Var.f436677b;
        if (str.equalsIgnoreCase("Trace_EvilMethod")) {
            if (!jSONObject.getString("detail").equalsIgnoreCase("NORMAL") || r4.G().i("clicfg_normal_report", false)) {
                return false;
            }
            o.k();
        } else if (str.equalsIgnoreCase("Trace_FPS")) {
            String string = jSONObject.getString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
            ConcurrentHashMap concurrentHashMap = this.f305760a;
            g gVar = (g) concurrentHashMap.get(string);
            if (gVar == null) {
                gVar = new g(null);
                concurrentHashMap.put(string, gVar);
            }
            long jUptimeMillis = SystemClock.uptimeMillis() - gVar.f305759b;
            int i16 = gVar.f305758a + 1;
            gVar.f305758a = i16;
            if (i16 <= 12 || jUptimeMillis > 2400000) {
                return false;
            }
            concurrentHashMap.put(string, new g(null));
        } else if (!str.equalsIgnoreCase("Trace_StartUp") || qy1.d.g().l("clicfg_matrix_startup_report", false, true, true)) {
            return false;
        }
        return true;
    }
}
