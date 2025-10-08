package ep1;

import com.tencent.mm.autogen.events.BypPayMsgReportEvent;
import com.tencent.mm.sdk.platformtools.x8;
import r53.j4;
import wq4.b4;
import wq4.o3;

/* loaded from: classes7.dex */
public final class d2 extends ol1.c implements ol1.x {

    /* renamed from: h, reason: collision with root package name */
    public final String f222729h = "PayBypMsgSyncHandler";

    public static final boolean u(d2 d2Var) {
        d2Var.getClass();
        if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_revert_byp_notify, false)) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j(d2Var.f222729h, "revertBypNotify", null);
        return false;
    }

    @Override // ol1.c
    public int n() {
        return 11;
    }

    @Override // ol1.c
    public int o() {
        return 11;
    }

    @Override // ol1.c
    public j4 p() {
        return new c2(this);
    }

    @Override // ol1.c
    public String s(o3 rawBypMsg) {
        kotlin.jvm.internal.o.g(rawBypMsg, "rawBypMsg");
        BypPayMsgReportEvent bypPayMsgReportEvent = new BypPayMsgReportEvent();
        dl.m1 m1Var = bypPayMsgReportEvent.f51368g;
        m1Var.f213560a = 1;
        m1Var.f213563d = 2;
        b4 b4Var = rawBypMsg.f406211d;
        m1Var.f213562c = b4Var.f395294r;
        m1Var.f213566g = yy0.j1.g(b4Var != null ? b4Var.f395287h : null);
        b4 b4Var2 = rawBypMsg.f406211d;
        String strR = "";
        String str = x8.K0(yy0.j1.g(b4Var2 != null ? b4Var2.f395287h : null)) ? "1|" : "";
        b4 b4Var3 = rawBypMsg.f406211d;
        if (x8.K0(yy0.j1.g(b4Var3 != null ? b4Var3.f395284e : null))) {
            str = str + "2|";
        }
        b4 b4Var4 = rawBypMsg.f406211d;
        if (x8.K0(yy0.j1.g(b4Var4 != null ? b4Var4.f395285f : null))) {
            str = str + '3';
        }
        m1Var.f213561b = str;
        bypPayMsgReportEvent.e();
        b4 b4Var5 = rawBypMsg.f406211d;
        String str2 = b4Var5 != null ? b4Var5.f395292p : null;
        boolean zK0 = x8.K0(str2);
        String str3 = this.f222729h;
        if (zK0) {
            com.tencent.mm.sdk.platformtools.m2.j(str3, "origin msgsource is null", null);
            strR = "<msgsource><byp_sessionId>" + rawBypMsg + ".msg_session_id</byp_sessionId></msgsource>";
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(str3, "origin msgsource is " + str2, null);
            if (str2 != null) {
                strR = wk5.i0.r(str2, "</msgsource>", "<byp_sessionId>" + rawBypMsg + ".msg_session_id</byp_sessionId></msgsource>", false);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(str3, "target msgsource is " + strR, null);
        return strR;
    }
}
