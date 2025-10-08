package t30;

import bv4.m;
import bv4.n0;
import c30.i;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.modelimage.e0;
import com.tencent.mm.repairer.config.msgsend.RepairerConfigMsgOriginCleanExpireUseServerTime;
import com.tencent.mm.repairer.config.msgsend.RepairerConfigMsgOriginReserveMaxDays;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import d30.c0;
import java.util.concurrent.TimeUnit;
import nt0.kc;
import oh5.l;
import oh5.n;
import p53.t0;
import qr.s0;
import sn0.f0;
import sn0.g0;
import u40.u;
import ug0.o;
import v55.c1;
import v55.p;
import v55.q;
import v55.t;
import v55.w;

@cv4.b
/* loaded from: classes7.dex */
public final class b extends o implements s0 {

    /* renamed from: m */
    public static final a f360369m = new a(null);

    /* renamed from: n */
    public static final int f360370n;

    /* renamed from: o */
    public static final boolean f360371o;

    static {
        int iC = qy1.d.g().c(new RepairerConfigMsgOriginReserveMaxDays());
        m2.j("MicroMsg.C2CImgPathFeatureService", "c2cOriginImgExpireDays: " + iC, null);
        if (iC <= 0) {
            iC = 14;
        }
        f360370n = iC;
        f360371o = kotlin.jvm.internal.o.b(c1.f378898a.c(new RepairerConfigMsgOriginCleanExpireUseServerTime()), 1);
    }

    public final void Ca(String str) {
        lx.b bVarIa = ((at1.a) ((mx.e) n0.c(mx.e.class))).Ia(str, 3, null, null);
        m2.j("MicroMsg.C2CImgPathFeatureService", "imageCheckDup:%s ret:%s hitCache:%s copyResult:%s replaceResult:%s", str, Integer.valueOf(bVarIa.f301238a), Boolean.valueOf(bVarIa.f301239b), Boolean.valueOf(bVarIa.f301240c), Long.valueOf(bVarIa.f301241d));
    }

    /* JADX WARN: Code restructure failed: missing block: B:257:0x01d2, code lost:
    
        if ((!r1.a() ? false : r1.f199952a.B(r1.f199953b)) != false) goto L247;
     */
    /* JADX WARN: Removed duplicated region for block: B:293:0x02c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String Fa(v55.p r32, java.lang.String r33, boolean r34, boolean r35) {
        /*
            Method dump skipped, instructions count: 1060
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t30.b.Fa(v55.p, java.lang.String, boolean, boolean):java.lang.String");
    }

    public String Ia(w resType, i8 i8Var, String str, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(resType, "resType");
        return Fa(p.f378948i.a(i8Var, resType), str, z16, z17);
    }

    public int Ka(long j16) {
        int i16 = f360370n;
        if (i16 < 0) {
            i16 = 0;
        }
        TimeUnit timeUnit = TimeUnit.DAYS;
        long millis = timeUnit.toMillis(i16);
        if (j16 < 0) {
            j16 = 0;
        }
        long jC = (j16 + millis) - (f360371o ? kc.c() : System.currentTimeMillis());
        return (int) timeUnit.convert((jC >= 0 ? jC : 0L) + (timeUnit.toMillis(1L) - 1), TimeUnit.MILLISECONDS);
    }

    public int Ma(i8 msgInfo) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        return Ka(msgInfo.getCreateTime());
    }

    public l Na(i8 i8Var) {
        e0 e0VarI2;
        if (i8Var == null || i8Var.getMsgId() <= 0 || i8Var.C2()) {
            return new l(0, 0);
        }
        ((i) ((c0) n0.c(c0.class))).getClass();
        e0 e0VarV2 = c2.ya().v2(i8Var);
        if (e0VarV2 == null || !e0VarV2.j() || e0VarV2.f66894s <= 0) {
            e0VarI2 = null;
        } else {
            ((i) ((c0) n0.c(c0.class))).getClass();
            e0VarI2 = c2.ya().i2(Long.valueOf(e0VarV2.f66894s));
        }
        if (e0VarI2 == null || e0VarI2.f66876a <= 0) {
            return new l(0, 0);
        }
        String strBa = ((y40.b) ((t0) n0.c(t0.class))).Ba(i8Var, w.f378982g, e0VarI2.f66880e, "", "");
        m mVarC = n0.c(t0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        boolean zK = w6.k(((y40.b) ((t0) mVarC)).Ka(e0VarI2.f66880e, "", "", true));
        boolean zK2 = e0VarI2.k();
        boolean zK3 = w6.k(strBa);
        int iMa = Ma(i8Var);
        if (zK && zK2) {
            return new l(2, 0);
        }
        v40.w wVar = (v40.w) n0.c(v40.w.class);
        v40.a[] aVarArr = v40.a.f378199d;
        return ((u) wVar).fa(i8Var, 1) == 3 ? iMa <= 0 ? new l(6, 0) : new l(4, Integer.valueOf(iMa)) : (zK3 && zK2) ? new l(3, Integer.valueOf(Math.max(iMa, 1))) : iMa <= 0 ? !zK2 ? new l(5, 0) : new l(7, 0) : new l(1, Integer.valueOf(iMa));
    }

    public on4.a Pa(i8 i8Var) {
        return i8Var == null ? new on4.a() : lq4.c.a(i8Var);
    }

    public boolean Ra(i8 i8Var, String str) {
        if (i8Var == null) {
            return false;
        }
        v55.o oVar = p.f378948i;
        w wVar = w.f378985m;
        if (w6.l(q.f(oVar.a(i8Var, wVar), null, Boolean.TRUE, false, 5, null)) > 0) {
            return true;
        }
        if (str == null) {
            ((i) ((c0) n0.c(c0.class))).getClass();
            e0 e0VarV2 = c2.ya().v2(i8Var);
            if (e0VarV2 == null || e0VarV2.f66876a == 0) {
                m2.s("MicroMsg.C2CImgPathFeatureService", "can not get imgInfo, talker: " + i8Var.V0() + ", msgId: " + i8Var.getMsgId(), null);
                return false;
            }
            str = e0VarV2.f66882g;
        }
        return w6.l(((y40.b) ((t0) n0.c(t0.class))).Ca(i8Var, wVar, str, null, null, false, false)) > 0;
    }

    public void Sa(i8 i8Var, boolean z16) {
        if (i8Var != null) {
            String strB = v55.u.b(i8Var, w.f378982g);
            if (!z16) {
                strB = null;
            }
            if (strB != null) {
                Ca(strB);
            }
            w wVar = w.f378984i;
            String strB2 = v55.u.b(i8Var, wVar);
            if (!z16) {
                strB2 = null;
            }
            if (strB2 != null) {
                Ca(strB2);
            }
            String strB3 = v55.u.b(i8Var, w.f378985m);
            if (!z16) {
                strB3 = null;
            }
            if (strB3 != null) {
                Ca(strB3);
            }
            String strB4 = v55.u.b(i8Var, w.f378983h);
            if (!z16) {
                strB4 = null;
            }
            if (strB4 != null) {
                Ca(strB4);
            }
            String strB5 = v55.u.b(i8Var, w.f378986n);
            if (!z16) {
                strB5 = null;
            }
            if (strB5 != null) {
                Ca(strB5);
            }
            String strB6 = v55.u.b(i8Var, w.f378987o);
            if (!z16) {
                strB6 = null;
            }
            if (strB6 != null) {
                Ca(strB6);
            }
            t.f378974a.c(q.d(p.f378948i.a(i8Var, wVar), false), true);
            String strB7 = v55.u.b(i8Var, w.f378988p);
            if (!z16) {
                strB7 = null;
            }
            if (strB7 != null) {
                Ca(strB7);
            }
            String strB8 = z16 ? v55.u.b(i8Var, w.f378989q) : null;
            if (strB8 != null) {
                Ca(strB8);
            }
        }
    }

    public void Ta(i8 i8Var, int i16) {
        if (g0.U0.g() || i8Var == null) {
            return;
        }
        i8Var.L = 1;
        i8Var.f253154r = true;
        String str = z.f182616a;
    }

    public void cb(i8 i8Var, int i16, int i17) {
        on4.d dVar;
        if (!g0.U0.g()) {
            if (i8Var != null) {
                i8Var.H = i16;
                i8Var.f253154r = true;
                String str = z.f182616a;
            }
            if (i8Var == null) {
                return;
            }
            i8Var.I = i17;
            i8Var.f253154r = true;
            String str2 = z.f182616a;
            return;
        }
        String strJ = i8Var != null ? i8Var.j() : null;
        if ((strJ == null || wk5.n0.K(strJ) ? this : null) != null) {
            dVar = new on4.d();
        } else {
            on4.d dVar2 = new on4.d();
            String strJ2 = i8Var != null ? i8Var.j() : null;
            if (strJ2 == null) {
                strJ2 = "";
            }
            dVar2.fromXml(strJ2);
            dVar = dVar2;
        }
        if ((i8Var != null && i8Var.J0() == 0) && !x8.K0(i8Var.j()) && d3.E4(i8Var.V0())) {
            return;
        }
        if (dVar.o().u() == 0 || dVar.o().r() == 0) {
            dVar.o().e0(i16);
            dVar.o().b0(i17);
            if (i8Var == null) {
                return;
            }
            i8Var.g1(dVar.toXml());
        }
    }

    public boolean hb(v55.m mVar) {
        if (v55.m.f378936f == mVar) {
            return g0.U0.f();
        }
        if (v55.m.f378939i == mVar) {
            return g0.U0.c(mVar);
        }
        if (v55.m.f378940m != mVar) {
            return false;
        }
        g0.U0.getClass();
        return ((Boolean) ((n) f0.f357601n).getValue()).booleanValue();
    }
}
