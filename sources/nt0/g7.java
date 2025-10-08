package nt0;

import android.text.TextUtils;
import com.tencent.mm.repairer.config.global.RepairerConfigAutoAuthGetProfile;
import tq4.lf;
import wq4.nh5;
import wq4.qe6;
import wq4.xs6;

/* loaded from: classes11.dex */
public abstract class g7 {
    public static boolean a(String str, String str2) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            return false;
        }
        return (str.startsWith("+") || str2.startsWith("+")) ? str.endsWith(str2) || str2.endsWith(str) : str.equals(str2);
    }

    public static void b(qe6 qe6Var, boolean z16) {
        int i16;
        int i17;
        Object obj;
        nh5 nh5Var;
        wq4.ab abVar;
        int i18 = qe6Var.f408225d;
        Object[] objArr = new Object[6];
        wq4.ab abVar2 = qe6Var.f408226e;
        objArr[0] = Integer.valueOf(abVar2 == null ? -1 : abVar2.f394588w);
        objArr[1] = Integer.valueOf(i18);
        objArr[2] = qe6Var.f408226e;
        objArr[3] = qe6Var.f408227f;
        objArr[4] = qe6Var.f408228g;
        objArr[5] = Boolean.valueOf(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HandleAuthResponse", "summerauth updateProfile succ update:%d unifyFlag:%d, auth:%s, acct:%s, network:%s autoauth:%b", objArr);
        int i19 = i18 & 1;
        if (i19 == 0 || (abVar = qe6Var.f408226e) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.HandleAuthResponse", "summerauth updateProfile authsect not set and new uin is 0!", null);
            i16 = 0;
        } else {
            i16 = abVar.f394572d;
        }
        int i26 = i18 & 2;
        if (i26 != 0) {
            wq4.i1 i1Var = qe6Var.f408227f;
            rg0.j1.i();
            rg0.j1.b().f345546d = i1Var.f401230d;
        }
        rg0.j1.i().k(i16);
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        Object obj2 = Boolean.FALSE;
        r2VarD.w(256, obj2);
        int i27 = qe6Var.f408226e.f394589x;
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.ConfigStorageLogic", "[setAuthDeviceFlag] flag=%s", Integer.valueOf(i27));
        w1.f314516a = i27;
        rg0.j1.i();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_AUTH_DEVICE_FLAG_INT_SYNC, Integer.valueOf(i27));
        com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putInt("PREF_KEY_LAST_AUTH_FLAG", i27);
        if (i19 != 0) {
            int i28 = qe6Var.f408226e.f394588w;
            if (i28 > 0) {
                i17 = i19;
                r2VarD.x(com.tencent.mm.storage.y2.USERINFO_UPDATE_UPDATE_FLAG_LONG, Long.valueOf(i28));
                r2VarD.x(com.tencent.mm.storage.y2.USERINFO_UPDATE_UPDATE_TIME_LONG, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()));
                r2VarD.x(com.tencent.mm.storage.y2.USERINFO_UPDATE_UPDATE_VERION_LONG, Long.valueOf(lf.f366626g));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HandleAuthResponse", "summerauth updateProfile need update flag[%d], autoauth[%b]", Integer.valueOf(qe6Var.f408226e.f394588w), Boolean.valueOf(z16));
                if (z16) {
                    ql3.f.INSTANCE.idkeyStat(148L, qe6Var.f408226e.f394588w == 2 ? 19L : 41L, 1L, true);
                } else {
                    ql3.f.INSTANCE.idkeyStat(148L, qe6Var.f408226e.f394588w == 2 ? 10L : 11L, 1L, true);
                }
            } else {
                i17 = i19;
                r2VarD.x(com.tencent.mm.storage.y2.USERINFO_UPDATE_UPDATE_FLAG_LONG, Long.valueOf(i28));
                r2VarD.x(com.tencent.mm.storage.y2.USERINFO_UPDATE_UPDATE_TIME_LONG, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()));
                r2VarD.x(com.tencent.mm.storage.y2.USERINFO_UPDATE_UPDATE_VERION_LONG, 0L);
            }
        } else {
            i17 = i19;
        }
        if (i26 != 0) {
            wq4.i1 i1Var2 = qe6Var.f408227f;
            String strA = rj.v.a(i1Var2.f401232f);
            Integer numValueOf = Integer.valueOf(i1Var2.f401236m);
            String str = i1Var2.f401230d;
            String str2 = i1Var2.f401231e;
            String str3 = i1Var2.f401233g;
            String str4 = i1Var2.f401234h;
            String str5 = i1Var2.f401235i;
            Integer numValueOf2 = Integer.valueOf(i1Var2.f401237n);
            Integer numValueOf3 = Integer.valueOf(i1Var2.f401238o);
            String str6 = i1Var2.f401239p;
            Integer numValueOf4 = Integer.valueOf(i1Var2.f401240q);
            String str7 = i1Var2.f401241r;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HandleAuthResponse", "summerauth updateProfile acctsect BindUin:%s, Status:%d, UserName:%s, NickName:%s, BindEmail:%s, BindMobile:%s, Alias:%s, PluginFlag:%d, RegType:%d, DeviceInfoXml:%s, SafeDevice:%d, OfficialUserName:%s, OfficialUserName:%s PushMailStatus:%d, FSURL:%s", strA, numValueOf, str, str2, str3, str4, str5, numValueOf2, numValueOf3, str6, numValueOf4, str7, str7, Integer.valueOf(i1Var2.f401243t), i1Var2.f401244u);
            if (!z16) {
                r2VarD.w(52, Integer.valueOf(i1Var2.f401238o));
            }
            r2VarD.w(9, Integer.valueOf(i1Var2.f401232f));
            r2VarD.w(7, Integer.valueOf(i1Var2.f401236m));
            r2VarD.w(2, i1Var2.f401230d);
            r2VarD.w(4, i1Var2.f401231e);
            r2VarD.w(5, i1Var2.f401233g);
            r2VarD.w(42, i1Var2.f401235i);
            r2VarD.w(34, Integer.valueOf(i1Var2.f401237n));
            rg0.j1.u().j().x0(i1Var2.f401239p);
            r2VarD.w(64, Integer.valueOf(i1Var2.f401240q));
            r2VarD.w(21, i1Var2.f401241r);
            r2VarD.w(22, i1Var2.f401241r);
            r2VarD.w(17, Integer.valueOf(i1Var2.f401243t));
            String str8 = i1Var2.f401234h;
            com.tencent.mm.storage.d3 d3VarH = w1.h();
            wb wbVar = wb.f314525c;
            String strD = wbVar.d(d3VarH.h1(), "login_user_name");
            String strU = rg0.j1.u().d().u(6, "");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HandleAuthResponse", "checkSwitchInfoWhenMobileChange: wxid=%s, switchLastUsername=%s oldMobile=%s newMobile=%s", d3VarH.h1(), strD, strU, str8);
            if (a(strU, strD)) {
                wbVar.i(d3VarH.h1(), "login_user_name", com.tencent.mm.sdk.platformtools.x8.u1(str8, com.tencent.mm.sdk.platformtools.x8.u1(d3VarH.y0(), d3VarH.h1())));
            }
            l8 l8Var = l8.f314322c;
            String strA2 = l8Var.a("login_user_name", "");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HandleAuthResponse", "checkSwitchInfoWhenMobileChange: wxid=%s, loginUsername=%s oldMobile=%s newMobile=%s", d3VarH.h1(), strA2, strU, str8);
            if (a(strU, strA2)) {
                l8Var.d("login_user_name", com.tencent.mm.sdk.platformtools.x8.u1(str8, com.tencent.mm.sdk.platformtools.x8.u1(d3VarH.y0(), d3VarH.h1())));
            }
            r2VarD.w(6, i1Var2.f401234h);
            String selfUsername = i1Var2.f401230d;
            kotlin.jvm.internal.o.g(selfUsername, "selfUsername");
            mh0.g.f304931a.h("USERINFO_USERNAME", selfUsername);
            l8Var.d("login_weixin_username", i1Var2.f401230d);
            l8Var.d("last_login_nick_name", i1Var2.f401231e);
            l8Var.d("last_login_alias", i1Var2.f401235i);
            l8Var.c(i1Var2.f401234h, i1Var2.f401232f, i1Var2.f401233g);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.HandleAuthResponse", "summerauth updateProfile acctsect not set!", null);
        }
        wq4.i1 i1Var3 = qe6Var.f408227f;
        if (i1Var3 != null) {
            jd.p(i1Var3.f401246w);
            jd.n(qe6Var.f408227f.f401247x);
            jd.j(qe6Var.f408227f.f401248y);
        }
        if (!z16 && rg0.j1.a()) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_MANUAL_AUTH_AS_QQ_ACCOUNT_BOOLEAN_SYNC, Boolean.TRUE);
        }
        if (i17 != 0) {
            wq4.ab abVar3 = qe6Var.f408226e;
            String str9 = abVar3.f394582q;
            String strL = com.tencent.mm.sdk.platformtools.x8.l(yy0.j1.d(abVar3.f394583r));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HandleAuthResponse", "summerauth updateProfile AuthTicket:%s, NewVersion:%d, UpdateFlag:%d, AuthResultFlag:%d, authKey:%s a2Key:%s fsurl:%s", abVar3.f394586u, Integer.valueOf(abVar3.f394587v), Integer.valueOf(abVar3.f394588w), Integer.valueOf(abVar3.f394589x), com.tencent.mm.sdk.platformtools.x8.G1(str9), com.tencent.mm.sdk.platformtools.x8.G1(strL), abVar3.f394590y);
            int i29 = abVar3.f394576h;
            rj.v vVar = new rj.v(com.tencent.mm.sdk.platformtools.x8.q1((Integer) r2VarD.l(9, 0)));
            Object[] objArr2 = new Object[3];
            objArr2[0] = Integer.valueOf(i29);
            objArr2[1] = vVar;
            nh5 nh5Var2 = abVar3.f394577i;
            objArr2[2] = Integer.valueOf(nh5Var2 == null ? -1 : nh5Var2.f405658d);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HandleAuthResponse", "summerauth updateProfile wtBuffFlag:%d, bindQQ:%s buff len:%d", objArr2);
            if (i29 == 0) {
                obj = "";
            } else if (i29 == 1) {
                ql3.f.INSTANCE.idkeyStat(148L, 20L, 1L, false);
                byte[] bArrD = yy0.j1.d(abVar3.f394577i);
                obj = "";
                rg0.j1.b().l().f(vVar.longValue(), bArrD);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HandleAuthResponse", "WTLoginRspBuff len %s", Integer.valueOf(bArrD.length));
                Object objL = com.tencent.mm.sdk.platformtools.x8.l(rg0.j1.b().l().b(vVar.longValue()));
                r2VarD.w(-1535680990, str9);
                r2VarD.w(46, strL);
                r2VarD.w(72, objL);
                r2VarD.w(29, abVar3.f394590y);
            } else {
                obj = "";
                if (i29 == 2) {
                    ql3.f.INSTANCE.idkeyStat(148L, 21L, 1L, false);
                    rg0.j1.b().l().a(vVar.longValue());
                    Object objL2 = com.tencent.mm.sdk.platformtools.x8.l(rg0.j1.b().l().b(vVar.longValue()));
                    r2VarD.w(-1535680990, str9);
                    r2VarD.w(46, strL);
                    r2VarD.w(72, objL2);
                    r2VarD.w(29, abVar3.f394590y);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HandleAuthResponse", "summerauth undefined wrBuffFlag[%d]", Integer.valueOf(i29));
                }
            }
            if (!z16 && ((nh5Var = abVar3.f394577i) == null || nh5Var.f405658d == 0)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HandleAuthResponse", "maybe no qq login", null);
                if (rg0.j1.a()) {
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_MANUAL_AUTH_AS_QQ_ACCOUNT_BOOLEAN_SYNC, obj2);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HandleAuthResponse", "wtBuffFlag %s", Integer.valueOf(i29));
            xs6 xs6Var = abVar3.f394578m;
            if (xs6Var != null) {
                String strL2 = com.tencent.mm.sdk.platformtools.x8.l(yy0.j1.d(xs6Var.f414621e));
                if (strL2 != null && strL2.length() > 0) {
                    r2VarD.w(47, strL2);
                    rg0.j1.u().f345454a.f(18, strL2);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HandleAuthResponse", "updateProfile ksid:%s", com.tencent.mm.sdk.platformtools.x8.G1(strL2));
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HandleAuthResponse", "summerauth get ecdh flag %d, set local cache %d ", Integer.valueOf(abVar3.D), Integer.valueOf(com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("auth_info_key_prefs", 4).edit().putBoolean("auth_info_prefs_use_new_ecdh", abVar3.D == 1).commit() ? 1 : 0));
        } else {
            obj = "";
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.HandleAuthResponse", "summerauth updateProfile authsect not set!", null);
            ql3.f.INSTANCE.idkeyStat(148L, 22L, 1L, false);
        }
        Object obj3 = obj;
        r2VarD.w(3, obj3);
        r2VarD.w(19, obj3);
        r2VarD.i(true);
        rg0.j1.u().f345454a.g(46, 0);
        int i36 = qe6Var.f408226e.f394589x;
        if (!z16 || ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigAutoAuthGetProfile()) == 1) {
            if ((i36 & 8) != 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HandleAuthResponse", "summerauth not need getProfile authResultFlag:%d", Integer.valueOf(i36));
                ql3.f.INSTANCE.idkeyStat(148L, 9L, 1L, false);
            } else {
                String strS = w1.s();
                if (TextUtils.isEmpty(strS)) {
                    return;
                }
                rg0.j1.n().f345592b.g(new com.tencent.mm.modelsimple.o0(strS));
            }
        }
    }
}
