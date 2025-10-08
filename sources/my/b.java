package my;

import android.content.Context;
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
import rg0.j1;
import ux.d;
import ux.l;
import ux.o0;

/* loaded from: classes7.dex */
public final class b extends ny.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String name) {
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
            m2.j("ECS_O.NativeHandler.GivePreviewCover", "handle params nil", null);
            callback.b("handle params nil");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            p pVar = p.f314980a;
            Map mapD = pVar.d(jSONObject);
            String strAa = ((d) ((q1) n0.c(q1.class))).aa(context.f313047c);
            m2.j("ECS_O.NativeHandler.GivePreviewCover", "set open event callback, eventId:" + strAa, null);
            mapD.put("ecsOpenEventId", strAa);
            r1 r1Var = (r1) n0.c(r1.class);
            Context context2 = context.f313045a;
            ((o0) r1Var).getClass();
            String strK = j1.b().k();
            o.d(strK);
            mapD.put("giverNickName", pVar.b(strK));
            l.f376608a.a(context2, mapD, "ecs_gift_give_preview_cover", null);
            callback.c();
        } catch (Exception e16) {
            m2.e("ECS_O.NativeHandler.GivePreviewCover", "handle error:" + e16, null);
            callback.b("handle error");
        }
    }
}
