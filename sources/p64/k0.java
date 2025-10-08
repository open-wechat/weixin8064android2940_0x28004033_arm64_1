package p64;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import nt0.f2;
import nt0.g9;
import nt0.kc;
import r53.i3;

/* loaded from: classes7.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final k0 f325366a = new k0();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f325367b;

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f325368c;

    /* renamed from: d, reason: collision with root package name */
    public static final HashSet f325369d;

    static {
        a3.f181960a.getResources().getDimensionPixelSize(R.dimen.f36491ca);
        f325367b = oh5.h.a(j0.f325354d);
        f325368c = oh5.h.a(i0.f325346d);
        HashSet hashSet = new HashSet();
        hashSet.add("weixin");
        hashSet.addAll(nt0.b2.g());
        hashSet.addAll(nt0.b2.f());
        f325369d = hashSet;
    }

    public static final void a(k0 k0Var) {
        Object[] objArr;
        oh5.f0 f0Var;
        Object[] objArr2;
        k0Var.getClass();
        long jC = kc.c();
        oh5.g gVar = f325367b;
        Object value = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        long j16 = 0;
        long jP = ((r4) value).p("KEY_TEXT_STATUS_DND_LAST_DELETE_TIME", 0L);
        if (jC - jP >= 259200000) {
            Object[] objArr3 = null;
            m2.j("MicroMsg.TextStatus.TextStatusDNDUtils", "checkDeleteRecord: currentTime:" + jC + " lastDeleteTime:" + jP, null);
            long jC2 = kc.c();
            String[] strArrB = k0Var.d().b();
            if (strArrB != null) {
                int length = strArrB.length;
                int i16 = 0;
                while (i16 < length) {
                    String str = strArrB[i16];
                    k0 k0Var2 = f325366a;
                    long jP2 = k0Var2.d().p(str, j16);
                    if (jC2 - jP2 >= 259200000) {
                        k0Var2.d().remove(str);
                        objArr2 = null;
                        m2.j("MicroMsg.TextStatus.TextStatusDNDUtils", "deleteRecord: key:" + str + " saveTime:" + jP2, null);
                    } else {
                        objArr2 = null;
                    }
                    i16++;
                    objArr3 = objArr2;
                    j16 = 0;
                }
                objArr = objArr3;
                f0Var = oh5.f0.f319900a;
            } else {
                objArr = null;
                f0Var = null;
            }
            if (f0Var == null) {
                m2.j("MicroMsg.TextStatus.TextStatusDNDUtils", "deleteRecord: keys is empty ", objArr);
            }
            Object value2 = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            ((r4) value2).y("KEY_TEXT_STATUS_DND_LAST_DELETE_TIME", jC);
        }
    }

    public static final void b(k0 k0Var, s53.d0 d0Var) {
        List listQ0;
        Iterable iterableI0;
        String string;
        k0Var.getClass();
        m2.j("MicroMsg.TextStatus.TextStatusDNDUtils", "handleMsgNotifyForTextStatusDoNotDisturbMode() called with: notifyInfo = [" + d0Var + ']', null);
        if (d0Var != null && kotlin.jvm.internal.o.b(d0Var.f351945b, "insert")) {
            ArrayList arrayList = d0Var.f351946c;
            if (x8.L0(arrayList)) {
                return;
            }
            String str = d0Var.f351944a;
            kotlin.jvm.internal.o.d(arrayList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                i8 i8Var = (i8) it.next();
                k0 k0Var2 = f325366a;
                if (i8Var != null && !x8.K0(str) && i8Var.getType() != 10000 && i8Var.getType() != 50) {
                    String strG0 = i8Var.G0();
                    String strY0 = i8Var.Y0();
                    boolean zB = strG0 == null ? false : kotlin.jvm.internal.o.b(strG0, tf1.a.a());
                    f64.o oVar = f64.o.f226133a;
                    if (!zB) {
                        String strA = tf1.a.a();
                        kotlin.jvm.internal.o.f(strA, "username(...)");
                        r44.f0 f0Var = r44.f0.f341985a;
                        b64.f fVarM = f0Var.M(strA);
                        if (kotlin.jvm.internal.o.b(fVarM != null ? fVarM.field_IconID : null, "1065")) {
                            String strC = k0Var2.c(tf1.a.a());
                            if (!d3.E4(str)) {
                                if (!ph5.n0.M(f325369d, str)) {
                                    f2 f2Var = f2.f314214a;
                                    if (!d3.p4(f2Var.a()) && !nt0.b2.S(f2Var.a()) && !d3.K3(f2Var.a()) && !nt0.b2.E(f2Var.a())) {
                                        if (!(str != null && wk5.i0.w(str, "gh_", false))) {
                                            if (str != null && wk5.n0.y(str, "@", false)) {
                                                z = true;
                                            }
                                            if (!z) {
                                                b64.f fVarE = f0Var.E();
                                                k0Var2.f(fVarE != null ? fVarE.field_StatusID : null, str, str, strC);
                                                b64.f fVarM2 = f0Var.M(strY0);
                                                oVar.k(1, 1, str, strY0, fVarM2 != null ? fVarM2.field_StatusID : null, 0);
                                            }
                                        }
                                    }
                                }
                                m2.s("MicroMsg.TextStatus.TextStatusDNDUtils", "handleDNDTips: blockFromUserName talker:" + str, null);
                            } else if (i8Var.u2() || i8Var.v2(tf1.a.a())) {
                                int iT = g9.t(i8Var.j());
                                if (iT != -1) {
                                    String strJ = i8Var.j();
                                    if (strJ != null) {
                                        String strSubstring = strJ.substring(0, iT);
                                        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                                        int length = strSubstring.length() - 1;
                                        int i16 = 0;
                                        boolean z16 = false;
                                        while (i16 <= length) {
                                            boolean z17 = kotlin.jvm.internal.o.i(strSubstring.charAt(!z16 ? i16 : length), 32) <= 0;
                                            if (z16) {
                                                if (!z17) {
                                                    break;
                                                } else {
                                                    length--;
                                                }
                                            } else if (z17) {
                                                i16++;
                                            } else {
                                                z16 = true;
                                            }
                                        }
                                        string = strSubstring.subSequence(i16, length + 1).toString();
                                    } else {
                                        string = null;
                                    }
                                    if (string == null || string.length() == 0) {
                                        m2.s("MicroMsg.TextStatus.TextStatusDNDUtils", "handleDNDTips: user isNullOrEmpty ." + string, null);
                                    } else {
                                        d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(string, true);
                                        if (d3VarN == null || !d3VarN.u2()) {
                                            m2.s("MicroMsg.TextStatus.TextStatusDNDUtils", "isNeedToBeHandled: is not contact ,do not show tips . contact:" + d3VarN, null);
                                        } else {
                                            r44.f0 f0Var2 = r44.f0.f341985a;
                                            b64.f fVarE2 = f0Var2.E();
                                            k0Var2.f(fVarE2 != null ? fVarE2.field_StatusID : null, str, string, strC);
                                            b64.f fVarM3 = f0Var2.M(strY0);
                                            oVar.k(1, 2, str, strY0, fVarM3 != null ? fVarM3.field_StatusID : null, 2);
                                        }
                                    }
                                } else {
                                    m2.s("MicroMsg.TextStatus.TextStatusDNDUtils", "handleDNDTips: parseGroupChatMsg fail", null);
                                }
                            }
                        }
                    } else if (d3.E4(str)) {
                        String str2 = i8Var.G;
                        if (!x8.K0(str2)) {
                            kotlin.jvm.internal.o.d(str2);
                            if (wk5.n0.y(str2, "notify@all", false)) {
                                ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
                                List listM = nt0.s1.m(str);
                                if (listM != null) {
                                    k0Var2.e(listM, str);
                                }
                            } else {
                                Map mapC = da.c(str2, "msgsource", null);
                                String str3 = mapC != null ? (String) mapC.get(".msgsource.atuserlist") : null;
                                if (str3 != null) {
                                    List listE = new wk5.t(",").e(str3, 0);
                                    if (listE.isEmpty()) {
                                        iterableI0 = ph5.p0.f327427d;
                                        listQ0 = ph5.n0.Q0(iterableI0);
                                    } else {
                                        ListIterator listIterator = listE.listIterator(listE.size());
                                        while (listIterator.hasPrevious()) {
                                            if (!(((String) listIterator.previous()).length() == 0)) {
                                                iterableI0 = ph5.n0.I0(listE, listIterator.nextIndex() + 1);
                                                break;
                                            }
                                        }
                                        iterableI0 = ph5.p0.f327427d;
                                        listQ0 = ph5.n0.Q0(iterableI0);
                                    }
                                } else {
                                    listQ0 = null;
                                }
                                k0Var2.e(listQ0, str);
                            }
                        }
                    } else {
                        if (!(strY0 != null ? kotlin.jvm.internal.o.b(strY0, tf1.a.a()) : false)) {
                            kotlin.jvm.internal.o.d(strY0);
                            r44.f0 f0Var3 = r44.f0.f341985a;
                            b64.f fVarM4 = f0Var3.M(strY0);
                            if (kotlin.jvm.internal.o.b(fVarM4 != null ? fVarM4.field_IconID : null, "1065")) {
                                String strC2 = k0Var2.c(strY0);
                                b64.f fVarM5 = f0Var3.M(strY0);
                                k0Var2.f(fVarM5 != null ? fVarM5.field_StatusID : null, str, str, strC2);
                                b64.f fVarM6 = f0Var3.M(strY0);
                                oVar.k(1, 1, str, strY0, fVarM6 != null ? fVarM6.field_StatusID : null, 0);
                            }
                        }
                    }
                }
            }
        }
    }

    public final String c(String str) {
        if (str != null) {
            b64.f fVarM = r44.f0.f341985a.M(str);
            if (kotlin.jvm.internal.o.b(fVarM != null ? fVarM.field_IconID : null, "1065")) {
                String str2 = "<textstatus_iconId=\"1065\"/>" + i.a().n(str);
                if (kotlin.jvm.internal.o.b(str, tf1.a.a())) {
                    return a3.f181960a.getString(R.string.jwf, str2);
                }
                ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                return a3.f181960a.getString(R.string.jwl, nt0.x1.c(str), str2);
            }
        }
        return null;
    }

    public final r4 d() {
        Object value = ((oh5.n) f325368c).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (r4) value;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(java.util.List r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p64.k0.e(java.util.List, java.lang.String):void");
    }

    public final void f(String str, String str2, String str3, String str4) {
        m2.j("MicroMsg.TextStatus.TextStatusDNDUtils", "handleInsertTips() called with: textStatusId = " + str + ", talker = " + str2 + ",fromUserName:" + str3 + " content = " + str4 + " switch:true", null);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str2);
        sb6.append('_');
        sb6.append(str);
        sb6.append('_');
        sb6.append(str3);
        String string = sb6.toString();
        if (d().f(string)) {
            return;
        }
        d().putLong(string, kc.c());
        g(str2, str4);
    }

    public final void g(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        i8 i8Var = new i8();
        i8Var.p1(2);
        i8Var.G1(str);
        i8Var.C1(4);
        i8Var.i1(2097152);
        i8Var.g1(str2);
        i8Var.h1(g9.m(str, kc.c() / 1000));
        i8Var.setType(10000);
        g9.x(i8Var);
    }
}
