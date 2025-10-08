package r51;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public abstract class c3 {

    /* renamed from: a, reason: collision with root package name */
    public static double f342092a = -85.0d;

    /* renamed from: b, reason: collision with root package name */
    public static double f342093b = -1000.0d;

    /* renamed from: c, reason: collision with root package name */
    public static double f342094c = -85.0d;

    /* renamed from: d, reason: collision with root package name */
    public static double f342095d = -1000.0d;

    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static double a(double r6, double r8) {
        /*
            r51.c3.f342094c = r6
            r51.c3.f342095d = r8
            double r0 = r51.c3.f342092a
            r2 = -4587690276662804480(0xc055400000000000, double:-85.0)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L2e
            double r2 = r51.c3.f342093b
            r4 = -4571364728013586432(0xc08f400000000000, double:-1000.0)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 != 0) goto L1b
            goto L2e
        L1b:
            double r8 = r8 - r2
            double r6 = r6 - r0
            double r6 = java.lang.Math.atan2(r8, r6)
            r8 = 4640537203540230144(0x4066800000000000, double:180.0)
            double r6 = r6 * r8
            r8 = 4614256655080292474(0x400921fafc8b007a, double:3.141592)
            double r6 = r6 / r8
            goto L30
        L2e:
            r6 = 0
        L30:
            double r8 = r51.c3.f342094c
            r51.c3.f342092a = r8
            double r8 = r51.c3.f342095d
            r51.c3.f342093b = r8
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: r51.c3.a(double, double):double");
    }

    public static String b(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        int iC = c(jSONObject);
        if (iC == -1) {
            return "invalid_map_id";
        }
        return lVar.getComponentId() + "&" + iC;
    }

    public static int c(JSONObject jSONObject) {
        try {
            return jSONObject.optInt("mapId");
        } catch (Exception unused) {
            return -1;
        }
    }

    public static int d(Map map, String str, int i16) {
        Integer numValueOf;
        Object obj = map.get(str);
        if (obj instanceof Integer) {
            numValueOf = (Integer) obj;
        } else if (obj instanceof Number) {
            numValueOf = Integer.valueOf(((Number) obj).intValue());
        } else if (obj instanceof String) {
            try {
                numValueOf = Integer.valueOf((int) Double.parseDouble((String) obj));
            } catch (NumberFormatException unused) {
            }
        } else {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i16;
    }

    public static String e(Map map, String str, String str2) {
        Object obj = map.get(str);
        String strValueOf = obj instanceof String ? (String) obj : obj != null ? String.valueOf(obj) : null;
        return strValueOf != null ? strValueOf : str2;
    }

    public static double f(double d16, double d17, double d18, double d19) {
        double d26 = (d16 * 3.141592653589793d) / 180.0d;
        double d27 = (d18 * 3.141592653589793d) / 180.0d;
        return Math.round(((Math.asin(Math.sqrt(Math.pow(Math.sin((d26 - d27) / 2.0d), 2.0d) + ((Math.cos(d26) * Math.cos(d27)) * Math.pow(Math.sin((((d17 - d19) * 3.141592653589793d) / 180.0d) / 2.0d), 2.0d)))) * 2.0d) * 6378137.0d) * 10000.0d) / 10000;
    }
}
