package com.tencent.mm.network;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nt0.l8;

/* loaded from: classes11.dex */
public final class u2 {

    /* renamed from: j */
    public static final u2[] f68013j = {null};

    /* renamed from: k */
    public static boolean f68014k = false;

    /* renamed from: l */
    public static final List f68015l = new ArrayList(8);

    /* renamed from: a */
    public v2 f68016a;

    /* renamed from: b */
    public x2 f68017b;

    /* renamed from: c */
    public Context f68018c;

    /* renamed from: d */
    public q3 f68019d;

    /* renamed from: e */
    public final List f68020e = new ArrayList();

    /* renamed from: f */
    public final g1[] f68021f = {null};

    /* renamed from: g */
    public n2 f68022g;

    /* renamed from: h */
    public k2 f68023h;

    /* renamed from: i */
    public j2 f68024i;

    public static void a() {
        if (!f68014k) {
            r4 r4Var = (r4) j();
            long j16 = r4Var.getLong("wakeup_alarm_last_tick", 0L);
            int i16 = r4Var.getInt("wakeup_alarm_last_cnt", 0);
            if (j16 == 0 || j16 > System.currentTimeMillis()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMPushCore", "dealWithOnCreate, invalid time, thisCnt:%d", Integer.valueOf(i16));
                r4Var.putLong("wakeup_alarm_last_tick", System.currentTimeMillis()).commit();
                r4Var.putInt("wakeup_alarm_last_cnt", 1).commit();
                return;
            } else if (System.currentTimeMillis() - j16 > 86400000) {
                r4Var.putInt("wakeup_alarm_launch_cnt", i16).commit();
                r4Var.putLong("wakeup_alarm_last_tick", System.currentTimeMillis()).commit();
                r4Var.putInt("wakeup_alarm_last_cnt", 1).commit();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMPushCore", "dealWithOnCreate, statistics cycle expire, thisCnt:%d", Integer.valueOf(i16));
            } else {
                int i17 = i16 + 1;
                r4Var.putInt("wakeup_alarm_last_cnt", i17).commit();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMPushCore", "dealWithOnCreate, add up launch count to:%d", Integer.valueOf(i17));
            }
        }
        f68014k = true;
    }

    public static boolean b(g1 g1Var, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMPushCore", "[+] MMAutoAuth was injected, run this scene now: %s, funcId: %s", n1Var, Integer.valueOf(n1Var.getType()));
        n1Var.doScene(g1Var, new s2());
        return true;
    }

    public static g1 c() {
        g1 g1Var;
        u2 u2VarK = k();
        synchronized (u2VarK.f68021f) {
            g1Var = u2VarK.f68021f[0];
        }
        return g1Var;
    }

    public static Context d() {
        return k().f68018c;
    }

    public static q3 e() {
        return k().f68019d;
    }

    public static k2 f() {
        return k().f68023h;
    }

    public static v2 g() {
        return k().f68016a;
    }

    public static n2 h() {
        return k().f68022g;
    }

    public static x2 i() {
        return k().f68017b;
    }

    public static SharedPreferences j() {
        r4 r4VarH = r4.H("notify_key_pref_no_account");
        if (!r4.Q("notify_key_pref_no_account")) {
            r4.U(com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("notify_key_pref_no_account", 4), r4VarH);
        }
        String string = r4VarH.getString("login_weixin_username", "");
        if (x8.K0(string)) {
            string = l8.f314322c.a("login_weixin_username", "");
            if (!x8.K0(string)) {
                r4 r4VarH2 = r4.H("notify_key_pref_no_account");
                if (!r4.Q("notify_key_pref_no_account")) {
                    r4.U(com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("notify_key_pref_no_account", 4), r4VarH2);
                }
                r4VarH2.getClass();
                r4VarH2.putString("login_weixin_username", string);
            }
        }
        if (string != null) {
            string = string.replace("[\\/\\\\]", "#").trim();
        }
        String str = "notify_key_pref" + string;
        r4 r4VarH3 = r4.H(str);
        if (!r4.Q(str)) {
            r4.U(com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(str, 4), r4VarH3);
        }
        return r4VarH3;
    }

    public static u2 k() {
        u2[] u2VarArr = f68013j;
        if (u2VarArr[0] == null) {
            synchronized (u2VarArr) {
                if (u2VarArr[0] == null) {
                    u2VarArr[0] = new u2();
                }
            }
        }
        return u2VarArr[0];
    }

    public static void l(Context context, boolean z16, String str, String str2) {
        Iterator it = ((ArrayList) k().f68020e).iterator();
        while (it.hasNext()) {
            ((t2) it.next()).a(context, z16, str, str2);
        }
    }

    public static void m(g1 g1Var) {
        ArrayList arrayList;
        u2 u2VarK = k();
        synchronized (u2VarK.f68021f) {
            u2VarK.f68021f[0] = g1Var;
            List list = f68015l;
            arrayList = new ArrayList(list);
            ((ArrayList) list).clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b(g1Var, (com.tencent.mm.modelbase.n1) it.next());
        }
    }
}
