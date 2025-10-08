package gb0;

import com.tencent.mm.repairer.config.msgsend.RepairerConfigMsgOriginCleanExpireUseServerTime;
import com.tencent.mm.repairer.config.msgsend.RepairerConfigMsgOriginReserveMaxDays;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import nt0.kc;

@cv4.b
/* loaded from: classes7.dex */
public final class c extends bv4.w implements dp4.m {

    /* renamed from: d */
    public static final int f237006d;

    /* renamed from: e */
    public static final boolean f237007e;

    static {
        int iC = qy1.d.g().c(new RepairerConfigMsgOriginReserveMaxDays());
        m2.j("MicroMsg.C2CVideoPathFeatureService", "c2cOriginVideoExpireDays: " + iC, null);
        if (iC <= 0) {
            iC = 14;
        }
        f237006d = iC;
        f237007e = kotlin.jvm.internal.o.b(v55.c1.f378898a.c(new RepairerConfigMsgOriginCleanExpireUseServerTime()), 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String Ba(v55.w r8, java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gb0.c.Ba(v55.w, java.lang.String):java.lang.String");
    }

    public final String Ca(String str) {
        if (x8.K0(str)) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(rg0.j1.u().e() + "video/");
        sb6.append(str);
        String string = sb6.toString();
        if (w6.k(string)) {
            return string;
        }
        String str2 = string + ".mp4";
        if (w6.k(str2)) {
            return str2;
        }
        Iterator it = q7.c().iterator();
        while (it.hasNext()) {
            String str3 = vj0.b.D() + ((String) it.next()) + "/video/" + str + ".mp4";
            if (w6.k(str3)) {
                w6.x(str3, str2);
                com.tencent.mm.vfs.c1.f(2);
                m2.s("MicroMsg.C2CVideoPathFeatureService", "success restore file, from " + str3 + " to " + str2, null);
            }
        }
        return str2;
    }

    public boolean Fa() {
        return sn0.g0.U0.i();
    }

    public final void aa(i8 i8Var, String str) {
        lx.b bVarIa = ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ia(str, i8Var.getType(), null, null);
        m2.j("MicroMsg.C2CVideoPathFeatureService", "videoCheckDup:%s ret:%s hitCache:%s copyResult:%s replaceResult:%s", str, Integer.valueOf(bVarIa.f301238a), Boolean.valueOf(bVarIa.f301239b), Boolean.valueOf(bVarIa.f301240c), Long.valueOf(bVarIa.f301241d));
    }

    public String da(i8 msgInfo, boolean z16) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        return fa(msgInfo.V0(), msgInfo.getMsgId(), msgInfo.getCreateTime(), msgInfo.I0(), null, z16);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String fa(java.lang.String r13, long r14, long r16, java.lang.String r18, java.lang.String r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 203
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gb0.c.fa(java.lang.String, long, long, java.lang.String, java.lang.String, boolean):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x0038, code lost:
    
        if (com.tencent.mm.sdk.platformtools.x8.K0(r3 != null ? r3.f9773d : null) != false) goto L129;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public oh5.l ga(com.tencent.mm.storage.i8 r11) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gb0.c.ga(com.tencent.mm.storage.i8):oh5.l");
    }

    public final String ma(v55.p pVar, String str, boolean z16) throws NoSuchAlgorithmException {
        boolean zK0 = x8.K0(pVar.f378950a);
        long j16 = pVar.f378952c;
        long j17 = pVar.f378951b;
        if (zK0 || (j17 <= 0 && j16 == 0)) {
            if (pVar.f378955f == v55.m.f378936f) {
                m2.e("MicroMsg.C2CVideoPathFeatureService", "getC2CVideoPath, error for msgInfo, id:" + j17 + ", svrId: " + j16 + " talker:" + pVar.f378950a, null);
            }
            return str == null ? "" : str;
        }
        boolean z17 = true;
        if (!Fa()) {
            if (z16) {
                return str == null || str.length() == 0 ? v55.q.c(pVar, null, true, 1, null) : str;
            }
            String strF = v55.q.f(pVar, null, null, false, 7, null);
            z7 z7VarA = z7.a(strF);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                return strF;
            }
            if (str != null && str.length() != 0) {
                z17 = false;
            }
            return !z17 ? str : v55.q.c(pVar, null, false, 3, null);
        }
        if (z16 && v55.t.f378974a.b(pVar) != 0) {
            return str == null ? "" : str;
        }
        if (z16) {
            return v55.q.c(pVar, null, true, 1, null);
        }
        String strF2 = v55.q.f(pVar, null, null, false, 7, null);
        z7 z7VarA2 = z7.a(strF2);
        String str3 = z7VarA2.f199965f;
        if (str3 != null) {
            String strK2 = e8.k(str3, false, false);
            if (!str3.equals(strK2)) {
                z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
            }
        }
        z2 z2VarO2 = a3.f199467a.o(z7VarA2, null);
        if (!z2VarO2.a() ? false : z2VarO2.f199952a.B(z2VarO2.f199953b)) {
            return strF2;
        }
        if (str != null) {
            z7 z7VarA3 = z7.a(str);
            String str4 = z7VarA3.f199965f;
            if (str4 != null) {
                String strK3 = e8.k(str4, false, false);
                if (!str4.equals(strK3)) {
                    z7VarA3 = new z7(z7VarA3.f199963d, z7VarA3.f199964e, strK3, z7VarA3.f199966g, z7VarA3.f199967h);
                }
            }
            z2 z2VarO3 = a3.f199467a.o(z7VarA3, null);
            if (!z2VarO3.a() ? false : z2VarO3.f199952a.B(z2VarO3.f199953b)) {
                return str;
            }
        }
        return v55.q.c(pVar, null, false, 3, null);
    }

    public int sa(long j16) {
        int i16 = f237006d;
        if (i16 < 0) {
            i16 = 0;
        }
        TimeUnit timeUnit = TimeUnit.DAYS;
        long millis = timeUnit.toMillis(i16);
        if (j16 < 0) {
            j16 = 0;
        }
        long jC = (j16 + millis) - (f237007e ? kc.c() : System.currentTimeMillis());
        return (int) timeUnit.convert((jC >= 0 ? jC : 0L) + (timeUnit.toMillis(1L) - 1), TimeUnit.MILLISECONDS);
    }

    public int ya(i8 msgInfo) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        return sa(msgInfo.getCreateTime());
    }
}
