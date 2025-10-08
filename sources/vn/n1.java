package vn;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public abstract class n1 {

    /* renamed from: a */
    public static volatile long f384849a;

    /* renamed from: b */
    public static final Map f384850b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final Map f384851c = new ConcurrentHashMap();

    /* renamed from: d */
    public static final Map f384852d = new ConcurrentHashMap();

    /* renamed from: e */
    public static final Map f384853e = new ConcurrentHashMap();

    /* renamed from: f */
    public static b1 f384854f;

    public static void a() {
        Map map = f384850b;
        int size = ((ConcurrentHashMap) map).size();
        Map map2 = f384851c;
        int size2 = size + ((ConcurrentHashMap) map2).size();
        Map map3 = f384852d;
        int size3 = size2 + ((ConcurrentHashMap) map3).size();
        Map map4 = f384853e;
        m2.j("MicroMsg.MediaCodecProxyUtils", "codecCountCheck allsize:[%d], audioEncodeMap:[%d], audioDecodeMap:[%d], videoEncodeMap:[%d], videoDecodeMap:[%d]", Integer.valueOf(size3 + ((ConcurrentHashMap) map4).size()), Integer.valueOf(((ConcurrentHashMap) map).size()), Integer.valueOf(((ConcurrentHashMap) map2).size()), Integer.valueOf(((ConcurrentHashMap) map3).size()), Integer.valueOf(((ConcurrentHashMap) map4).size()));
        b(map2, 12);
        b(map, 13);
        b(map4, 14);
        b(map3, 15);
    }

    public static void b(Map map, int i16) {
        if (map.size() >= 8) {
            m2.j("MicroMsg.MediaCodecProxyUtils", "codecLeakCheckImpl type:[%d], map.size:[%d], process:[%s]", Integer.valueOf(i16), Integer.valueOf(map.size()), com.tencent.mm.app.z.f51272c);
            if (f384849a + 30000 >= System.currentTimeMillis() && f384849a != 0) {
                System.currentTimeMillis();
                return;
            }
            f384849a = System.currentTimeMillis();
            StringBuilder sb6 = new StringBuilder();
            StringBuilder sb7 = new StringBuilder();
            Set setKeySet = map.keySet();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                j1 j1Var = (j1) map.get((Integer) it.next());
                if (j1Var != null) {
                    String str = j1Var.f384845f;
                    String strReplace = str != null ? str.replace(",", ";") : "";
                    sb6.append(j1Var.f384841b);
                    sb6.append(";");
                    sb6.append(j1Var.f384843d);
                    sb6.append(";");
                    sb6.append(j1Var.f384844e);
                    sb6.append(";");
                    sb6.append(com.tencent.mm.app.z.f51272c);
                    sb6.append(";");
                    sb6.append(strReplace);
                    sb6.append(";");
                    sb6.append(j1Var.f384842c);
                    sb6.append("|");
                    long j16 = jCurrentTimeMillis - j1Var.f384840a;
                    if (j16 > 600000) {
                        m2.j("MicroMsg.MediaCodecProxyUtils", "codecCountCheckImpl diffTime:[%s] ", Long.valueOf(j16));
                        sb7.append(j16);
                        sb7.append(";");
                        sb7.append(j1Var.f384841b);
                        sb7.append(";");
                        sb7.append(j1Var.f384843d);
                        sb7.append(";");
                        sb7.append(j1Var.f384844e);
                        sb7.append(";");
                        sb7.append(com.tencent.mm.app.z.f51272c);
                        sb7.append(";");
                        sb7.append(strReplace);
                        sb7.append(";");
                        sb7.append(j1Var.f384842c);
                        sb7.append("|");
                    }
                }
            }
            if (i16 == 12) {
                k1.a(12);
                if (!TextUtils.isEmpty(sb7.toString())) {
                    k1.a(192);
                    if (a3.q()) {
                        k1.c(192, sb6.toString());
                    }
                }
                if (a3.q()) {
                    k1.a(180);
                    k1.c(180, sb6.toString());
                    return;
                } else if (com.tencent.mm.app.z.f51272c.contains(":appbrand")) {
                    k1.a(184);
                    return;
                } else {
                    k1.a(188);
                    return;
                }
            }
            if (i16 == 13) {
                k1.a(13);
                if (!TextUtils.isEmpty(sb7.toString())) {
                    k1.a(193);
                    if (a3.q()) {
                        k1.c(193, sb6.toString());
                    }
                }
                if (a3.q()) {
                    k1.a(181);
                    k1.c(181, sb6.toString());
                    return;
                } else if (com.tencent.mm.app.z.f51272c.contains(":appbrand")) {
                    k1.a(185);
                    return;
                } else {
                    k1.a(189);
                    return;
                }
            }
            if (i16 == 14) {
                k1.a(14);
                if (!TextUtils.isEmpty(sb7.toString())) {
                    k1.a(194);
                    if (a3.q()) {
                        k1.c(194, sb6.toString());
                    }
                }
                if (a3.q()) {
                    k1.a(182);
                    k1.c(182, sb6.toString());
                    return;
                } else if (com.tencent.mm.app.z.f51272c.contains(":appbrand")) {
                    k1.a(186);
                    return;
                } else {
                    k1.a(190);
                    return;
                }
            }
            if (i16 == 15) {
                k1.a(15);
                if (!TextUtils.isEmpty(sb7.toString())) {
                    k1.a(195);
                    if (a3.q()) {
                        k1.c(195, sb6.toString());
                    }
                }
                if (a3.q()) {
                    k1.a(183);
                    k1.c(183, sb6.toString());
                } else if (com.tencent.mm.app.z.f51272c.contains(":appbrand")) {
                    k1.a(187);
                } else {
                    k1.a(191);
                }
            }
        }
    }

    public static void c(boolean z16, String str, j1 j1Var) {
        m2.j("MicroMsg.MediaCodecProxyUtils", "isEncode:[%b], mimeType:[%s]", Boolean.valueOf(z16), str);
        if (str.contains("video/")) {
            if (z16) {
                k1.a(6);
                k1.b(6, j1Var);
                return;
            } else {
                k1.a(5);
                k1.b(5, j1Var);
                return;
            }
        }
        if (str.contains("audio/")) {
            if (z16) {
                k1.a(4);
                k1.b(4, j1Var);
            } else {
                k1.a(3);
                k1.b(3, j1Var);
            }
        }
    }

    public static j1 d(int i16, String str) {
        int codecCount = MediaCodecList.getCodecCount();
        for (int i17 = 0; i17 < codecCount; i17++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i17);
            if (TextUtils.equals(codecInfoAt.getName(), str)) {
                String[] supportedTypes = codecInfoAt.getSupportedTypes();
                if (supportedTypes.length > 0) {
                    m2.j("MicroMsg.MediaCodecProxyUtils", "insertMapWithCodecName success, codecName:[%s], mime:[%s]", str, supportedTypes[0]);
                    return e(i16, codecInfoAt.isEncoder(), supportedTypes[0]);
                }
            }
        }
        m2.e("MicroMsg.MediaCodecProxyUtils", "insertMapWithCodecName fail, codecName:[%s]", str);
        j1 j1Var = new j1();
        j1Var.f384844e = str;
        k1.a(21);
        k1.b(21, j1Var);
        return new j1();
    }

    public static j1 e(int i16, boolean z16, String str) {
        j1 j1Var = new j1();
        j1Var.f384843d = str;
        j1Var.f384841b = z16;
        m2.j("MicroMsg.MediaCodecProxyUtils", "insertMapWithMimeType, isEncode:[%b],mimeType:[%s]", Boolean.valueOf(z16), str);
        if (str.contains("video/")) {
            if (z16) {
                ((ConcurrentHashMap) f384852d).put(Integer.valueOf(i16), j1Var);
            } else {
                ((ConcurrentHashMap) f384853e).put(Integer.valueOf(i16), j1Var);
            }
        } else if (!str.contains("audio/")) {
            k1.a(20);
            k1.b(20, j1Var);
        } else if (z16) {
            ((ConcurrentHashMap) f384850b).put(Integer.valueOf(i16), j1Var);
        } else {
            ((ConcurrentHashMap) f384851c).put(Integer.valueOf(i16), j1Var);
        }
        return j1Var;
    }

    public static boolean f(String str, j1 j1Var) {
        int codecCount = MediaCodecList.getCodecCount();
        for (int i16 = 0; i16 < codecCount; i16++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i16);
            for (String str2 : codecInfoAt.getSupportedTypes()) {
                if (TextUtils.equals(str2, str)) {
                    j1Var.f384844e = codecInfoAt.getName();
                    return true;
                }
            }
        }
        m2.e("MicroMsg.MediaCodecProxyUtils", "mimeTypeSupportCheck error, type unsupport:[%s]", str);
        k1.a(23);
        k1.b(23, j1Var);
        return false;
    }

    public static boolean g(int i16) {
        if (((ConcurrentHashMap) f384850b).remove(Integer.valueOf(i16)) != null) {
            return true;
        }
        if (((ConcurrentHashMap) f384851c).remove(Integer.valueOf(i16)) != null) {
            return true;
        }
        if (((ConcurrentHashMap) f384852d).remove(Integer.valueOf(i16)) != null) {
            return true;
        }
        if (((ConcurrentHashMap) f384853e).remove(Integer.valueOf(i16)) != null) {
            return true;
        }
        m2.e("MicroMsg.MediaCodecProxyUtils", "removeMap fail", null);
        k1.a(22);
        k1.b(22, new j1());
        return false;
    }
}
