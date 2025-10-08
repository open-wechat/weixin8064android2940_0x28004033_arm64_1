package b84;

import com.tencent.mm.repairer.config.ting.RepairerConfigTingPlayerParams;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import qy1.d;
import wk5.n0;

/* loaded from: classes9.dex */
public final class b {

    /* renamed from: a */
    public static final b f13067a = new b();

    /* renamed from: b */
    public static JSONObject f13068b = new JSONObject();

    public final void a() {
        String strF = d.g().f(new RepairerConfigTingPlayerParams());
        if (strF == null || n0.K(strF)) {
            return;
        }
        m2.j("MicroMsg.TingPlayerConfig", "updateConfig config " + strF, null);
        try {
            f13068b = new JSONObject(strF);
        } catch (Exception e16) {
            m2.e("MicroMsg.TingPlayerConfig", "updateConfig ex " + e16.getMessage(), null);
        }
    }
}
