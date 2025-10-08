package w11;

import android.graphics.Canvas;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import x11.a0;
import x11.b0;
import x11.c0;
import x11.d0;
import x11.e0;
import x11.f0;
import x11.g0;
import x11.h0;
import x11.i0;
import x11.j0;
import x11.k0;
import x11.l0;
import x11.m;
import x11.m0;
import x11.n;
import x11.o;
import x11.p;
import x11.q;
import x11.r;
import x11.s;
import x11.t;
import x11.u;
import x11.v;
import x11.w;
import x11.x;
import x11.y;
import x11.z;

/* loaded from: classes8.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public final Map f388311a = new HashMap();

    public h() {
        a(new g0());
        a(new s());
        a(new h0());
        a(new x());
        a(new m());
        a(new x11.a());
        a(new x11.j());
        a(new x11.e());
        a(new n());
        a(new x11.k());
        a(new x11.h());
        a(new f0());
        a(new x11.l());
        a(new x11.i());
        a(new x11.c());
        a(new x11.b());
        a(new i0());
        a(new j0());
        a(new z());
        a(new c0());
        a(new d0());
        a(new e0());
        a(new u());
        a(new a0());
        a(new v());
        a(new w());
        a(new t());
        a(new b0());
        a(new k0());
        a(new y());
        a(new r());
        a(new p());
        a(new m0());
        a(new q());
        a(new o());
        a(new l0());
    }

    public final void a(x11.d dVar) {
        if (dVar == null) {
            return;
        }
        this.f388311a.put(dVar.getMethod(), dVar);
    }

    public boolean b(i iVar, Canvas canvas, JSONObject jSONObject) {
        String strOptString = jSONObject.optString(oa.b.METHOD);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
        x11.d dVar = (x11.d) ((HashMap) this.f388311a).get(strOptString);
        if (dVar == null) {
            return false;
        }
        return dVar.a(iVar, canvas, jSONArrayOptJSONArray);
    }
}
