package qy;

import bv4.m;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gf5.v5;
import gf5.x5;
import java.util.Map;
import kotlin.jvm.internal.o;
import nx.p;
import org.json.JSONObject;
import ox.q1;
import ox.r1;

/* loaded from: classes7.dex */
public final class f extends ny.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String name) {
        super(name);
        o.g(name, "name");
    }

    @Override // jy.b
    public void b(np.a context, x5 jumpInfo, jy.c callback) {
        o.g(context, "context");
        o.g(jumpInfo, "jumpInfo");
        o.g(callback, "callback");
        v5 v5VarE = jumpInfo.e();
        String str = v5VarE != null ? v5VarE.f245257g[3] ? v5VarE.f245256f : "" : null;
        if (x8.K0(str)) {
            callback.b("handle params is nil");
            return;
        }
        try {
            Map mapD = p.f314980a.d(new JSONObject(str));
            if (context.f313047c != null) {
                String strAa = ((ux.d) ((q1) n0.c(q1.class))).aa(context.f313047c);
                m2.j("ECS_O.NativeHandler.GiftDetail", "set open event callback, eventId:" + strAa, null);
                mapD.put("ecsOpenEventId", strAa);
            }
            m mVarC = n0.c(r1.class);
            o.f(mVarC, "getService(...)");
            r1.xe((r1) mVarC, context.f313045a, mapD, null, 4, null);
            callback.c();
        } catch (Exception e16) {
            m2.e("ECS_O.NativeHandler.GiftDetail", "handle error:" + e16, null);
            callback.b("handle error");
        }
    }
}
