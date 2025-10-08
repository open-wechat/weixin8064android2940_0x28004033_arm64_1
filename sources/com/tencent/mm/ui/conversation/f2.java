package com.tencent.mm.ui.conversation;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.LiveTipsActionReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.ServiceNotifyBoxReportStruct;
import com.tencent.mm.ui.chatting.viewitems.pi;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes14.dex */
public final class f2 {

    /* renamed from: a */
    public static final f2 f194772a = new f2();

    /* renamed from: b */
    public static final HashMap f194773b;

    /* renamed from: c */
    public static long f194774c;

    /* renamed from: d */
    public static long f194775d;

    /* renamed from: e */
    public static long f194776e;

    /* renamed from: f */
    public static long f194777f;

    static {
        HashMap map = new HashMap();
        f194773b = map;
        map.put("notifymessage", new e2());
    }

    public final void a(String talker, View itemView) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(talker, "talker");
        kotlin.jvm.internal.o.g(itemView, "itemView");
        s65.n0 n0Var = (s65.n0) f194773b.get(talker);
        if (n0Var != null) {
            s65.a1.h(itemView, n0Var);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            s65.a1.h(itemView, null);
        }
    }

    public final void b(int i16, int i17, String str, int i18, int i19, com.tencent.mm.storage.i8 msg, int i26) {
        kotlin.jvm.internal.o.g(msg, "msg");
        LiveTipsActionReportStruct liveTipsActionReportStruct = new LiveTipsActionReportStruct();
        liveTipsActionReportStruct.f55834d = i16;
        liveTipsActionReportStruct.f55835e = i17;
        String str2 = "";
        liveTipsActionReportStruct.f55836f = liveTipsActionReportStruct.b("Content", str != null ? wk5.i0.r(str, ",", "", false) : null, true);
        liveTipsActionReportStruct.f55837g = i18;
        liveTipsActionReportStruct.f55838h = i19;
        try {
            Map mapC = com.tencent.mm.sdk.platformtools.da.c(msg.j(), "msg", null);
            String str3 = (String) mapC.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.finder_username");
            if (str3 == null) {
                str3 = "";
            }
            liveTipsActionReportStruct.f55839i = liveTipsActionReportStruct.b("finderUsername", str3, true);
            String str4 = (String) mapC.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.object_id");
            if (str4 == null) {
                str4 = "";
            }
            liveTipsActionReportStruct.f55840j = liveTipsActionReportStruct.b("feedId", str4, true);
            String str5 = (String) mapC.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.live_id");
            if (str5 == null) {
                str5 = "";
            }
            liveTipsActionReportStruct.f55841k = liveTipsActionReportStruct.b("liveId", str5, true);
            String str6 = (String) mapC.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.notice_type");
            if (str6 == null) {
                str6 = "";
            }
            liveTipsActionReportStruct.f55845o = com.tencent.mm.sdk.platformtools.x8.D1(str6, 0);
            String str7 = (String) mapC.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.sessionbuffer");
            if (str7 == null) {
                str7 = "";
            }
            liveTipsActionReportStruct.f55848r = liveTipsActionReportStruct.b("sessionBuffer", str7, true);
            liveTipsActionReportStruct.f55846p = i26 > 0 ? 1L : 0L;
            liveTipsActionReportStruct.f55847q = i26;
            if (i16 == 1) {
                long j16 = f194774c == msg.P0() ? 0L : 1L;
                liveTipsActionReportStruct.f55842l = j16;
                f194775d = j16;
            } else {
                liveTipsActionReportStruct.f55842l = f194775d;
            }
            String str8 = (String) mapC.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.msg_type");
            if (str8 != null) {
                str2 = str8;
            }
            liveTipsActionReportStruct.f55843m = liveTipsActionReportStruct.b("msgType", str2, true);
            liveTipsActionReportStruct.f55844n = liveTipsActionReportStruct.b("msgId", ah0.v.t(msg.P0()), true);
            liveTipsActionReportStruct.k();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvItemExposureHelper", "report 22611, " + liveTipsActionReportStruct.n(), null);
        } catch (NullPointerException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ConvItemExposureHelper", e16, "reportLiveTips", new Object[0]);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ConvItemExposureHelper", th6, "reportLiveTips", new Object[0]);
        }
    }

    public final void c(int i16, int i17, String str, int i18, com.tencent.mm.storage.i8 msg, int i19, String str2) {
        kotlin.jvm.internal.o.g(msg, "msg");
        boolean zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_SERVICE_NOTIFY_MESSAGE_NOTICE_BOOLEAN_SYNC, true);
        ServiceNotifyBoxReportStruct serviceNotifyBoxReportStruct = new ServiceNotifyBoxReportStruct();
        serviceNotifyBoxReportStruct.f57326d = i16;
        serviceNotifyBoxReportStruct.f57331i = i17;
        serviceNotifyBoxReportStruct.f57327e = System.currentTimeMillis() / 1000;
        serviceNotifyBoxReportStruct.f57330h = serviceNotifyBoxReportStruct.b("Content", str != null ? wk5.i0.r(str, ",", "", false) : null, true);
        serviceNotifyBoxReportStruct.f57333k = zO ? 1L : 0L;
        serviceNotifyBoxReportStruct.f57332j = i18;
        serviceNotifyBoxReportStruct.f57342t = serviceNotifyBoxReportStruct.b("sessionId", str2, true);
        try {
            Map mapC = com.tencent.mm.sdk.platformtools.da.c(msg.j(), "msg", null);
            String str3 = (String) mapC.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.finder_username");
            if (str3 == null) {
                str3 = "";
            }
            String str4 = (String) mapC.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.notice_type");
            if (str4 == null) {
                str4 = "";
            }
            serviceNotifyBoxReportStruct.f57335m = com.tencent.mm.sdk.platformtools.x8.D1(str4, 0);
            serviceNotifyBoxReportStruct.f57336n = i19 > 0 ? 1L : 0L;
            serviceNotifyBoxReportStruct.f57337o = i19;
            if (i16 == 1) {
                long j16 = f194774c == msg.P0() ? 0L : 1L;
                serviceNotifyBoxReportStruct.f57334l = j16;
                f194776e = j16;
            } else {
                serviceNotifyBoxReportStruct.f57334l = f194776e;
            }
            serviceNotifyBoxReportStruct.f57329g = serviceNotifyBoxReportStruct.b("MsgId", ah0.v.t(msg.P0()), true);
            String str5 = (String) mapC.get(".msg.appmsg.template_id");
            if (str5 == null) {
                str5 = "";
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(str5) && (str5 = (String) mapC.get(".msg.appmsg.extinfo.notifymsg.templateid")) == null) {
                str5 = "";
            }
            serviceNotifyBoxReportStruct.f57339q = serviceNotifyBoxReportStruct.b("TemplatelD", str5, true);
            String str6 = (String) mapC.get(".msg.fromusername");
            if (str6 == null) {
                str6 = "";
            }
            serviceNotifyBoxReportStruct.f57328f = serviceNotifyBoxReportStruct.b("UserName", str6, true);
            if (com.tencent.mm.sdk.platformtools.x8.K0(str6) && !com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                serviceNotifyBoxReportStruct.f57328f = serviceNotifyBoxReportStruct.b("UserName", str3, true);
            }
            String str7 = (String) mapC.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.object_id");
            if (str7 == null) {
                str7 = "";
            }
            serviceNotifyBoxReportStruct.f57341s = serviceNotifyBoxReportStruct.b("feedId", str7, true);
            String str8 = (String) mapC.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.live_id");
            serviceNotifyBoxReportStruct.f57340r = serviceNotifyBoxReportStruct.b("liveId", str8 == null ? "" : str8, true);
            serviceNotifyBoxReportStruct.f57338p = com.tencent.mm.sdk.platformtools.x8.K0(serviceNotifyBoxReportStruct.f57328f) ? 0L : pi.c(serviceNotifyBoxReportStruct.f57328f);
            serviceNotifyBoxReportStruct.k();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvItemExposureHelper", "report 32753, " + serviceNotifyBoxReportStruct.n(), null);
        } catch (NullPointerException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ConvItemExposureHelper", e16, "reportServiceNotifyBox", new Object[0]);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ConvItemExposureHelper", th6, "reportServiceNotifyBox", new Object[0]);
        }
    }
}
