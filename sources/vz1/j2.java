package vz1;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import java.util.Vector;

/* loaded from: classes13.dex */
public abstract class j2 {

    /* renamed from: a, reason: collision with root package name */
    public static List f387353a = null;

    /* renamed from: b, reason: collision with root package name */
    public static String f387354b = "";

    /* renamed from: c, reason: collision with root package name */
    public static String f387355c = "";

    /* renamed from: d, reason: collision with root package name */
    public static long f387356d;

    public static void a(String str) {
        b(str, "");
    }

    public static void b(String str, String str2) {
        if (!x8.K0(f387354b)) {
            c(f387354b, f387355c);
        }
        f387354b = str;
        f387355c = str2;
        f387356d = System.currentTimeMillis();
    }

    public static void c(String str, String str2) {
        if (x8.K0(str) || !str.equals(f387354b)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = f387356d;
        int i16 = (int) (jCurrentTimeMillis - j16);
        f387356d = j16 / 1000;
        if (x8.K0(str2)) {
            str2 = "-1";
        }
        long j17 = f387356d;
        if (f387353a != null) {
            i2 i2Var = new i2(null);
            i2Var.f387346a = str;
            i2Var.f387347b = j17;
            i2Var.f387348c = i16;
            if (x8.K0(str2)) {
                i2Var.f387349d = "-1";
            } else {
                i2Var.f387349d = str2;
            }
            List list = f387353a;
            if (list != null) {
                ((Vector) list).add(i2Var);
            }
        }
        f387354b = "";
        f387355c = "";
        f387356d = 0L;
    }
}
