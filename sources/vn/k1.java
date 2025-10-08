package vn;

import com.tencent.mm.plugin.appbrand.app.la;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public abstract class k1 {
    public static void a(int i16) {
        b1 b1Var = n1.f384854f;
        if (b1Var != null) {
            ((la) b1Var).getClass();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1132L, i16, 1L, false);
        }
    }

    public static void b(int i16, j1 j1Var) {
        if (j1Var == null) {
            j1Var = new j1();
        }
        String str = j1Var.f384845f;
        String str2 = String.format(Locale.US, "%d,%d,%d,%d,%d,%b,%s,%s,%s,%s", Integer.valueOf(i16), Integer.valueOf(((ConcurrentHashMap) n1.f384850b).size()), Integer.valueOf(((ConcurrentHashMap) n1.f384851c).size()), Integer.valueOf(((ConcurrentHashMap) n1.f384852d).size()), Integer.valueOf(((ConcurrentHashMap) n1.f384853e).size()), Boolean.valueOf(j1Var.f384841b), j1Var.f384843d, j1Var.f384844e, str != null ? str.replace(",", ";") : "", j1Var.f384842c);
        Map map = n1.f384850b;
        m2.j("MicroMsg.MediaCodecProxyUtils", "reportKVImpl xSwitch:[%s], reportKey:[%d], kv:[%s]", Boolean.FALSE, Integer.valueOf(i16), str2);
    }

    public static void c(int i16, String str) {
        Locale locale = Locale.US;
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(((ConcurrentHashMap) n1.f384850b).size());
        Integer numValueOf3 = Integer.valueOf(((ConcurrentHashMap) n1.f384851c).size());
        Integer numValueOf4 = Integer.valueOf(((ConcurrentHashMap) n1.f384852d).size());
        Integer numValueOf5 = Integer.valueOf(((ConcurrentHashMap) n1.f384853e).size());
        Boolean bool = Boolean.FALSE;
        String str2 = String.format(locale, "%d,%d,%d,%d,%d,%b,%s,%s,%s,%s", numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, bool, "", "", "", str);
        Map map = n1.f384850b;
        m2.j("MicroMsg.MediaCodecProxyUtils", "reportKVImpl xSwitch:[%s], reportKey:[%d], kv:[%s]", bool, Integer.valueOf(i16), str2);
    }
}
