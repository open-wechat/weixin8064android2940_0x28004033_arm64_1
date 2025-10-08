package ca1;

import com.tencent.mm.autogen.mmdata.rpt.WxaUpdatableMsgReportStruct;
import com.tencent.mm.plugin.appbrand.service.y4;
import h21.b5;

/* loaded from: classes7.dex */
public class l1 implements y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f21181a;

    public l1(m1 m1Var) {
        this.f21181a = m1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public void a(b5 b5Var) {
        int i16;
        vt0.q0 q0Var = (vt0.q0) bv4.n0.c(vt0.q0.class);
        m1 m1Var = this.f21181a;
        vn0.e eVarDa = ((k2) q0Var).da(m1Var.f21183e.f385009h);
        if (eVarDa != null && (i16 = eVarDa.field_msgType) != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaSubscribeMsgService", "msgType: %d, report ignore", Integer.valueOf(i16));
            return;
        }
        fl.c1 c1Var = fl.c1.DEFAULT;
        fl.d1 d1Var = fl.d1.DEFAULT;
        if (eVarDa != null) {
            int i17 = eVarDa.field_msgState;
            if (i17 == 1) {
                c1Var = fl.c1.DONE;
            } else if (i17 == 0) {
                c1Var = fl.c1.DOING;
            }
            int i18 = eVarDa.field_btnState;
            if (i18 == 2) {
                d1Var = fl.d1.SUBSCRIBE;
            } else if (i18 == 0 || i18 == 1) {
                d1Var = fl.d1.NOTSUBSCRIBE;
            }
        }
        int i19 = b5Var.D0() == null ? 0 : b5Var.D0().f258291d;
        WxaUpdatableMsgReportStruct wxaUpdatableMsgReportStruct = new WxaUpdatableMsgReportStruct();
        vn0.d dVar = m1Var.f21183e;
        wxaUpdatableMsgReportStruct.f60144d = wxaUpdatableMsgReportStruct.b("AppId", dVar.f385005d, true);
        wxaUpdatableMsgReportStruct.f60145e = wxaUpdatableMsgReportStruct.b("PageId", dVar.f385007f, true);
        wxaUpdatableMsgReportStruct.f60147g = wxaUpdatableMsgReportStruct.b("ShareTicket", dVar.f385007f, true);
        String str = m1Var.f21184f;
        wxaUpdatableMsgReportStruct.f60148h = wxaUpdatableMsgReportStruct.b("ChattingId", str, true);
        wxaUpdatableMsgReportStruct.f60149i = str.toLowerCase().endsWith("@chatroom") ? fl.b1.YES : fl.b1.NO;
        wxaUpdatableMsgReportStruct.f60150j = fl.a1.CLICKSTARTGAME;
        wxaUpdatableMsgReportStruct.f60151k = 0L;
        wxaUpdatableMsgReportStruct.f60152l = wxaUpdatableMsgReportStruct.b("SceneNote", "", true);
        wxaUpdatableMsgReportStruct.f60155o = fl.z0.a(i19 + 1000);
        wxaUpdatableMsgReportStruct.f60146f = wxaUpdatableMsgReportStruct.i();
        wxaUpdatableMsgReportStruct.f60153m = c1Var;
        wxaUpdatableMsgReportStruct.f60154n = d1Var;
        wxaUpdatableMsgReportStruct.k();
    }
}
