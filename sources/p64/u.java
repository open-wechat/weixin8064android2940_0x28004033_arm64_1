package p64;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import java.util.HashMap;
import java.util.Map;
import nt0.kc;

/* loaded from: classes10.dex */
public final class u {

    /* renamed from: a */
    public final String f325446a;

    /* renamed from: b */
    public final long f325447b;

    /* renamed from: c */
    public final long f325448c;

    /* renamed from: d */
    public final String f325449d;

    /* renamed from: e */
    public final int f325450e;

    /* renamed from: f */
    public final String f325451f;

    /* renamed from: g */
    public final Map f325452g;

    /* renamed from: h */
    public final w f325453h;

    public u(String prefix, Map xmlMap) {
        kotlin.jvm.internal.o.g(prefix, "prefix");
        kotlin.jvm.internal.o.g(xmlMap, "xmlMap");
        String str = (String) xmlMap.get(prefix.concat(".$iconId"));
        boolean z16 = x8.f182599a;
        String strZ1 = x8.z1(str == null ? "" : str, "");
        kotlin.jvm.internal.o.f(strZ1, "safeFormatString(...)");
        this.f325446a = strZ1;
        this.f325447b = x8.E1((String) xmlMap.get(prefix.concat(".effectTime")));
        this.f325448c = x8.E1((String) xmlMap.get(prefix.concat(".expireTime")));
        String str2 = (String) xmlMap.get(prefix.concat(".useOriginalImage"));
        String strZ12 = x8.z1(str2 == null ? "" : str2, "");
        kotlin.jvm.internal.o.f(strZ12, "safeFormatString(...)");
        this.f325449d = strZ12;
        String str3 = (String) xmlMap.get(prefix.concat(".residentAfterPublish"));
        this.f325450e = x8.D1(str3 == null ? "" : str3, 0);
        String str4 = (String) xmlMap.get(prefix.concat(".residentCategoryId"));
        String strZ13 = x8.z1(str4 == null ? "" : str4, "");
        kotlin.jvm.internal.o.f(strZ13, "safeFormatString(...)");
        this.f325451f = strZ13;
        HashMap map = new HashMap();
        this.f325452g = map;
        HashMap map2 = new HashMap();
        this.f325453h = new w(prefix.concat(".styleArray"), xmlMap);
        y yVar = y.f325504a;
        yVar.a0(map, xmlMap, prefix.concat(".description"));
        yVar.a0(map2, xmlMap, prefix.concat(".sameFriendsTip"));
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String a() {
        /*
            r5 = this;
            java.lang.String r0 = r5.f325446a
            java.lang.String r1 = "userdefine"
            boolean r0 = kotlin.jvm.internal.o.b(r0, r1)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L2c
            rg0.b0 r0 = rg0.j1.u()
            com.tencent.mm.storage.r2 r0 = r0.d()
            com.tencent.mm.storage.y2 r3 = com.tencent.mm.storage.y2.USERINFO_TEXT_STATUS_CUSTOM_STATUS_NAME_STRING
            java.lang.String r4 = ""
            java.lang.String r0 = r0.v(r3, r4)
            if (r0 == 0) goto L28
            int r3 = r0.length()
            if (r3 != 0) goto L26
            goto L28
        L26:
            r3 = r2
            goto L29
        L28:
            r3 = r1
        L29:
            if (r3 != 0) goto L2c
            return r0
        L2c:
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.k2.f(r0)
            java.util.Map r3 = r5.f325452g
            r4 = r3
            java.util.HashMap r4 = (java.util.HashMap) r4
            java.lang.Object r0 = r4.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L4b
            int r4 = r0.length()
            if (r4 <= 0) goto L47
            r4 = r1
            goto L48
        L47:
            r4 = r2
        L48:
            if (r4 != r1) goto L4b
            goto L4c
        L4b:
            r1 = r2
        L4c:
            if (r1 == 0) goto L4f
            goto L59
        L4f:
            java.lang.String r0 = "en"
            java.util.HashMap r3 = (java.util.HashMap) r3
            java.lang.Object r0 = r3.get(r0)
            java.lang.String r0 = (java.lang.String) r0
        L59:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p64.u.a():java.lang.String");
    }

    public final boolean b() {
        long j16 = this.f325447b;
        long j17 = j16 < 0 ? 0L : j16;
        long j18 = this.f325448c;
        if (j18 <= 0 || j18 <= j16) {
            j18 = Database.DictDefaultMatchValue;
        }
        long jE = kc.e();
        return j17 <= jE && jE <= j18;
    }
}
