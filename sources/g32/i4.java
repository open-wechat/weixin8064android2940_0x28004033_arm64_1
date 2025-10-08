package g32;

import android.content.Context;
import android.util.Base64;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.a7;
import dz0.pa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.j9;
import wq4.al2;
import wq4.ax0;
import wq4.bx0;
import wq4.cd2;
import wq4.g10;
import wq4.is0;
import wq4.qo0;
import wq4.rq0;
import wq4.ws3;
import wq4.yf2;

/* loaded from: classes2.dex */
public final class i4 {

    /* renamed from: a */
    public static final i4 f235504a = new i4();

    /* renamed from: b */
    public static final List f235505b = ph5.c0.i(3688, 3901, 8432, 9935, 3763, 11842, 8083);

    /* renamed from: c */
    public static final oh5.g f235506c = oh5.h.a(h4.f235480d);

    /* renamed from: d */
    public static String f235507d = "";

    /* renamed from: e */
    public static String f235508e = "";

    /* renamed from: f */
    public static long f235509f;

    /* renamed from: g */
    public static long f235510g;

    public static String l(i4 i4Var, String udfKv, String kvJsonStr, boolean z16, int i16, Object obj) throws JSONException {
        String string;
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        i4Var.getClass();
        kotlin.jvm.internal.o.g(udfKv, "udfKv");
        kotlin.jvm.internal.o.g(kvJsonStr, "kvJsonStr");
        if (x8.K0(kvJsonStr)) {
            if (!wk5.i0.w(udfKv, "{", false)) {
                return udfKv;
            }
            byte[] bytes = udfKv.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            String strEncodeToString = Base64.encodeToString(bytes, 2);
            kotlin.jvm.internal.o.d(strEncodeToString);
            return strEncodeToString;
        }
        if (wk5.i0.w(udfKv, "{", false)) {
            string = i4Var.k(new JSONObject(udfKv), kvJsonStr, z16);
        } else {
            try {
                if (!x8.K0(udfKv)) {
                    byte[] bArrDecode = Base64.decode(udfKv, 2);
                    kotlin.jvm.internal.o.f(bArrDecode, "decode(...)");
                    string = i4Var.k(new JSONObject(new String(bArrDecode, wk5.c.f393260a)), kvJsonStr, z16);
                } else if (z16) {
                    byte[] bytes2 = kvJsonStr.getBytes(wk5.c.f393260a);
                    kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
                    string = Base64.encodeToString(bytes2, 2);
                } else {
                    string = new JSONObject(kvJsonStr).toString();
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("Finder.BaseRequestFactory", e16, "fillClientReportInfo", new Object[0]);
                string = "";
            }
            kotlin.jvm.internal.o.d(string);
        }
        return string;
    }

    public final rq0 a(int i16) {
        rq0 rq0Var = new rq0();
        j42.o.a(rq0Var);
        e(rq0Var);
        rq0Var.set(0, Integer.valueOf(rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_USER_VERSION_INT_SYNC, 0)));
        rq0Var.set(6, Integer.valueOf(r()));
        rq0Var.set(5, Long.valueOf(kc.c()));
        rq0Var.set(9, new qo0());
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((o32.g) ((oh5.n) a20.f119217s8).getValue()).p()).booleanValue()) {
            c(rq0Var, i16);
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (((Number) ((o32.g) ((oh5.n) a20.X8).getValue()).p()).intValue() == 1) {
            rq0Var.set(11, Long.valueOf(rq0Var.getLong(11) | 2));
        }
        rq0Var.set(10, q(i16));
        LinkedList linkedList = ((fk2.f3) ((j9) bv4.n0.c(j9.class))).f230317h;
        if (linkedList != null && (!linkedList.isEmpty())) {
            yf2 yf2Var = new yf2();
            yf2Var.set(1, linkedList);
            rq0Var.set(12, yf2Var);
        }
        return rq0Var;
    }

    public final rq0 b(int i16, al2 al2Var) {
        rq0 rq0Var = new rq0();
        j42.o.a(rq0Var);
        e(rq0Var);
        rq0Var.set(0, Integer.valueOf(rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_USER_VERSION_INT_SYNC, 0)));
        rq0Var.set(6, Integer.valueOf(r()));
        rq0Var.set(4, new g10());
        rq0Var.set(10, q(i16));
        if (al2Var != null) {
            rq0Var.set(1, Integer.valueOf(al2Var.getInteger(5)));
            g10 g10Var = (g10) rq0Var.getCustom(4);
            if (g10Var != null) {
                g10Var.set(0, al2Var.getString(1));
            }
            g10 g10Var2 = (g10) rq0Var.getCustom(4);
            if (g10Var2 != null) {
                g10Var2.set(1, al2Var.getString(2));
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("sessionId", al2Var.getString(0));
                if (!x8.K0(al2Var.getString(11))) {
                    jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, al2Var.getString(11));
                }
                if (!x8.K0(al2Var.getString(12))) {
                    jSONObject.put("enterSourceInfo", al2Var.getString(12));
                }
                if (!x8.K0(al2Var.getString(16))) {
                    jSONObject.put("jumpId", al2Var.getString(16));
                }
            } catch (Exception unused) {
            }
            g10 g10Var3 = (g10) rq0Var.getCustom(4);
            if (g10Var3 != null) {
                g10Var3.set(2, jSONObject.toString());
            }
        }
        rq0Var.set(5, Long.valueOf(kc.c()));
        rq0Var.set(9, new qo0());
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((o32.g) ((oh5.n) a20.f119217s8).getValue()).p()).booleanValue()) {
            c(rq0Var, i16);
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (((Number) ((o32.g) ((oh5.n) a20.X8).getValue()).p()).intValue() == 1) {
            rq0Var.set(11, Long.valueOf(rq0Var.getLong(11) | 2));
        }
        LinkedList linkedList = ((fk2.f3) ((j9) bv4.n0.c(j9.class))).f230317h;
        if (linkedList != null && (!linkedList.isEmpty())) {
            yf2 yf2Var = new yf2();
            yf2Var.set(1, linkedList);
            rq0Var.set(12, yf2Var);
        }
        return rq0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(wq4.rq0 r12, int r13) {
        /*
            r11 = this;
            java.util.List r0 = g32.i4.f235505b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r13)
            boolean r0 = r0.contains(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "[needAdDeviceInfo] cmdId:"
            r1.<init>(r2)
            r1.append(r13)
            java.lang.String r2 = " res:"
            r1.append(r2)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "Finder.BaseRequestFactory"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r3)
            if (r0 != 0) goto L3f
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "[fillAdBaseRequest] cmdId:"
            r12.<init>(r0)
            r12.append(r13)
            java.lang.String r13 = ", no need return"
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r12, r3)
            return
        L3f:
            r13 = 9
            com.tencent.mm.protobuf.f r0 = r12.getCustom(r13)
            wq4.qo0 r0 = (wq4.qo0) r0
            if (r0 != 0) goto L51
            wq4.qo0 r0 = new wq4.qo0
            r0.<init>()
            r12.set(r13, r0)
        L51:
            com.tencent.mm.protobuf.f r12 = r12.getCustom(r13)     // Catch: java.lang.Throwable -> Lcf
            wq4.qo0 r12 = (wq4.qo0) r12     // Catch: java.lang.Throwable -> Lcf
            if (r12 == 0) goto Le1
            g32.i4 r0 = g32.i4.f235504a     // Catch: java.lang.Throwable -> Lcf
            java.lang.String r1 = r0.o()     // Catch: java.lang.Throwable -> Lcf
            r4 = 0
            r12.set(r4, r1)     // Catch: java.lang.Throwable -> Lcf
            java.lang.String r1 = r0.s()     // Catch: java.lang.Throwable -> Lcf
            r5 = 1
            r12.set(r5, r1)     // Catch: java.lang.Throwable -> Lcf
            int r1 = r0.n()     // Catch: java.lang.Throwable -> Lcf
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> Lcf
            r6 = 2
            r12.set(r6, r1)     // Catch: java.lang.Throwable -> Lcf
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Throwable -> Lcf
            int r1 = com.tencent.mm.sdk.platformtools.w4.g(r1)     // Catch: java.lang.Throwable -> Lcf
            r7 = 5
            r8 = 3
            if (r1 != 0) goto L82
            goto La6
        L82:
            int r9 = r1 / 100
            int r1 = r1 % 100
            r10 = 460(0x1cc, float:6.45E-43)
            if (r9 != r10) goto La6
            if (r1 == 0) goto La5
            if (r1 == r5) goto La3
            if (r1 == r6) goto La5
            if (r1 == r8) goto La1
            if (r1 == r7) goto La1
            r9 = 6
            if (r1 == r9) goto La3
            r9 = 7
            if (r1 == r9) goto La5
            if (r1 == r13) goto La3
            r13 = 11
            if (r1 == r13) goto La1
            goto La6
        La1:
            r4 = r8
            goto La6
        La3:
            r4 = r6
            goto La6
        La5:
            r4 = r5
        La6:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> Lcf
            r12.set(r8, r13)     // Catch: java.lang.Throwable -> Lcf
            java.lang.String r13 = r0.t()     // Catch: java.lang.Throwable -> Lcf
            r12.set(r7, r13)     // Catch: java.lang.Throwable -> Lcf
            java.lang.Integer r13 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> Lcf
            r0 = 4
            r12.set(r0, r13)     // Catch: java.lang.Throwable -> Lcf
            boolean r13 = com.tencent.mm.sdk.platformtools.a0.c()     // Catch: java.lang.Throwable -> Lcf
            if (r13 == 0) goto Le1
            int r13 = r12.getInteger(r0)     // Catch: java.lang.Throwable -> Lcf
            r13 = r13 | r6
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch: java.lang.Throwable -> Lcf
            r12.set(r0, r13)     // Catch: java.lang.Throwable -> Lcf
            goto Le1
        Lcf:
            r12 = move-exception
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "fillAdBaseRequest failed, "
            r13.<init>(r0)
            r13.append(r12)
            java.lang.String r12 = r13.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r2, r12, r3)
        Le1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g32.i4.c(wq4.rq0, int):void");
    }

    public final void d(rq0 rq0Var, oh5.l pair, al2 al2Var, String str) {
        LinkedList list;
        String string;
        LinkedList list2;
        LinkedList list3;
        String string2;
        kotlin.jvm.internal.o.g(pair, "pair");
        pa paVar = (pa) bv4.n0.c(pa.class);
        Object obj = pair.f319908e;
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = pair.f319907d;
        fk2.s5 s5VarCa = ((dz0.d2) paVar).Ca(jLongValue, ((Number) obj2).intValue());
        if (s5VarCa != null) {
            cd2 cd2Var = s5VarCa.f230623a;
            if (al2Var != null && (string2 = al2Var.getString(17)) != null) {
                i4 i4Var = f235504a;
                String string3 = cd2Var.getString(5);
                cd2Var.set(5, i4Var.f(string3 != null ? string3 : "", string2, false));
            }
            if (rq0Var != null && (list3 = rq0Var.getList(7)) != null) {
                list3.add(cd2Var);
            }
            StringBuilder sb6 = new StringBuilder("fillFinderObjectBaseInfo: commentscene=");
            sb6.append(((Number) obj2).intValue());
            sb6.append(" feedId = ");
            sb6.append(ah0.v.t(cd2Var.getLong(0)));
            sb6.append(", exposeCnt = ");
            sb6.append(cd2Var.getInteger(4));
            sb6.append(", exposeTime = ");
            sb6.append(cd2Var.getLong(3));
            sb6.append(", receiveTime = ");
            sb6.append(cd2Var.getLong(2));
            sb6.append(", client_udf_kv = ");
            sb6.append(cd2Var.getString(5));
            sb6.append("commonExtraInfo = ");
            sb6.append(al2Var != null ? al2Var.getString(17) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.BaseRequestFactory", sb6.toString(), null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("Finder.BaseRequestFactory", "[fillFinderObjectBaseInfo] feed=" + ah0.v.t(((Number) obj).longValue()) + " commentScene=" + ((Number) obj2).intValue() + '}', null);
        if (al2Var == null || (string = al2Var.getString(17)) == null) {
            if (rq0Var == null || (list = rq0Var.getList(7)) == null) {
                return;
            }
            cd2 cd2Var2 = new cd2();
            cd2Var2.set(0, Long.valueOf(((Number) obj).longValue()));
            list.add(cd2Var2);
            return;
        }
        cd2 cd2Var3 = new cd2();
        cd2Var3.set(1, null);
        cd2Var3.set(0, Long.valueOf(((Number) obj).longValue()));
        if (str == null) {
            str = "";
        }
        cd2Var3.set(5, f(str, string, false));
        if (rq0Var != null && (list2 = rq0Var.getList(7)) != null) {
            list2.add(cd2Var3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.BaseRequestFactory", "fillFinderObjectBaseInfoInNoSessionBuffer:commonExtraInfo = " + al2Var.getString(17), null);
    }

    public final void e(rq0 rq0Var) {
        if (rq0Var != null) {
            rq0Var.set(8, Integer.valueOf(rq0Var.getInteger(8) | 1));
            if (((a7) ((m00.k0) bv4.n0.c(m00.k0.class))).f217060d) {
                rq0Var.set(8, Integer.valueOf(rq0Var.getInteger(8) | 2));
            }
        }
    }

    public final String f(String udfKv, String commonReportInfo, boolean z16) {
        String string;
        String strEncodeToString;
        String string2;
        kotlin.jvm.internal.o.g(udfKv, "udfKv");
        kotlin.jvm.internal.o.g(commonReportInfo, "commonReportInfo");
        if (x8.K0(commonReportInfo)) {
            if (!wk5.i0.w(udfKv, "{", false)) {
                return udfKv;
            }
            byte[] bytes = udfKv.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            String strEncodeToString2 = Base64.encodeToString(bytes, 2);
            kotlin.jvm.internal.o.d(strEncodeToString2);
            return strEncodeToString2;
        }
        if (wk5.i0.w(udfKv, "{", false)) {
            return g(new JSONObject(udfKv), commonReportInfo, z16);
        }
        try {
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.BaseRequestFactory", e16, "fillClientReportInfo", new Object[0]);
        }
        if (!x8.K0(udfKv)) {
            byte[] bArrDecode = Base64.decode(udfKv, 2);
            kotlin.jvm.internal.o.f(bArrDecode, "decode(...)");
            return g(new JSONObject(new String(bArrDecode, wk5.c.f393260a)), commonReportInfo, z16);
        }
        if (z16) {
            JSONObject jSONObjectOptJSONObject = new JSONObject(commonReportInfo).optJSONObject("clientReportInfo");
            if (jSONObjectOptJSONObject == null || (string2 = jSONObjectOptJSONObject.toString()) == null) {
                strEncodeToString = null;
            } else {
                byte[] bytes2 = string2.getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
                strEncodeToString = Base64.encodeToString(bytes2, 2);
            }
            if (strEncodeToString != null) {
                return strEncodeToString;
            }
        } else {
            JSONObject jSONObjectOptJSONObject2 = new JSONObject(commonReportInfo).optJSONObject("clientReportInfo");
            if (jSONObjectOptJSONObject2 != null && (string = jSONObjectOptJSONObject2.toString()) != null) {
                return string;
            }
        }
        return "";
    }

    public final String g(JSONObject jSONObject, String str, boolean z16) throws JSONException {
        String string;
        Iterator<String> itKeys;
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("clientReportInfo");
            if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectOptJSONObject.get(next));
                }
            }
            if (z16) {
                String string2 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                byte[] bytes = string2.getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                string = Base64.encodeToString(bytes, 2);
            } else {
                string = jSONObject.toString();
            }
            kotlin.jvm.internal.o.d(string);
            return string;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.BaseRequestFactory", e16, "fillClientReportJson", new Object[0]);
            return "";
        }
    }

    public final void h(rq0 rq0Var, List list, al2 al2Var) {
        kotlin.jvm.internal.o.g(list, "list");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f235504a.d(rq0Var, (oh5.l) it.next(), al2Var, "");
        }
    }

    public final void i(rq0 rq0Var, long j16, String sessionBuffer) {
        LinkedList list;
        kotlin.jvm.internal.o.g(sessionBuffer, "sessionBuffer");
        if (rq0Var == null || (list = rq0Var.getList(7)) == null) {
            return;
        }
        cd2 cd2Var = new cd2();
        cd2Var.set(1, sessionBuffer);
        cd2Var.set(0, Long.valueOf(j16));
        list.add(cd2Var);
    }

    public final void j(rq0 rq0Var, ws3 ws3Var) {
        if (ws3Var == null || rq0Var == null) {
            return;
        }
        rq0Var.set(13, ws3Var);
    }

    public final String k(JSONObject jSONObject, String str, boolean z16) throws JSONException {
        String string;
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObject2.get(next));
            }
            if (z16) {
                String string2 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                byte[] bytes = string2.getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                string = Base64.encodeToString(bytes, 2);
            } else {
                string = jSONObject.toString();
            }
            kotlin.jvm.internal.o.d(string);
            return string;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.BaseRequestFactory", e16, "fillClientReportJson", new Object[0]);
            return "";
        }
    }

    public final is0 m() {
        ((dz0.d2) ((pa) bv4.n0.c(pa.class))).getClass();
        return xm2.i4.f424949a.d();
    }

    public final int n() {
        int iD;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if (!nt4.d.f314665h) {
            iD = com.tencent.mm.sdk.platformtools.w4.d(context);
        } else if (nt4.d.f314662e == -100) {
            iD = com.tencent.mm.sdk.platformtools.w4.d(context);
            nt4.d.f314662e = iD;
        } else {
            ((rd5.t0) rd5.t0.f344539d).h(new nt4.c(context), "SystemServiceCallingCache-UpdateNetWorkCache");
            com.tencent.mm.sdk.platformtools.m2.j("NetWorkCache", "getIOSNetTypeFromCache, iosNetworkType = " + nt4.d.f314662e, null);
            iD = nt4.d.f314662e;
        }
        if (iD == 1) {
            return 1;
        }
        if (iD == 2) {
            return 2;
        }
        if (iD == 3) {
            return 3;
        }
        if (iD != 4) {
            return iD != 5 ? 0 : 7;
        }
        return 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String o() {
        /*
            r6 = this;
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = g32.i4.f235509f
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L37
            java.lang.String r2 = g32.i4.f235507d
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r2 != 0) goto L37
            long r2 = g32.i4.f235509f
            long r2 = r0 - r2
            long r2 = java.lang.Math.abs(r2)
            com.tencent.mm.plugin.finder.storage.a20 r4 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            oh5.g r4 = com.tencent.mm.plugin.finder.storage.a20.E8
            oh5.n r4 = (oh5.n) r4
            java.lang.Object r4 = r4.getValue()
            o32.g r4 = (o32.g) r4
            java.lang.Object r4 = r4.p()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            long r4 = (long) r4
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L49
        L37:
            g32.i4.f235509f = r0
            java.lang.Class<r90.q3> r0 = r90.q3.class
            bv4.m r0 = bv4.n0.c(r0)
            r90.q3 r0 = (r90.q3) r0
            q90.g r0 = (q90.g) r0
            java.lang.String r0 = r0.aa()
            g32.i4.f235507d = r0
        L49:
            java.lang.String r0 = g32.i4.f235507d
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g32.i4.o():java.lang.String");
    }

    public final boolean p() {
        return ((Boolean) ((oh5.n) f235506c).getValue()).booleanValue();
    }

    public final com.tencent.mm.protobuf.g q(int i16) {
        LinkedList<com.tencent.mm.protobuf.g> list = k12.b.f285577e.u1().d().getList(25);
        kotlin.jvm.internal.o.f(list, "getExpt_buffers(...)");
        for (com.tencent.mm.protobuf.g gVar : list) {
            if (gVar != null && gVar.f181696a.length > 0) {
                bx0 bx0Var = new bx0();
                bx0Var.parseFrom(gVar.g());
                if (bx0Var.getInteger(1) == i16) {
                    StringBuilder sb6 = new StringBuilder("[getExptBuffer] cmdId=");
                    sb6.append(i16);
                    sb6.append(" found ");
                    LinkedList<ax0> list2 = bx0Var.getList(0);
                    kotlin.jvm.internal.o.f(list2, "getContainer(...)");
                    ArrayList arrayList = new ArrayList(ph5.d0.q(list2, 10));
                    for (ax0 ax0Var : list2) {
                        arrayList.add(ax0Var.getString(1) + " => " + ax0Var.getString(0));
                    }
                    sb6.append(arrayList);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.BaseRequestFactory", sb6.toString(), null);
                    return gVar;
                }
            }
        }
        return null;
    }

    public final int r() {
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_VISITOR_ASSISTANT_INT_SYNC, 0);
        int iR2 = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_VISITOR_HARDCODE_ROLE_INT_SYNC, 0);
        if (iR2 != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.BaseRequestFactory", "cgi, get svrHardCodeRole, " + iR2, null);
            return iR2;
        }
        if (iR == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.BaseRequestFactory", "cgi, get isAssistant, 1", null);
            return iR;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.BaseRequestFactory", "cgi, get isAssistant, " + iR, null);
        ((dz0.d2) ((pa) bv4.n0.c(pa.class))).getClass();
        return k12.b.f285577e.u1().getInteger(4);
    }

    public final String s() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (f235510g == 0 || x8.K0(f235508e) || Math.abs(jCurrentTimeMillis - f235510g) > ((Number) ((o32.g) ((oh5.n) a20.F8).getValue()).p()).intValue()) {
            f235510g = jCurrentTimeMillis;
            ((q90.g) ((r90.q3) bv4.n0.c(r90.q3.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("getSysUserAgent", "com.tencent.mm.feature.sns.AdDeviceInfoService");
            String strE = xq3.b.e();
            SnsMethodCalculate.markEndTimeMs("getSysUserAgent", "com.tencent.mm.feature.sns.AdDeviceInfoService");
            kotlin.jvm.internal.o.f(strE, "getSysUserAgent(...)");
            f235508e = strE;
        }
        return f235508e;
    }

    public final String t() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.BaseRequestFactory", "it is going to get vangogh version", null);
        ((rq3.t) ((cw3.c0) bv4.n0.c(cw3.c0.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("getVangoghVersion", "com.tencent.mm.plugin.sns.ad.SnsAdService");
        String strF = qs3.j.f();
        SnsMethodCalculate.markEndTimeMs("getVangoghVersion", "com.tencent.mm.plugin.sns.ad.SnsAdService");
        kotlin.jvm.internal.o.f(strF, "getVangoghVersion(...)");
        return strF;
    }
}
