package rg0;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.n2;

/* loaded from: classes9.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static boolean f345532d = true;

    /* renamed from: a, reason: collision with root package name */
    public int f345533a = 0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f345534b = false;

    /* renamed from: c, reason: collision with root package name */
    public n2 f345535c;

    public static int a(l lVar) {
        int i16;
        synchronized (lVar) {
            if (!lVar.f345534b) {
                synchronized (lVar) {
                    nh5.a.d(null, lVar.f345535c);
                    lVar.f345533a = c(lVar.f345535c);
                    lVar.f345534b = true;
                }
            }
            i16 = lVar.f345533a;
        }
        return i16;
    }

    public static void b(l lVar, int i16) {
        synchronized (lVar) {
            boolean z16 = x8.f182599a;
            m2.j("MMKernel.CoreAccount", "Uin From %s To %s hash:%d thread:%d[%s] stack:%s", rj.v.a(lVar.f345533a), rj.v.a(i16), Integer.valueOf(rj.m.b(i16, 100)), Long.valueOf(Thread.currentThread().getId()), Thread.currentThread().getName(), new c4());
            nh5.a.d(null, lVar.f345535c);
            e(lVar.f345535c, i16);
            lVar.f345533a = i16;
        }
    }

    public static int c(n2 n2Var) {
        if (n2Var == null) {
            m2.s("MMKernel.CoreAccount", "summer read detault uin exception sysCfg is null!", null);
            return 0;
        }
        Integer num = (Integer) n2Var.a(1);
        if (num == null) {
            if (n2Var.f183637c) {
                ql3.f.INSTANCE.idkeyStat(148L, 40L, 1L, false);
            }
            Integer numValueOf = Integer.valueOf(d());
            if (numValueOf != null) {
                m2.j("MMKernel.CoreAccount", "summer read detault uin[%d], bakUin[%d] sysCfg.isOpenException[%b]", num, numValueOf, Boolean.valueOf(n2Var.f183637c));
                if (f345532d) {
                    boolean z16 = x8.f182599a;
                    m2.s("MMKernel.CoreAccount", "summer read detault uin exception backup uin[%d], stack[%s]", numValueOf, new c4());
                    ql3.f.INSTANCE.c(11911, Integer.valueOf(x8.q1(numValueOf)));
                    f345532d = false;
                }
                e(n2Var, numValueOf.intValue());
                num = numValueOf;
            }
        } else if (num.intValue() != 0) {
            int iD = d();
            if (!num.equals(Integer.valueOf(iD))) {
                m2.j("MMKernel.CoreAccount", "bak uin(%s) != uin(%s), reset it.", Integer.valueOf(iD), num);
                e(n2Var, num.intValue());
            }
        }
        m2.j("MMKernel.CoreAccount", "summer getDefaultUin uin[%d]", Integer.valueOf(x8.q1(num)));
        return x8.q1(num);
    }

    public static int d() {
        return a3.f181960a.getSharedPreferences("system_config_prefs", 4).getInt("default_uin", 0);
    }

    public static void e(n2 n2Var, int i16) {
        Integer numValueOf = Integer.valueOf(i16);
        boolean z16 = x8.f182599a;
        m2.j("MMKernel.CoreAccount", "setSysUin uin: %d, stack: %s", numValueOf, new c4());
        if (!a3.f181960a.getSharedPreferences("system_config_prefs", 4).edit().putInt("default_uin", i16).commit()) {
            ql3.f.INSTANCE.idkeyStat(148L, 150L, 1L, false);
            m2.e("MMKernel.CoreAccount", "uin_sp save fail", null);
        }
        r4.H("system_config_prefs").x("default_uin", i16);
        n2Var.f(1, Integer.valueOf(i16));
        n2Var.k();
        r4 r4VarH = r4.H("system_config_prefs");
        r4VarH.x("default_uin_timely", i16);
        r4VarH.C("has_uin_timely", true);
    }
}
