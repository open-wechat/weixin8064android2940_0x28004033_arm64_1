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
import ox.r1;
import ux.l;
import ux.o0;

/* loaded from: classes7.dex */
public final class c extends ny.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String name) {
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
            r1 r1Var = (r1) n0.c(r1.class);
            Context context2 = context.f313045a;
            Map mapD = p.f314980a.d(jSONObject);
            ((o0) r1Var).getClass();
            l.f376608a.a(context2, mapD, "ecs_gift_give_preview_cover_v2", null);
            callback.c();
        } catch (Exception e16) {
            m2.e("ECS_O.NativeHandler.GivePreviewCover", "handle error:" + e16, null);
            callback.b("handle error");
        }
    }
}
