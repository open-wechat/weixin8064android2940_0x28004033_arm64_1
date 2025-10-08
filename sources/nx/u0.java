package nx;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import ox.b2;
import ox.y1;

@cv4.b
/* loaded from: classes.dex */
public final class u0 extends bv4.w implements b2 {

    /* renamed from: d, reason: collision with root package name */
    public final Map f314989d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f314990e;

    public u0() {
        oh5.g gVarA = oh5.h.a(q0.f314982d);
        oh5.g gVarA2 = oh5.h.a(s0.f314985d);
        oh5.g gVarA3 = oh5.h.a(o0.f314979d);
        oh5.g gVarA4 = oh5.h.a(r0.f314984d);
        oh5.g gVarA5 = oh5.h.a(t0.f314988d);
        oh5.g gVarA6 = oh5.h.a(p0.f314981d);
        this.f314989d = ph5.c1.j(new oh5.l(1, (Map) ((oh5.n) gVarA).getValue()), new oh5.l(2, (Map) ((oh5.n) gVarA2).getValue()), new oh5.l(3, (Map) ((oh5.n) gVarA3).getValue()));
        this.f314990e = ph5.c1.j(new oh5.l(1, (Map) ((oh5.n) gVarA4).getValue()), new oh5.l(2, (Map) ((oh5.n) gVarA5).getValue()), new oh5.l(3, (Map) ((oh5.n) gVarA6).getValue()));
    }

    public Map aa(int i16) {
        Map map = (Map) this.f314989d.get(Integer.valueOf(i16));
        if (map == null) {
            return ph5.q0.f327432d;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            map2.put(((zx.n) entry.getValue()).a().f447811a, Integer.valueOf(((zx.n) entry.getValue()).a().f447812b));
        }
        return map2;
    }

    public final zx.n da(int i16, String str) {
        Map map = (Map) this.f314989d.get(Integer.valueOf(i16));
        if (map == null) {
            return null;
        }
        return (zx.n) map.get(str);
    }

    public void fa(int i16, Context context, JSONObject data, y1 callback, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        String strOptString = data.optString("action");
        m2.j("MicroMsg.MMEcsHandleEcsActionService", "dispatch action:" + strOptString + " inScene:" + i16, null);
        kotlin.jvm.internal.o.d(strOptString);
        zx.n nVarDa = da(i16, strOptString);
        if (nVarDa != null) {
            nVarDa.c(i16, context, data, callback, jSONObject);
        }
    }
}
