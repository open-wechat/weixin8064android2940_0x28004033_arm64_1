package ql3;

import android.os.Process;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.sdk.platformtools.d9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import rj.j;
import rj.l;

/* loaded from: classes8.dex */
public abstract class a {

    /* renamed from: b */
    public static final j f338022b = new l(50);

    /* renamed from: c */
    public static int f338023c = 1;

    /* renamed from: a */
    public final ConcurrentHashMap f338024a = new ConcurrentHashMap();

    public static List c(String str, int i16) {
        ArrayList arrayList = new ArrayList();
        try {
            int iCeil = (int) Math.ceil(str.length() / i16);
            int i17 = 0;
            while (i17 < iCeil) {
                int i18 = i17 * i16;
                i17++;
                arrayList.add(str.substring(i18, Math.min(i17 * i16, str.length())));
            }
            return arrayList;
        } catch (Exception e16) {
            m2.n("MicroMsg.AbsReportStruct", e16, "check to report list error [%s]", e16.toString());
            return null;
        }
    }

    public static int e() {
        int iMyPid = Process.myPid();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(iMyPid);
        sb6.append("_");
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        sb6.append("_");
        int i16 = f338023c;
        f338023c = i16 + 1;
        sb6.append(i16);
        return Math.abs(sb6.toString().hashCode());
    }

    public boolean a(String str) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.AbsReportStruct", "error report [%d] msg[%s %s]", Integer.valueOf(g()), "", "check rpt value is null.");
            return false;
        }
        if (str.length() < 7168) {
            return true;
        }
        m2.s("MicroMsg.AbsReportStruct", "error report [%d] msg[%s %s]", Integer.valueOf(g()), "", "check rpt value more than 7k.");
        return false;
    }

    public String b(String str, String str2, boolean z16) {
        if (x8.K0(str2) || !str2.contains(",")) {
            return str2;
        }
        String str3 = d9.f182035a;
        if (!(!ga5.a.f236988a.a()) && z16) {
            String str4 = z.f182616a;
        }
        m2.s("MicroMsg.AbsReportStruct", "error report [%d] msg[%s %s]", Integer.valueOf(g()), str, "value contain comma, please confirm your logic. value :".concat(str2));
        return str2.replace(',', ' ');
    }

    public final boolean d() {
        int iG = g();
        String strM = m();
        boolean zH = false;
        if (iG > 0 && !x8.K0(strM)) {
            int iHashCode = (iG + "," + strM).hashCode();
            u2 u2Var = (u2) f338022b;
            Long l16 = (Long) u2Var.get(Integer.valueOf(iHashCode));
            if (System.currentTimeMillis() - (l16 != null ? l16.longValue() : 0L) >= 300000) {
                int iG2 = g();
                g();
                n();
                String strM2 = m();
                if (iG2 > 0 && !x8.K0(strM2)) {
                    zH = f.INSTANCE.h(g(), strM2);
                }
                if (zH) {
                    u2Var.put(Integer.valueOf(iHashCode), Long.valueOf(System.currentTimeMillis()));
                }
            }
        }
        return zH;
    }

    public Object f(String str) {
        return this.f338024a.get(str.toLowerCase(Locale.getDefault()));
    }

    public abstract int g();

    public long h(String str) {
        return x8.U(str, 0L);
    }

    public long i() {
        boolean z16 = x8.f182599a;
        return System.currentTimeMillis();
    }

    public void j(String str, Object obj) {
        String lowerCase = str.toLowerCase(Locale.getDefault());
        ConcurrentHashMap concurrentHashMap = this.f338024a;
        if (obj != null) {
            concurrentHashMap.put(lowerCase, obj);
        } else {
            concurrentHashMap.remove(lowerCase);
        }
    }

    public final boolean k() {
        int iG = g();
        g();
        n();
        String strM = m();
        if (iG <= 0 || x8.K0(strM)) {
            return false;
        }
        f.INSTANCE.kvStat(g(), strM);
        return true;
    }

    public final boolean l() {
        int iG = g();
        g();
        n();
        String strM = m();
        if (iG <= 0 || x8.K0(strM)) {
            return false;
        }
        f.INSTANCE.p(g(), strM, false, false, true);
        return true;
    }

    public abstract String m();

    public abstract String n();

    public final void o() {
        m2.j("MicroMsg.AbsReportStruct", "[report%s] %s", Integer.valueOf(g()), n().replace(APLogFileUtil.SEPARATOR_LINE, " "));
    }
}
