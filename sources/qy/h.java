package qy;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import gf5.x5;
import java.util.Map;
import kotlin.jvm.internal.o;
import oh5.l;
import org.json.JSONException;
import org.json.JSONObject;
import ox.x1;
import ph5.c1;
import ux.d1;
import ux.k;

/* loaded from: classes7.dex */
public final class h extends ny.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String name) {
        super(name);
        o.g(name, "name");
    }

    @Override // jy.b
    public void b(np.a context, x5 jumpInfo, jy.c callback) throws JSONException {
        o.g(context, "context");
        o.g(jumpInfo, "jumpInfo");
        o.g(callback, "callback");
        if (context.a() == null) {
            callback.b("handle nativeExtraData is nil");
            return;
        }
        if (((oc) ((b5) n0.c(b5.class))).ma()) {
            callback.b("current device has issue on transparent mode.");
            return;
        }
        JSONObject jSONObjectA = context.a();
        o.d(jSONObjectA);
        x1 x1Var = (x1) n0.c(x1.class);
        Context context2 = context.f313045a;
        l lVar = new l("ticket", jSONObjectA.optString("ticket"));
        l lVar2 = new l("displayName", jSONObjectA.optString("displayName"));
        l lVar3 = new l("headImgUrl", jSONObjectA.optString("headImgUrl"));
        l lVar4 = new l("recipientType", Integer.valueOf(jSONObjectA.optInt("recipientType")));
        l lVar5 = new l("chatRoomMemberNum", Integer.valueOf(jSONObjectA.optInt("chatRoomMemberNum")));
        l lVar6 = new l("if_chat", Integer.valueOf(jSONObjectA.optInt("if_chat")));
        l lVar7 = new l("chat_session_id", jSONObjectA.optString("chat_session_id"));
        l lVar8 = new l("recipientNickName", jSONObjectA.optString("displayName"));
        l lVar9 = new l("isFromChat", 1);
        l lVar10 = new l("chatRoomHash", jSONObjectA.optString("chatRoomHash"));
        JSONObject jSONObjectA2 = context.a();
        o.d(jSONObjectA2);
        Map mapK = c1.k(lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7, lVar8, lVar9, lVar10, new l("userName", jSONObjectA2.getString("talkerUsername")));
        ((d1) x1Var).getClass();
        kotlinx.coroutines.l.d(ux.l.f376609b, null, null, new k(mapK, context2, null), 3, null);
        ((gj1.d) ((hj1.l) n0.c(hj1.l.class))).fa(hj1.b.C);
        callback.c();
    }
}
