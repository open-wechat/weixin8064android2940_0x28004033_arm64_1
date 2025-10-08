package com.tencent.mm.booter.notification;

import com.tencent.mm.autogen.mmdata.rpt.ServiceNofityNotificationReportStruct;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.ui.chatting.viewitems.pi;
import java.util.Map;
import r53.i3;
import rg0.j1;

/* loaded from: classes9.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f60622d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f60623e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f60624f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f60625g;

    public y(String str, long j16, int i16, String str2) {
        this.f60622d = str;
        this.f60623e = j16;
        this.f60624f = i16;
        this.f60625g = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
        String str = this.f60622d;
        long j16 = this.f60623e;
        i8 i8VarH2 = k8VarKa.H2(str, j16);
        ServiceNofityNotificationReportStruct serviceNofityNotificationReportStruct = new ServiceNofityNotificationReportStruct();
        serviceNofityNotificationReportStruct.f57316d = this.f60624f;
        serviceNofityNotificationReportStruct.f57321i = i8VarH2.getCreateTime() / 1000;
        serviceNofityNotificationReportStruct.f57317e = System.currentTimeMillis() / 1000;
        serviceNofityNotificationReportStruct.f57320h = serviceNofityNotificationReportStruct.b("Content", this.f60625g, true);
        try {
            Map mapC = da.c(i8VarH2.j(), "msg", null);
            String str2 = (String) mapC.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.finder_username");
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            String str4 = (String) mapC.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.notice_type");
            if (str4 == null) {
                str4 = "";
            }
            serviceNofityNotificationReportStruct.f57322j = x8.D1(str4, 0);
            serviceNofityNotificationReportStruct.f57319g = serviceNofityNotificationReportStruct.b("MsgId", ah0.v.t(j16), true);
            String str5 = (String) mapC.get(".msg.fromusername");
            if (str5 == null) {
                str5 = "";
            }
            serviceNofityNotificationReportStruct.f57318f = serviceNofityNotificationReportStruct.b("UserName", str5, true);
            if (x8.K0(str5) && !x8.K0(str2)) {
                serviceNofityNotificationReportStruct.f57318f = serviceNofityNotificationReportStruct.b("UserName", str2, true);
                String str6 = (String) mapC.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.object_id");
                if (str6 == null) {
                    str6 = "";
                }
                serviceNofityNotificationReportStruct.f57325m = serviceNofityNotificationReportStruct.b("feedId", str6, true);
                String str7 = (String) mapC.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.live_id");
                if (str7 != null) {
                    str3 = str7;
                }
                serviceNofityNotificationReportStruct.f57324l = serviceNofityNotificationReportStruct.b("liveId", str3, true);
            }
            serviceNofityNotificationReportStruct.f57323k = x8.K0(serviceNofityNotificationReportStruct.f57318f) ? 0L : pi.c(serviceNofityNotificationReportStruct.f57318f);
            serviceNofityNotificationReportStruct.k();
            m2.j("MicroMsg.MMNotificationReportHelper", "report 32761, " + serviceNofityNotificationReportStruct.n(), null);
        } catch (NullPointerException e16) {
            m2.n("MicroMsg.MMNotificationReportHelper", e16, "reportServiceNotifyNotification", new Object[0]);
        } catch (Throwable th6) {
            m2.n("MicroMsg.MMNotificationReportHelper", th6, "reportServiceNotifyNotification", new Object[0]);
        }
    }
}
