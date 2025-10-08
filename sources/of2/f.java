package of2;

import ah0.z;
import com.tencent.mm.plugin.finder.storage.rc0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import kotlin.jvm.internal.o;
import nt0.w1;
import oh5.g;
import oh5.h;
import oh5.n;
import pp2.u9;
import t32.x1;
import wq4.ig2;
import wq4.o3;
import yy0.j1;

/* loaded from: classes9.dex */
public abstract class f extends ql1.e {

    /* renamed from: m */
    public final int f319304m;

    /* renamed from: n */
    public final g f319305n = h.a(d.f319302d);

    public f(int i16) {
        this.f319304m = i16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v4 */
    @Override // ql1.e
    public boolean A(Object obj, o3 rawBypMsg) {
        int i16;
        int i17;
        x1 localSessionInfo = (x1) obj;
        o.g(localSessionInfo, "localSessionInfo");
        o.g(rawBypMsg, "rawBypMsg");
        String str = rawBypMsg.f406212e;
        ig2 ig2Var = new ig2();
        com.tencent.mm.protobuf.g gVar = rawBypMsg.f406214g;
        String str2 = this.f337990h;
        if (gVar == null || ig2Var.parseFrom(gVar.g()) == null) {
            m2.e(str2, "extInfo is null! fromUser=" + rawBypMsg.f406211d.f395284e + " toUser=" + rawBypMsg.f406211d.f395285f + " sessionId=" + rawBypMsg.f406212e, null);
        }
        String str3 = localSessionInfo.field_senderUserName;
        boolean z16 = str3 == null || str3.length() == 0;
        boolean z17 = localSessionInfo.systemRowid > 0;
        ?? r132 = (ig2Var.getInteger(1) & 1) > 0 ? 1 : 0;
        int i18 = localSessionInfo.field_rejectMsg;
        String strV = v(rawBypMsg);
        String strW = w(rawBypMsg);
        if (d3.M3(strV)) {
            i16 = 3;
            i17 = 1;
        } else if ((ig2Var.getInteger(1) & 2) > 0) {
            i17 = 1;
            i16 = 2;
        } else if (z17) {
            m2.e(str2, "this sessionId[" + str + "] has exist, but it will be move to hi holder. just return", null);
            g0 g0Var = g0.INSTANCE;
            g0Var.c(20492, 4L, 1L, str);
            g0Var.B(1473L, 4L, 1L);
            i16 = localSessionInfo.field_type;
            i17 = 1;
        } else {
            i17 = 1;
            i16 = 1;
        }
        int i19 = (ig2Var.getInteger(i17) & 4) > 0 ? 1 : 0;
        if (!d3.N3(strW) && !d3.L3(strW)) {
            m2.e(str2, "[beforeProcessAddMsg] talker[" + strW + "] is invalid.", null);
            g0 g0Var2 = g0.INSTANCE;
            g0Var2.c(20492, 3L, 1L, strW);
            g0Var2.B(1473L, 3L, 1L);
            return false;
        }
        boolean z18 = (localSessionInfo.field_type == i16 && r132 == localSessionInfo.field_actionPermission && i19 == localSessionInfo.field_disableSendMsg && o.b(strW, localSessionInfo.field_talker) && !z16) ? false : true;
        localSessionInfo.field_type = i16;
        localSessionInfo.field_actionPermission = r132;
        localSessionInfo.field_disableSendMsg = i19;
        localSessionInfo.field_talker = strW;
        localSessionInfo.field_rejectMsg = i18;
        localSessionInfo.field_senderUserName = strV;
        m2.j(str2, "[beforeProcessAddMsg] isNeedReplaceSession=" + z18 + " svrMsgId=" + rawBypMsg.f406211d.f395294r + " isSender=" + rawBypMsg + ".isSender msgType=" + rawBypMsg.f406211d.f395286g + " createTime=" + rawBypMsg.f406211d.f395291o + " isExitSessionInfo=" + z17 + " isSupportSendMedia=" + ((boolean) r132) + " convType=" + i16 + " fromUser=" + rawBypMsg.f406211d.f395284e + " toUser=" + rawBypMsg.f406211d.f395285f + " sessionId=" + rawBypMsg.f406212e + " actionPermission=" + ((int) r132) + " extInfo=" + ig2Var.getInteger(1) + " myUserName:" + strV + " isSenderUserNameEmpty:" + z16 + ", followFlag:" + localSessionInfo.field_followFlag, null);
        return z18;
    }

    @Override // ol1.c
    public int n() {
        return this.f319304m;
    }

    @Override // ol1.c
    public int o() {
        return 4;
    }

    @Override // ol1.c
    public boolean t(Exception e16) {
        o.g(e16, "e");
        z.a(np2.b.f313277b, this.f337990h, false, null, null, false, false, new e(e16), 60, null);
        return false;
    }

    @Override // ql1.e
    public Object u(String sessionId) {
        o.g(sessionId, "sessionId");
        return ((rc0) ((n) this.f319305n).getValue()).R0(sessionId);
    }

    @Override // ql1.e
    public String v(o3 rawBypMsg) {
        o.g(rawBypMsg, "rawBypMsg");
        String strG = j1.g(rawBypMsg.f406211d.f395284e);
        String strG2 = j1.g(rawBypMsg.f406211d.f395285f);
        if (!rawBypMsg.f406215h) {
            strG = strG2;
        }
        if (!d3.N3(strG)) {
            o.d(strG);
            return strG;
        }
        String strS = w1.s();
        o.d(strS);
        return strS;
    }

    @Override // ql1.e
    public void z(Object obj, String sessionId) {
        x1 session = (x1) obj;
        o.g(session, "session");
        o.g(sessionId, "sessionId");
        rc0 rc0Var = (rc0) ((n) this.f319305n).getValue();
        String field_talker = session.field_talker;
        o.f(field_talker, "field_talker");
        int i16 = session.field_type;
        int i17 = session.field_actionPermission;
        u9 u9Var = u9.f329595d;
        int i18 = session.field_rejectMsg;
        int i19 = session.field_disableSendMsg;
        String field_senderUserName = session.field_senderUserName;
        o.f(field_senderUserName, "field_senderUserName");
        rc0Var.S0(sessionId, field_talker, i16, i17, u9Var, i18, i19, field_senderUserName, session.field_followFlag, session.field_disableSendmsgNeedFollow);
    }
}
