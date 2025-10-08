package qy1;

import android.os.SystemClock;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import java.util.HashMap;
import java.util.Locale;
import rj.j;
import rj.l;
import v55.c1;

/* loaded from: classes8.dex */
public class d {

    /* renamed from: c */
    public static PBool f340912c;

    /* renamed from: d */
    public static d f340913d;

    /* renamed from: e */
    public static final j f340914e = new l(50);

    /* renamed from: a */
    public final j f340915a = new l(50);

    /* renamed from: b */
    public String f340916b = null;

    public static d g() {
        if (f340913d == null) {
            f340913d = new d();
        }
        return f340913d;
    }

    public static boolean n() {
        if (f340912c == null) {
            PBool pBool = new PBool();
            f340912c = pBool;
            pBool.value = true;
            r4 r4VarH = r4.H("WxExptConfig");
            if (r4VarH != null) {
                f340912c.value = r4VarH.getBoolean("clicfg_expt_use_flag_logic", true);
            }
        }
        return f340912c.value;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String a(java.lang.String r14, java.lang.String r15, boolean r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qy1.d.a(java.lang.String, java.lang.String, boolean, boolean):java.lang.String");
    }

    public boolean b(String str, PInt pInt, PInt pInt2) {
        c cVarE;
        if (pInt == null || pInt2 == null) {
            return false;
        }
        r4 r4VarH = h();
        int i16 = r4VarH != null ? r4VarH.getInt(str, -1) : -1;
        if (i16 <= 0 || (cVarE = e(i16)) == null) {
            return false;
        }
        pInt.value = cVarE.field_exptId;
        pInt2.value = cVarE.field_groupId;
        return true;
    }

    public int c(ur4.d dVar) {
        String str = z.f182616a;
        c1 c1Var = c1.f378898a;
        return c1Var.m(dVar) == 0 ? i(dVar.j(), c1Var.g(dVar), true, false) : c1Var.g(dVar);
    }

    public int d(ur4.d dVar, boolean z16, boolean z17) {
        String str = z.f182616a;
        c1 c1Var = c1.f378898a;
        return c1Var.m(dVar) == 0 ? i(dVar.j(), c1Var.g(dVar), z16, z17) : c1Var.g(dVar);
    }

    public final c e(int i16) {
        r4 r4VarH;
        if (i16 <= 0 || (r4VarH = h()) == null) {
            return null;
        }
        String string = r4VarH.getString(i16 + "", "");
        if (x8.K0(string)) {
            return null;
        }
        Object obj = this.f340915a;
        c cVar = (c) ((u2) obj).get(Integer.valueOf(i16));
        if (cVar != null) {
            if (x8.D0(string, cVar.field_exptContent)) {
                return cVar;
            }
            ((u2) obj).remove(Integer.valueOf(i16));
        }
        c cVar2 = new c();
        if (!cVar2.y0(string)) {
            return null;
        }
        ((u2) obj).put(Integer.valueOf(i16), cVar2);
        return cVar2;
    }

    public String f(ur4.d dVar) {
        String str = z.f182616a;
        c1 c1Var = c1.f378898a;
        return c1Var.m(dVar) == 0 ? j(dVar.j(), c1Var.k(dVar), true, false) : c1Var.k(dVar);
    }

    public r4 h() {
        int iM = m();
        if (iM == 0) {
            return null;
        }
        String str = iM + "_WxExptmmkv";
        if (!x8.D0(this.f340916b, str)) {
            m2.j("MicroMsg.ExptManager", "%s get mmkv change uin old[%s] new[%s]", hashCode() + "", this.f340916b, str);
            this.f340916b = str;
        }
        return r4.H(this.f340916b);
    }

    public int i(String str, int i16, boolean z16, boolean z17) {
        String strJ = j(str, "", z16, z17);
        return x8.K0(strJ) ? i16 : x8.O(strJ, i16);
    }

    public String j(String str, String str2, boolean z16, boolean z17) {
        String str3;
        c cVarE;
        HashMap mapB;
        if (n()) {
            return a(str, str2, z16, z17);
        }
        PString pString = new PString();
        if (b.f().b(str, str2, pString) > 0) {
            return pString.value;
        }
        boolean z18 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        r4 r4VarH = h();
        int i16 = r4VarH != null ? r4VarH.getInt(str, -1) : -1;
        boolean z19 = false;
        if (i16 <= 0 || (cVarE = e(i16)) == null || !cVarE.G0() || (mapB = cVarE.B()) == null || mapB.isEmpty()) {
            str3 = str2;
        } else {
            str3 = (String) mapB.get(str);
            if (cVarE.n0() && z16) {
                String str4 = String.format("%d,%d,%d,%d,%d,%s,%s,%d", Integer.valueOf(cVarE.field_exptId), Integer.valueOf(cVarE.field_groupId), Integer.valueOf(cVarE.field_exptSeq), Long.valueOf(cVarE.field_startTime), Long.valueOf(cVarE.field_endTime), str, str3, Long.valueOf(cVarE.field_bucketSrc));
                int iHashCode = str4.hashCode();
                u2 u2Var = (u2) f340914e;
                Long l16 = (Long) u2Var.get(Integer.valueOf(iHashCode));
                if (System.currentTimeMillis() - (l16 != null ? l16.longValue() : 0L) >= 300000) {
                    if (ql3.f.INSTANCE.h(15452, str4)) {
                        u2Var.put(Integer.valueOf(iHashCode), Long.valueOf(System.currentTimeMillis()));
                    }
                    z19 = true;
                }
            }
        }
        if (str3 == null) {
            str3 = str2;
        }
        if (z17) {
            m2.j("MicroMsg.ExptManager", "result[%s] key[%s] def[%s] cost[%d] hadReport[%b %b]", str3, str.length() > 25 ? String.format(Locale.ENGLISH, "%d~%s@%x", Integer.valueOf(str.length()), str.substring(str.length() - 10), Integer.valueOf(str.hashCode())) : str, str2, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Boolean.valueOf(z19), Boolean.valueOf(z16));
        }
        return str3;
    }

    public boolean k(String str, boolean z16) {
        return l(str, z16, true, true);
    }

    public boolean l(String str, boolean z16, boolean z17, boolean z18) {
        String strJ = j(str, "", z17, z18);
        return x8.K0(strJ) ? z16 : x8.O(strJ, z16 ? 1 : 0) != 0;
    }

    public int m() {
        r4 r4VarH = r4.H("WxExptConfig");
        int i16 = r4VarH != null ? r4VarH.getInt("expt_uin", 0) : 0;
        return i16 != 0 ? i16 : Integer.valueOf(a3.f181960a.getSharedPreferences("system_config_prefs", 4).getInt("default_uin", 0)).intValue();
    }
}
