package vn;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public final class s1 {
    public s1(kotlin.jvm.internal.i iVar) {
    }

    public final int a() {
        int i16 = 0;
        while (true) {
            try {
                if (!new File("/sys/devices/system/cpu/cpu" + i16).exists()) {
                    break;
                }
                i16++;
            } catch (Throwable th6) {
                m2.n("MicroMsg.SoCFeatures", th6, "Failure on getCPUCoreCount.", new Object[0]);
                return 1;
            }
        }
        if (i16 > 0) {
            return i16;
        }
        return 1;
    }

    public final Map b() {
        Map[] mapArr = t1.f384913b;
        Map map = mapArr[0];
        if (map != null) {
            kotlin.jvm.internal.o.d(map);
            return map;
        }
        synchronized (mapArr) {
            Map map2 = mapArr[0];
            if (map2 != null) {
                kotlin.jvm.internal.o.d(map2);
                return map2;
            }
            Map mapC = t1.f384912a.c();
            mapArr[0] = mapC;
            return mapC == null ? ph5.q0.f327432d : mapC;
        }
    }

    public final Map c() {
        try {
            qh5.m mVar = new qh5.m(64);
            Reader inputStreamReader = new InputStreamReader(new FileInputStream(new File("/proc/cpuinfo")), wk5.c.f393260a);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                for (String str : ai5.v.b(bufferedReader)) {
                    s1 s1Var = t1.f384912a;
                    Pattern regex = (Pattern) ((oh5.n) t1.f384914c).getValue();
                    kotlin.jvm.internal.o.g(str, "<this>");
                    kotlin.jvm.internal.o.g(regex, "regex");
                    wk5.n0.Y(2);
                    String[] strArrSplit = regex.split(str, 2);
                    kotlin.jvm.internal.o.f(strArrSplit, "split(...)");
                    String[] strArr = (String[]) ph5.v.f(strArrSplit).toArray(new String[0]);
                    if (strArr.length >= 2) {
                        String string = wk5.n0.q0(strArr[0]).toString();
                        String string2 = wk5.n0.q0(strArr[1]).toString();
                        if (!mVar.containsKey(string)) {
                            mVar.put(string, string2);
                        }
                    }
                }
                ai5.b.a(bufferedReader, null);
                if (!mVar.containsKey("Hardware")) {
                    String strA = w1.a("ro.soc.manufacturer");
                    String strA2 = w1.a("ro.soc.model");
                    m2.j("MicroMsg.SoCFeatures", "result: " + strA + ", socModel: " + strA2, null);
                    if (strA2 != null && wk5.i0.n(strA2, "kirin", true)) {
                        String strA3 = w1.a("ro.hardware");
                        kotlin.jvm.internal.o.f(strA3, "get(...)");
                        m2.j("MicroMsg.SoCFeatures", "cpuhardware: " + strA2 + ", cpuhardwareT: " + strA3, null);
                        if (strA3.length() > strA2.length()) {
                            strA2 = strA3;
                        }
                    }
                    if (strA != null) {
                        strA2 = strA + ' ' + strA2;
                    }
                    if (strA2 != null) {
                        mVar.put("Hardware", strA2);
                    }
                }
                return ph5.b1.b(mVar);
            } finally {
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.SoCFeatures", th6, "Fail to parse /proc/cpuinfo", new Object[0]);
            return null;
        }
    }
}
