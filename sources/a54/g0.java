package a54;

import bv4.n0;
import com.tencent.mm.repairer.config.textstatus.multiple.RepairerConfigTextStatusMsgParseByAff;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.status.StatusXmlParseManager;
import gf5.jd0;
import gf5.k90;
import gf5.y90;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import s44.r1;
import v55.c1;
import wq4.b4;
import wq4.o3;
import wq4.oh5;
import yy0.j1;

/* loaded from: classes9.dex */
public final class g0 extends ql1.e implements ol1.x {

    /* renamed from: m, reason: collision with root package name */
    public final String f1270m = "MicroMsg.TextStatus.TextStatusMsgSyncHandler";

    public g0() {
        new ConcurrentHashMap();
    }

    @Override // ql1.e
    public boolean A(Object obj, o3 rawBypMsg) {
        y44.n localSessionInfo = (y44.n) obj;
        kotlin.jvm.internal.o.g(localSessionInfo, "localSessionInfo");
        kotlin.jvm.internal.o.g(rawBypMsg, "rawBypMsg");
        String str = localSessionInfo.field_senderUserName;
        boolean z16 = str == null || str.length() == 0;
        boolean z17 = localSessionInfo.systemRowid > 0;
        int i16 = localSessionInfo.field_rejectMsg;
        String strV = v(rawBypMsg);
        String strW = w(rawBypMsg);
        boolean z18 = !kotlin.jvm.internal.o.b(strW, localSessionInfo.field_talker) || z16;
        localSessionInfo.field_talker = strW;
        localSessionInfo.field_rejectMsg = i16;
        localSessionInfo.field_senderUserName = strV;
        m2.j(this.f1270m, "[beforeProcessAddMsg] isNeedReplaceSession=" + z18 + " svrMsgId=" + rawBypMsg.f406211d.f395294r + " isSender=" + rawBypMsg + ".isSender msgType=" + rawBypMsg.f406211d.f395286g + " createTime=" + rawBypMsg.f406211d.f395291o + " isExitSessionInfo=" + z17 + " fromUser=" + rawBypMsg.f406211d.f395284e + " toUser=" + rawBypMsg.f406211d.f395285f + " sessionId=" + rawBypMsg.f406212e + " myUserName:" + strV + " isSenderUserNameEmpty:" + z16, null);
        return z18;
    }

    public final void B(y90 y90Var) {
        if (y90Var == null) {
            return;
        }
        boolean[] zArr = y90Var.f246347i;
        k90 k90Var = zArr[5] ? y90Var.f246346h : new k90();
        String strE = k90Var != null ? k90Var.e() : null;
        if (strE == null) {
            strE = "";
        }
        String strF = k90Var != null ? k90Var.f() : null;
        String str = strF != null ? strF : "";
        StringBuilder sb6 = new StringBuilder("handleStatusXmlParseResponse: ");
        sb6.append(strE);
        sb6.append(", ");
        sb6.append(str);
        sb6.append(", ");
        boolean z16 = zArr[4];
        jd0 jd0Var = jd0.StatusXmlUpdateNone;
        sb6.append((z16 ? y90Var.f246345g : jd0Var).name());
        String string = sb6.toString();
        String str2 = this.f1270m;
        m2.j(str2, string, null);
        if (zArr[4]) {
            jd0Var = y90Var.f246345g;
        }
        int i16 = jd0Var == null ? -1 : f0.f1269a[jd0Var.ordinal()];
        if (i16 == 1) {
            j54.a aVarD = h54.o.f259209a.d(false);
            j54.g gVar = aVarD instanceof j54.g ? (j54.g) aVarD : null;
            if (gVar != null) {
                gVar.s(str, strE);
            }
            p64.n.f325388a.a(strE, 7);
            return;
        }
        if (i16 != 2) {
            return;
        }
        r44.f fVar = r44.f.f341984a;
        kotlin.jvm.internal.o.d(k90Var);
        b64.f fVarE = r44.f.e(fVar, k90Var, null, 2, null);
        m2.j(str2, "StatusXmlUpdateExtInfo: result=" + y90Var.f246342d + ", " + fVarE, null);
        h54.o oVar = h54.o.f259209a;
        j54.a aVarD2 = oVar.d(true);
        j54.d dVar = aVarD2 instanceof j54.d ? (j54.d) aVarD2 : null;
        j54.a aVarD3 = oVar.d(false);
        j54.g gVar2 = aVarD3 instanceof j54.g ? (j54.g) aVarD3 : null;
        b64.f fVarW = dVar != null ? dVar.w(fVarE) : null;
        if (fVarW != null) {
            fVarE.systemRowid = fVarW.systemRowid;
        }
        if (gVar2 != null) {
            gVar2.f(fVarE);
        }
        if (y90Var.f246342d) {
            m2.j(str2, "handleStatusXmlParseResponse: desc:" + fVarE.field_Description + ", user:" + k90Var.f(), null);
            s54.u uVar = s54.u.f352096a;
            String strF2 = k90Var.f();
            kotlin.jvm.internal.o.f(strF2, "getUserName(...)");
            uVar.j(strF2, fVarE);
            if (dVar != null) {
                String strE2 = k90Var.e();
                kotlin.jvm.internal.o.f(strE2, "getStatusId(...)");
                String strF3 = k90Var.f();
                kotlin.jvm.internal.o.f(strF3, "getUserName(...)");
                dVar.x(4, strE2, strF3);
            }
        }
    }

    @Override // ol1.c
    public int n() {
        return 9;
    }

    @Override // ol1.c
    public int o() {
        return 9;
    }

    @Override // ql1.e
    public Object u(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        return e54.x.f218689d.r().x0(sessionId);
    }

    @Override // ql1.e
    public String x() {
        return this.f1270m;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // ql1.e
    public boolean y(o3 rawBypMsg) throws NumberFormatException {
        kotlin.jvm.internal.o.g(rawBypMsg, "rawBypMsg");
        b4 b4Var = rawBypMsg.f406211d;
        int i16 = b4Var.f395286g;
        if (b4Var != null) {
            StringBuilder sb6 = new StringBuilder("FromUserName=");
            sb6.append(b4Var.f395284e);
            sb6.append(" ToUserName=");
            sb6.append(b4Var.f395285f);
            sb6.append(" MsgType=");
            sb6.append(b4Var.f395286g);
            sb6.append(" NewMsgId=");
            sb6.append(b4Var.f395294r);
            sb6.append(" content=");
            sb6.append(j1.g(b4Var.f395287h));
        }
        b4 b4Var2 = rawBypMsg.f406211d;
        if (b4Var2.f395286g != 10002) {
            return false;
        }
        oh5 oh5Var = b4Var2.f395287h;
        String str = oh5Var != null ? oh5Var.f406577d : null;
        Map mapC = da.c(str, "sysmsg", null);
        String str2 = (String) mapC.get(".sysmsg.$type");
        m2.j(this.f1270m, "processMsg: type\uff1a%s", str2);
        boolean z16 = true;
        if (r1.e(str2, true) == 0) {
            return true;
        }
        u44.c cVar = u44.c.f369894a;
        if (r44.u.f342024d) {
            RepairerConfigTextStatusMsgParseByAff repairerConfigTextStatusMsgParseByAff = new RepairerConfigTextStatusMsgParseByAff();
            int iG = c1.f378898a.g(repairerConfigTextStatusMsgParseByAff);
            if (iG != 2 && (iG == 3 || 1 != ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Ta(repairerConfigTextStatusMsgParseByAff))) {
                z16 = false;
            }
            m2.j("MicroMsg.TextStatus.StatusLogicConfig", "canParseMsgByAff: " + z16, null);
        } else {
            z16 = false;
        }
        if (!z16) {
            if (str2 == null) {
                return false;
            }
            int iHashCode = str2.hashCode();
            if (iHashCode == -1813338250) {
                if (!str2.equals("textstatuslike")) {
                    return false;
                }
                r44.f0.f341985a.B(mapC);
                return false;
            }
            if (iHashCode == -1306850335) {
                if (!str2.equals("modtextstatus")) {
                    return false;
                }
                e54.x.f218689d.b(mapC);
                return false;
            }
            if (iHashCode != 1667082797 || !str2.equals("statuscomment")) {
                return false;
            }
            e54.x.f218689d.f(mapC);
            return false;
        }
        if (str2 == null) {
            return false;
        }
        switch (str2.hashCode()) {
            case -1813338250:
                if (str2.equals("textstatuslike")) {
                    r44.f0.f341985a.B(mapC);
                    break;
                }
                break;
            case -1461318868:
                if (str2.equals("statusmodify")) {
                    StatusXmlParseManager statusXmlParseManager = StatusXmlParseManager.getInstance();
                    if (str == null) {
                        str = "";
                    }
                    B(statusXmlParseManager.dealNewModifyStatusXml(str));
                    break;
                }
                break;
            case -1306850335:
                if (str2.equals("modtextstatus")) {
                    StatusXmlParseManager statusXmlParseManager2 = StatusXmlParseManager.getInstance();
                    if (str == null) {
                        str = "";
                    }
                    B(statusXmlParseManager2.dealModTextXml(str));
                    break;
                }
                break;
            case 1667082797:
                if (str2.equals("statuscomment")) {
                    e54.x.f218689d.f(mapC);
                    break;
                }
                break;
        }
        return false;
    }

    @Override // ql1.e
    public void z(Object obj, String sessionId) {
        y44.n session = (y44.n) obj;
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        c54.d dVarR = e54.x.f218689d.r();
        String field_talker = session.field_talker;
        kotlin.jvm.internal.o.f(field_talker, "field_talker");
        int i16 = session.field_type;
        int i17 = session.field_actionPermission;
        int i18 = session.field_rejectMsg;
        int i19 = session.field_disableSendMsg;
        String field_senderUserName = session.field_senderUserName;
        kotlin.jvm.internal.o.f(field_senderUserName, "field_senderUserName");
        dVarR.G0(sessionId, field_talker, i16, i17, i18, i19, field_senderUserName);
    }
}
