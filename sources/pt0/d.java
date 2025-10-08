package pt0;

import android.os.Build;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.chatting.component.gc;
import com.tencent.mm.ui.chatting.component.hc;
import com.tencent.soter.core.biometric.FingerprintManagerProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import nt0.n8;
import vc5.h;
import vn.w0;

/* loaded from: classes7.dex */
public class d {

    /* renamed from: a */
    public final ArrayList f330584a = new ArrayList();

    public final void a(String str, Map map) {
        String str2 = str + "chatting.";
        String str3 = (String) map.get(str2 + FingerprintManagerProxy.FINGERPRINT_SERVICE);
        boolean z16 = x8.f182599a;
        if (str3 == null) {
            str3 = "";
        }
        if (str2.equals(".sysmsg.banner.monitorbanner_n.") && !x8.K0(str3)) {
            m2.e("MicroMsg.ChattingMonitoredBannerStorage", "monitorbanner_n must NOT contain fingerprint.", null);
            return;
        }
        String str4 = (String) map.get(str2.concat("deviceuuid"));
        if (str4 == null) {
            str4 = "";
        }
        if (!x8.K0(str4) && !h.f380943a.a(str4, w0.k(), "MicroMsg.ChattingMonitoredBannerStorage", false)) {
            m2.e("MicroMsg.ChattingMonitoredBannerStorage", "deviceUuid not match:".concat(str4), null);
            return;
        }
        String str5 = (String) map.get(str2.concat("url"));
        if (str5 == null) {
            str5 = "";
        }
        String str6 = (String) map.get(str2.concat("wording"));
        if (str6 == null) {
            str6 = "";
        }
        long jU = x8.U((String) map.get(str2.concat("duration")), 0L);
        boolean z17 = x8.O((String) map.get(str2.concat("autotrigger")), 0) == 1;
        boolean z18 = x8.O((String) map.get(str2.concat("closable")), 0) == 1;
        String str7 = str + "mainframe.";
        String str8 = (String) map.get(str7 + "url");
        if (str8 == null) {
            str8 = "";
        }
        String str9 = (String) map.get(str7 + "wording");
        String str10 = str9 != null ? str9 : "";
        String str11 = str8;
        String str12 = str3;
        long jU2 = x8.U((String) map.get(str7 + "duration"), 0L);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str7);
        sb6.append("autotrigger");
        boolean z19 = x8.O((String) map.get(sb6.toString()), 0) == 1;
        StringBuilder sb7 = new StringBuilder();
        sb7.append(str7);
        sb7.append("closable");
        boolean z26 = x8.O((String) map.get(sb7.toString()), 0) == 1;
        if (x8.K0(str10) && x8.K0(str6)) {
            return;
        }
        n8.b().q().x(y2.USERINFO_CHATTING_MONITOR_MAIN_WORDING_STRING_SYNC, str6);
        n8.b().q().x(y2.USERINFO_CHATTING_MONITOR_MAIN_URL_STRING_SYNC, str5);
        n8.b().q().x(y2.USERINFO_CHATTING_MONITOR_MAIN_INTERVAL_LONG_SYNC, Long.valueOf(jU));
        n8.b().q().x(y2.USERINFO_CHATTING_MONITOR_MAIN_CLOSABLE_BOOLEAN_SYNC, Boolean.valueOf(z18));
        n8.b().q().x(y2.USERINFO_CHATTING_MONITOR_MAIN_AUTOTRIGGER_BOOLEAN_SYNC, Boolean.valueOf(z17));
        n8.b().q().x(y2.USERINFO_CHATTING_MONITOR_FINGER_PRINT_STRING_SYNC, str12);
        r2 r2VarQ = n8.b().q();
        y2 y2Var = y2.USERINFO_CHATTING_BANNER_CLOSED_BOOLEAN_SYNC;
        Boolean bool = Boolean.FALSE;
        r2VarQ.x(y2Var, bool);
        n8.b().q().x(y2.USERINFO_MAIN_MONITOR_MAIN_WORDING_STRING_SYNC, str10);
        n8.b().q().x(y2.USERINFO_MAIN_MONITOR_MAIN_URL_STRING_SYNC, str11);
        n8.b().q().x(y2.USERINFO_MAIN_MONITOR_MAIN_INTERVAL_LONG_SYNC, Long.valueOf(jU2));
        n8.b().q().x(y2.USERINFO_MAIN_MONITOR_MAIN_CLOSABLE_BOOLEAN_SYNC, Boolean.valueOf(z26));
        n8.b().q().x(y2.USERINFO_MAIN_MONITOR_MAIN_AUTOTRIGGER_BOOLEAN_SYNC, Boolean.valueOf(z19));
        n8.b().q().x(y2.USERINFO_MONITOR_BANNER_MSG_COME_TIME_TICKS_LONG_SYNC, Long.valueOf(x8.i1()));
        n8.b().q().x(y2.USERINFO_MAIN_BANNER_CLOSED_BOOLEAN_SYNC, bool);
        n8.b().q().x(y2.USERINFO_MONITOR_IS_TRIGGERED_BOOLEAN_SYNC, bool);
        n8.b().q().i(true);
        b();
    }

    public void b() {
        synchronized (d.class) {
            Iterator it = this.f330584a.iterator();
            while (it.hasNext()) {
                hc hcVar = (hc) ((b) it.next());
                hcVar.f187502a.f186947d.p().post(new gc(hcVar));
            }
        }
    }

    public void c(c cVar) {
        if (cVar == c.Main) {
            n8.b().q().x(y2.USERINFO_MAIN_MONITOR_MAIN_INTERVAL_LONG_SYNC, 0L);
            b();
        } else if (cVar == c.Chatting) {
            if (((Boolean) n8.b().q().m(y2.USERINFO_CHATTING_MONITOR_MAIN_AUTOTRIGGER_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue()) {
                n8.b().q().x(y2.USERINFO_CHATTING_BANNER_CLOSED_BOOLEAN_SYNC, Boolean.TRUE);
            } else {
                n8.b().q().x(y2.USERINFO_CHATTING_MONITOR_MAIN_INTERVAL_LONG_SYNC, 0L);
            }
            b();
        }
    }

    public boolean d(c cVar) {
        long jLongValue;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        String str;
        long jI1 = x8.i1();
        long jLongValue2 = ((Long) n8.b().q().m(y2.USERINFO_MONITOR_BANNER_MSG_COME_TIME_TICKS_LONG_SYNC, -1L)).longValue();
        String str2 = (String) n8.b().q().m(y2.USERINFO_CHATTING_MONITOR_FINGER_PRINT_STRING_SYNC, "");
        if (cVar == c.Chatting) {
            jLongValue = ((Long) n8.b().q().m(y2.USERINFO_CHATTING_MONITOR_MAIN_INTERVAL_LONG_SYNC, 0L)).longValue();
            r2 r2VarQ = n8.b().q();
            y2 y2Var = y2.USERINFO_CHATTING_BANNER_CLOSED_BOOLEAN_SYNC;
            Boolean bool = Boolean.FALSE;
            zBooleanValue = ((Boolean) r2VarQ.m(y2Var, bool)).booleanValue();
            zBooleanValue2 = ((Boolean) n8.b().q().m(y2.USERINFO_CHATTING_MONITOR_MAIN_AUTOTRIGGER_BOOLEAN_SYNC, bool)).booleanValue();
            str = (String) n8.b().q().m(y2.USERINFO_CHATTING_MONITOR_MAIN_WORDING_STRING_SYNC, "");
        } else {
            jLongValue = ((Long) n8.b().q().m(y2.USERINFO_MAIN_MONITOR_MAIN_INTERVAL_LONG_SYNC, 0L)).longValue();
            r2 r2VarQ2 = n8.b().q();
            y2 y2Var2 = y2.USERINFO_MAIN_BANNER_CLOSED_BOOLEAN_SYNC;
            Boolean bool2 = Boolean.FALSE;
            zBooleanValue = ((Boolean) r2VarQ2.m(y2Var2, bool2)).booleanValue();
            zBooleanValue2 = ((Boolean) n8.b().q().m(y2.USERINFO_MAIN_MONITOR_MAIN_AUTOTRIGGER_BOOLEAN_SYNC, bool2)).booleanValue();
            str = (String) n8.b().q().m(y2.USERINFO_MAIN_MONITOR_MAIN_WORDING_STRING_SYNC, "");
        }
        if (!x8.K0(str2) && !str2.equals(Build.FINGERPRINT)) {
            g0.INSTANCE.idkeyStat(633L, 5L, 1L, false);
            return false;
        }
        if (x8.K0(str) || zBooleanValue || jLongValue2 < 0) {
            return false;
        }
        if (zBooleanValue2 && !((Boolean) n8.b().q().m(y2.USERINFO_MONITOR_IS_TRIGGERED_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue()) {
            return false;
        }
        if (jLongValue == -1) {
            m2.j("MicroMsg.ChattingMonitoredBannerStorage", "hy: should always show", null);
            return true;
        }
        if (jLongValue2 + jLongValue > jI1) {
            m2.j("MicroMsg.ChattingMonitoredBannerStorage", "hy: still in show time. show banner", null);
            return true;
        }
        m2.j("MicroMsg.ChattingMonitoredBannerStorage", "hy: expired.", null);
        return false;
    }

    public void e(int i16, Map map) {
        if (map == null) {
            return;
        }
        if (r4.H("banner-SvrIdMMKVName").getInt("SvrIdKey", 0) == i16) {
            m2.e("MicroMsg.ChattingMonitoredBannerStorage", "error! svrId=" + i16, null);
        } else {
            r4.H("banner-SvrIdMMKVName").putInt("SvrIdKey", i16);
            g0.INSTANCE.idkeyStat(633L, 3L, 1L, false);
            map.toString();
            a(".sysmsg.banner.monitorbanner_n.", map);
            a(".sysmsg.banner.monitorbanner_o.", map);
        }
    }
}
