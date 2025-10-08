package lw2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import cw2.m0;
import ol1.x;
import wk5.n0;
import wq4.b4;
import wq4.o3;
import yy0.j1;

/* loaded from: classes9.dex */
public final class n extends ql1.e implements x {
    @Override // ql1.e
    public boolean A(Object obj, o3 rawBypMsg) {
        String str;
        ow2.e localSessionInfo = (ow2.e) obj;
        kotlin.jvm.internal.o.g(localSessionInfo, "localSessionInfo");
        kotlin.jvm.internal.o.g(rawBypMsg, "rawBypMsg");
        b4 b4Var = rawBypMsg.f406211d;
        boolean z16 = rawBypMsg.f406215h;
        String str2 = rawBypMsg.f406212e;
        String strG = j1.g(b4Var.f395285f);
        String strG2 = j1.g(b4Var.f395284e);
        String strW = w(rawBypMsg);
        String strV = v(rawBypMsg);
        com.tencent.mm.protobuf.f from = new ew2.c().parseFrom(rawBypMsg.f406214g.f181696a);
        kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.plugin.gamelife.autogen.GameLifeMsgExtInfo");
        ew2.c cVar = (ew2.c) from;
        ew2.m mVar = cVar.f224371f;
        if (mVar != null && (str = mVar.f224388e) != null && !n0.y(str, "20008", false)) {
            rg0.j1.u().d().x(y2.USERINFO_GAME_LIFE_LAST_SAVED_MSG_TYPE_INT, Integer.valueOf(cVar.f224371f.f224387d));
            rg0.j1.u().d().x(y2.USERINFO_GAME_LIFE_LAST_SAVED_EXTERN_INFO_STRING, cVar.f224371f.f224388e);
        }
        localSessionInfo.field_sessionId = str2;
        localSessionInfo.field_selfUserName = strV;
        localSessionInfo.field_talker = strW;
        localSessionInfo.field_extInfo = cVar;
        m2.j(this.f337990h, "[beforeProcessAddMsg] svrMsgId=" + rawBypMsg.f406211d.f395294r + " isSender=" + z16 + " msgType=" + rawBypMsg.f406211d.f395286g + " createTime=" + rawBypMsg.f406211d.f395291o + " fromUser=" + strG2 + " toUser=" + strG + " sessionId=" + rawBypMsg.f406212e + ' ', null);
        return true;
    }

    @Override // ol1.c
    public int n() {
        return 3;
    }

    @Override // ol1.c
    public int o() {
        return 5;
    }

    @Override // ql1.e
    public Object u(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        return ((m0) bv4.n0.c(m0.class)).Ca().x0(sessionId);
    }

    @Override // ql1.e
    public void z(Object obj, String sessionId) {
        ow2.e session = (ow2.e) obj;
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        ow2.k kVarCa = ((m0) bv4.n0.c(m0.class)).Ca();
        String field_selfUserName = session.field_selfUserName;
        kotlin.jvm.internal.o.f(field_selfUserName, "field_selfUserName");
        String field_talker = session.field_talker;
        kotlin.jvm.internal.o.f(field_talker, "field_talker");
        kVarCa.G0(sessionId, field_selfUserName, field_talker, session.field_extInfo);
    }
}
