package bv2;

import com.tencent.mm.plugin.game.luggage.jsapi.z4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;
import zc.l0;

/* loaded from: classes9.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f18241a = new HashMap();

    public j(g gVar) {
    }

    public void a(String str, JSONObject jSONObject) {
        l0 runtime;
        h hVar = (h) this.f18241a.get(str);
        if (hVar != null) {
            z4 z4Var = (z4) hVar;
            i.f18240a.f18241a.remove(z4Var.f131370c);
            if (jSONObject != null) {
                z4Var.f131368a.getClass();
                m2.j("showAtSomeoneView", "onFinish result = " + jSONObject, null);
                zc.a aVar = (zc.a) z4Var.f131369b.f443391a;
                if (aVar == null || (runtime = aVar.getRuntime()) == null) {
                    return;
                }
                runtime.b("GameAtSomeoneStateFinish", jSONObject);
            }
        }
    }

    public void b(String str, JSONObject jSONObject) {
        l0 runtime;
        h hVar = (h) this.f18241a.get(str);
        if (hVar != null) {
            z4 z4Var = (z4) hVar;
            if (jSONObject == null) {
                return;
            }
            z4Var.f131368a.getClass();
            m2.j("showAtSomeoneView", "GameAtSomeoneStateChange onChanged state = " + jSONObject, null);
            zc.a aVar = (zc.a) z4Var.f131369b.f443391a;
            if (aVar == null || (runtime = aVar.getRuntime()) == null) {
                return;
            }
            runtime.b("GameAtSomeoneStateChange", jSONObject);
        }
    }
}
