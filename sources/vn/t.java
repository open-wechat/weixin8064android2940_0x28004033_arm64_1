package vn;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class t {

    /* renamed from: a */
    public static Map f384911a;

    public static HashMap a() throws Throwable {
        BufferedReader bufferedReader;
        IOException e16;
        HashMap map = new HashMap();
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/cpuinfo"), rv.f32703b));
            while (true) {
                try {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        String[] strArrSplit = line.split(":", 2);
                        if (strArrSplit != null && strArrSplit.length >= 2) {
                            String strTrim = strArrSplit[0].trim();
                            String strTrim2 = strArrSplit[1].trim();
                            if (map.get(strTrim) == null) {
                                map.put(strTrim, strTrim2);
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedReader2 = bufferedReader;
                        x8.v1(bufferedReader2);
                        throw th;
                    }
                } catch (IOException e17) {
                    e16 = e17;
                    m2.n("CpuFeatures", e16, "getCpu() failed.", new Object[0]);
                    x8.v1(bufferedReader);
                    return map;
                }
            }
        } catch (IOException e18) {
            bufferedReader = null;
            e16 = e18;
        } catch (Throwable th7) {
            th = th7;
            x8.v1(bufferedReader2);
            throw th;
        }
        x8.v1(bufferedReader);
        return map;
    }

    public static String b() {
        if (f384911a == null) {
            f384911a = a();
        }
        return h(f384911a, "Hardware");
    }

    public static Map c() {
        if (f384911a == null) {
            f384911a = a();
        }
        return f384911a;
    }

    public static int d() {
        try {
            return new File("/sys/devices/system/cpu/").listFiles(new s()).length;
        } catch (Exception unused) {
            return 1;
        }
    }

    public static boolean e() {
        if (f384911a == null) {
            f384911a = a();
        }
        Map map = f384911a;
        if (map == null) {
            return false;
        }
        String strH = h(map, "Features");
        if (strH == null || !strH.contains("neon")) {
            return strH != null && strH.contains("asimd");
        }
        return true;
    }

    public static boolean f() {
        String strSubstring;
        int i16;
        if (f384911a == null) {
            f384911a = a();
        }
        Map map = f384911a;
        if (map != null && (strSubstring = (String) ((HashMap) map).get("CPU architecture")) != null) {
            try {
                if (strSubstring.length() > 0) {
                    try {
                        if (strSubstring.length() > 0) {
                            while (true) {
                                char cCharAt = strSubstring.charAt(0);
                                if (cCharAt >= '0' && cCharAt <= '9') {
                                    break;
                                }
                                if (strSubstring.length() == 1) {
                                    strSubstring = null;
                                    break;
                                }
                                strSubstring = strSubstring.substring(1);
                            }
                        }
                    } catch (Exception e16) {
                        m2.n("CpuFeatures", e16, "", new Object[0]);
                    }
                    int i17 = 0;
                    while (true) {
                        i16 = i17 + 1;
                        try {
                            char cCharAt2 = strSubstring.charAt(i17);
                            if (!(cCharAt2 >= '0' && cCharAt2 <= '9') || strSubstring.length() <= i16) {
                                break;
                            }
                            i17 = i16;
                        } catch (Exception e17) {
                            m2.n("CpuFeatures", e17, "", new Object[0]);
                        }
                    }
                    int i18 = i16 - 1;
                    if (strSubstring.length() > i18 + 1 && i18 > 0) {
                        strSubstring = strSubstring.substring(0, i18);
                    }
                    if (x8.O(strSubstring, 0) >= 6) {
                        return true;
                    }
                }
            } catch (Exception e18) {
                m2.n("CpuFeatures", e18, "", new Object[0]);
            }
        }
        return false;
    }

    public static boolean g() {
        try {
            return e();
        } catch (IncompatibleClassChangeError e16) {
            m2.n("MicroMsg.Crash", e16, "May cause dvmFindCatchBlock crash!", new Object[0]);
            throw ((IncompatibleClassChangeError) new IncompatibleClassChangeError("May cause dvmFindCatchBlock crash!").initCause(e16));
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String h(Map map, String str) {
        return (String) map.get(str);
    }
}
