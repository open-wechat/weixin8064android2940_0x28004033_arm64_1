package aw0;

import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.mm.repairer.config.msgsend.RepairerConfigMsgOriginVideoSend;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import nt0.g9;
import wq4.e74;
import wq4.mm6;
import wq4.u26;

/* loaded from: classes7.dex */
public abstract class b3 {
    public static int A(String str) {
        int iA;
        t2 t2VarG = g(str);
        if (t2VarG == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "ERR:" + eo.k.c() + " getinfo failed: " + str, null);
            iA = eo.k.a();
        } else {
            int i16 = t2VarG.f9972i;
            if (i16 == 112 || i16 == 120 || i16 == 122 || i16 == 123) {
                t2VarG.p(113);
                t2VarG.f9974k = x8.i1();
                t2VarG.U = 1280;
                if (R(t2VarG)) {
                    return 0;
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "ERR:" + eo.k.c() + " update failed: " + str, null);
                iA = eo.k.a();
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "ERR:" + eo.k.c() + " get status failed: " + str + " status:" + t2VarG.f9972i, null);
                iA = eo.k.a();
            }
        }
        return 0 - iA;
    }

    public static int B(String str) {
        int iA;
        t2 t2VarG = g(str);
        if (t2VarG == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "ERR:" + eo.k.c() + " getinfo failed: " + str, null);
            iA = eo.k.a();
        } else {
            int i16 = t2VarG.f9972i;
            if (i16 == 104 || i16 == 103) {
                t2VarG.p(105);
                t2VarG.f9974k = x8.i1();
                t2VarG.U = 1280;
                if (R(t2VarG)) {
                    return 0;
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "ERR:" + eo.k.c() + " update failed: " + str, null);
                iA = eo.k.a();
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "ERR:" + eo.k.c() + " get status failed: " + str + " status:" + t2VarG.f9972i, null);
                iA = eo.k.a();
            }
        }
        return 0 - iA;
    }

    public static boolean C(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "resetMsgRecv fileName : " + str, null);
        t2 t2Var = new t2();
        t2Var.p(112);
        t2Var.f9974k = x8.i1();
        t2Var.f9975l = x8.i1();
        t2Var.f9961a = str;
        t2Var.U = 3328;
        if (!R(t2Var)) {
            return false;
        }
        m2.Ca().p();
        return true;
    }

    public static boolean D(String str) {
        t2 t2VarG = g(str);
        if (t2VarG == null) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "rsetMsgSend %s", str);
        e74 e74Var = t2VarG.H;
        if (e74Var != null) {
            e74Var.f397993f = 0;
            t2VarG.H = e74Var;
        }
        if (t2VarG.f9970g < t2VarG.f9971h) {
            t2VarG.p(103);
        } else {
            t2VarG.p(104);
        }
        t2VarG.f9973j = x8.i1();
        t2VarG.f9974k = x8.i1();
        t2VarG.f9975l = x8.i1();
        t2VarG.U = 536874752;
        if (!R(t2VarG)) {
            return false;
        }
        m2.Ca().p();
        return true;
    }

    public static boolean E(String str) {
        t2 t2VarG = g(str);
        if (t2VarG == null || t2VarG.f9977n == 0) {
            return false;
        }
        i8 i8VarCh = sn0.g0.ch(t2VarG.h(), t2VarG.f9977n);
        int type = i8VarCh.getType();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "ashutest::setBlack, msg type %d", Integer.valueOf(type));
        if (43 != type && 62 != type) {
            return false;
        }
        i8VarCh.g1(r2.a(t2VarG.e(), t2VarG.f9976m, false));
        i8VarCh.C1(2);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(t2VarG.f9977n, i8VarCh, true);
        t2VarG.p(197);
        t2VarG.f9974k = x8.i1();
        t2VarG.U = 1280;
        return R(t2VarG);
    }

    public static boolean F(t2 t2Var, int i16) {
        if (t2Var == null) {
            return false;
        }
        t2Var.G = i16;
        t2Var.U = 268435456;
        return R(t2Var);
    }

    public static boolean G(String str, int i16) {
        return F(g(str), i16);
    }

    public static boolean H(String str) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 218L, 1L, false);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VideoLogic", "setError file:%s stack:[%s]", str, new c4());
        ((HashMap) m2.Ca().f9839o).remove(str);
        if (str == null) {
            return false;
        }
        t2 t2VarG = g(str);
        if (t2VarG == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "Set error failed file:".concat(str), null);
            return false;
        }
        t2VarG.p(j61.b1.CTRL_INDEX);
        t2VarG.f9974k = System.currentTimeMillis() / 1000;
        t2VarG.U = 1280;
        e74 e74Var = t2VarG.H;
        e74Var.f397993f = 0;
        t2VarG.H = e74Var;
        boolean zR = R(t2VarG);
        long j16 = t2VarG.f9977n;
        if (j16 == 0) {
            return zR;
        }
        i8 i8VarCh = sn0.g0.ch(t2VarG.f9981r, j16);
        int type = i8VarCh.getType();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "set error, msg type %d", Integer.valueOf(type));
        if (43 != type && 62 != type) {
            return zR;
        }
        ql3.f.INSTANCE.idkeyStat(111L, 32L, 1L, true);
        i8VarCh.G1(t2VarG.h());
        i8VarCh.g1(r2.a(t2VarG.e(), -1L, true));
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(i8VarCh.getMsgId(), i8VarCh, true);
        return zR;
    }

    public static boolean I(String str) {
        t2 t2VarG = g(str);
        if (t2VarG == null) {
            return false;
        }
        t2VarG.f9960J = 2;
        t2VarG.U = 2;
        boolean zA = m2.ya().A(t2VarG);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "set hevc video format ret: " + zA + " status: " + t2VarG.f9972i, null);
        return zA;
    }

    public static boolean J(String str) {
        t2 t2VarG = g(str);
        if (t2VarG == null) {
            return false;
        }
        t2VarG.f9960J = 2;
        t2VarG.p(199);
        t2VarG.f9975l = x8.i1();
        t2VarG.f9974k = x8.i1();
        t2VarG.G = 19;
        t2VarG.U = 268438786;
        boolean zA = m2.ya().A(t2VarG);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "set hevc video Completion ret: " + zA + " status: " + t2VarG.f9972i, null);
        return zA;
    }

    public static void K(String str, int i16) {
        t2 t2VarG = g(str);
        if (t2VarG != null) {
            i8 i8VarCh = sn0.g0.ch(t2VarG.h(), t2VarG.f9977n);
            if (i8VarCh != null && i8VarCh.P2()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "jump mp video", null);
                return;
            }
            t2VarG.p(122);
            t2VarG.f9975l = x8.i1();
            t2VarG.f9974k = x8.i1();
            t2VarG.G = i16;
            t2VarG.U = 268438784;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "set online video Completion ret: " + m2.ya().A(t2VarG) + " status: " + t2VarG.f9972i, null);
        }
    }

    public static int L(String str) {
        int i16;
        t2 t2VarG = g(str);
        if (t2VarG == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "ERR:" + eo.k.c() + " getinfo failed: " + str, null);
            return 0 - eo.k.a();
        }
        int i17 = t2VarG.f9972i;
        if (i17 != 111 && i17 != 113 && i17 != 121 && i17 != 122 && i17 != 123) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "ERR:" + eo.k.c() + " get status failed: " + str + " status:" + t2VarG.f9972i, null);
            return 0 - eo.k.a();
        }
        i8 i8VarCh = sn0.g0.ch(t2VarG.h(), t2VarG.f9977n);
        boolean z16 = i8VarCh != null && i8VarCh.P2();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", " is mp video :%b", Boolean.valueOf(z16));
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VideoLogic", "start complete online video, but can not stream video now!", null);
            t2VarG.p(112);
            t2VarG.f9968e = 0;
            i16 = 272;
        } else {
            t2VarG.p(122);
            i16 = 256;
        }
        t2VarG.f9975l = x8.i1();
        t2VarG.f9974k = x8.i1();
        t2VarG.U = i16 | 2048 | 1024;
        if (R(t2VarG)) {
            m2.Ca().o();
            m2.Ca().p();
            return 0;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "ERR:" + eo.k.c() + " update failed: " + str, null);
        return 0 - eo.k.a();
    }

    public static int M(String str) {
        t2 t2VarG = g(str);
        if (t2VarG == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "ERR:" + eo.k.c() + " getinfo failed: " + str, null);
            return 0 - eo.k.a();
        }
        int i16 = t2VarG.f9972i;
        if (i16 != 111 && i16 != 113 && i16 != 121 && i16 != 122 && i16 != 123) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "ERR:" + eo.k.c() + " get status failed: " + str + " status:" + t2VarG.f9972i, null);
            return 0 - eo.k.a();
        }
        t2VarG.p(112);
        t2VarG.f9975l = x8.i1();
        t2VarG.f9974k = x8.i1();
        t2VarG.U = 3328;
        if (R(t2VarG)) {
            m2.Ca().o();
            m2.Ca().p();
            return 0;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "ERR:" + eo.k.c() + " update failed: " + str, null);
        return 0 - eo.k.a();
    }

    public static int N(String str) {
        t2 t2VarG = g(str);
        if (t2VarG == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "SENDERR:" + eo.k.c() + " getinfo failed: " + str, null);
            String strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, str, false);
            String strLb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(null, str, false);
            w6.h(strCb);
            w6.h(strLb);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "startSend, video info is null, need delete file, videoPath = " + strCb + " thumb path = " + strLb, null);
            return 0 - eo.k.a();
        }
        int i16 = t2VarG.f9972i;
        if (i16 != 102 && i16 != 105) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "SENDERR:" + eo.k.c() + " get status failed: " + str + " status:" + t2VarG.f9972i, null);
            return 0 - eo.k.a();
        }
        if (i16 != 102 && t2VarG.f9971h == t2VarG.f9970g) {
            t2VarG.p(104);
        } else {
            t2VarG.p(103);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", eo.k.c() + "startSend file:" + str + " status:[" + i16 + "->" + t2VarG.f9972i + "]", null);
        t2VarG.f9975l = x8.i1();
        t2VarG.f9974k = x8.i1();
        t2VarG.U = 3328;
        if (R(t2VarG)) {
            m2.Ca().p();
            return 0;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "ERR:" + eo.k.c() + " update failed: " + str, null);
        return 0 - eo.k.a();
    }

    public static boolean O(String str, int i16) {
        t2 t2VarG = g(str);
        int i17 = 0;
        if (t2VarG == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "ERR:" + eo.k.c() + " getinfo failed: " + str, null);
            return false;
        }
        if (i16 != t2VarG.f9969f) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VideoLogic", "download video finish, but file size is not equals db size[%d, %d]", Integer.valueOf(i16), Integer.valueOf(t2VarG.f9969f));
            t2VarG.f9969f = i16;
            i17 = 32;
        }
        t2VarG.f9968e = i16;
        t2VarG.f9974k = x8.i1();
        P(t2VarG);
        t2VarG.p(199);
        t2VarG.U = i17 | 1296;
        boolean zR = R(t2VarG);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "END!!!  updateRecv  file:" + str + " newsize:" + i16 + " total:" + t2VarG.f9969f + " status:" + t2VarG.f9972i + " netTimes:" + t2VarG.f9978o + " update ret: " + zR, null);
        return zR;
    }

    public static boolean P(t2 t2Var) {
        i8 i8VarCh = sn0.g0.ch(t2Var.h(), t2Var.f9977n);
        int type = i8VarCh.getType();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "ashutest::update read fin msg info, msg type %d", Integer.valueOf(type));
        if (43 != type && 62 != type) {
            return false;
        }
        i8VarCh.v1(t2Var.f9965c);
        i8VarCh.g1(r2.a(t2Var.e(), t2Var.f9976m, false));
        i8VarCh.G1(t2Var.h());
        i8VarCh.j();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Db(t2Var.f9965c, i8VarCh);
        if (!i8VarCh.X2()) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "on receive sight, sightFileSize %d bytes", Integer.valueOf(t2Var.f9969f));
        return true;
    }

    public static void Q(String str, int i16) {
        t2 t2VarG = g(str);
        if (t2VarG == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VideoLogic", "update, but video info is null, fileName %s, msgType %d", str, 43);
            return;
        }
        int iQ = u2.q(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, str, false));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "update, video size %d, msgType %d, fileName: %s", Integer.valueOf(iQ), 43, str);
        t2VarG.f9969f = iQ;
        t2VarG.f9976m = i16;
        e74 e74Var = t2VarG.H;
        e74Var.f397991d = false;
        t2VarG.H = e74Var;
        t2VarG.p(102);
        t2VarG.f9971h = u2.q(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(null, str, false));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "update prepare:" + str + " thumbsize:" + t2VarG.f9971h, null);
        t2VarG.U = 4512;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "update to db, result %B, msgType %d", Boolean.valueOf(R(t2VarG)), 43);
        if (t2VarG.f9987x == 4) {
            return;
        }
        i8 i8VarCh = sn0.g0.ch(t2VarG.h(), t2VarG.f9977n);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "before update msgInfo, localId[%d] svrId[%d] talker[%s] type[%d] isSend[%d] imgPath[%s], status[%d] createTime[%d]", Long.valueOf(i8VarCh.getMsgId()), Long.valueOf(i8VarCh.P0()), i8VarCh.V0(), Integer.valueOf(i8VarCh.getType()), Integer.valueOf(i8VarCh.J0()), i8VarCh.I0(), Integer.valueOf(i8VarCh.S0()), Long.valueOf(i8VarCh.getCreateTime()));
        i8VarCh.G1(t2VarG.h());
        i8VarCh.setType(43);
        i8VarCh.p1(1);
        if (!((gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class))).Fa()) {
            i8VarCh.m1(str);
        }
        i8VarCh.C1(1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "after update msgInfo, localId[%d] svrId[%d] talker[%s] type[%d] isSend[%d] imgPath[%s], status[%d] createTime[%d]", Long.valueOf(i8VarCh.getMsgId()), Long.valueOf(i8VarCh.P0()), i8VarCh.V0(), Integer.valueOf(i8VarCh.getType()), Integer.valueOf(i8VarCh.J0()), i8VarCh.I0(), Integer.valueOf(i8VarCh.S0()), Long.valueOf(i8VarCh.getCreateTime()));
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(t2VarG.f9977n, i8VarCh, true);
    }

    public static boolean R(t2 t2Var) {
        if (t2Var == null) {
            return false;
        }
        if ((t2Var.d() == null || t2Var.d().length() <= 0) && t2Var.U == -1) {
            return false;
        }
        return m2.ya().A(t2Var);
    }

    public static void S(t2 t2Var) {
        if (t2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "video info is null", null);
            return;
        }
        i8 i8VarCh = sn0.g0.ch(t2Var.h(), t2Var.f9977n);
        int type = i8VarCh.getType();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "ashutest::updateWriteFinMsgInfo, msg type %d", Integer.valueOf(type));
        if (43 == type || 62 == type) {
            i8VarCh.p1(1);
            i8VarCh.G1(t2Var.h());
            i8VarCh.v1(t2Var.f9965c);
            i8VarCh.C1(2);
            i8VarCh.g1(r2.a(t2Var.e(), t2Var.f9976m, false));
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(t2Var.f9977n, i8VarCh, true);
            gb0.c cVar = (gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class));
            cVar.getClass();
            String strB = v55.u.b(i8VarCh, v55.w.f378991s);
            if (strB != null) {
                cVar.aa(i8VarCh, strB);
            }
            v55.w wVar = v55.w.f378992t;
            String strB2 = v55.u.b(i8VarCh, wVar);
            if (strB2 != null) {
                cVar.aa(i8VarCh, strB2);
            }
            v55.t.f378974a.c(v55.q.d(v55.p.f378948i.a(i8VarCh, wVar), false), true);
        }
    }

    public static boolean a(String str) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VideoLogic", "check short video was replaced, but filename is null.", null);
            return false;
        }
        t2 t2VarG = g(str);
        if (t2VarG != null && t2VarG.f9972i == 199) {
            int i16 = t2VarG.f9969f;
            int iL = (int) w6.l(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, str, false));
            if (iL > 0 && Math.abs(iL - i16) > 16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VideoLogic", "it error short video can not retransmit. file size[%d], video info size[%d]", Integer.valueOf(iL), Integer.valueOf(i16));
                String strD = t2VarG.d();
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 217L, 1L, false);
                t2 t2VarG2 = g(strD);
                if (t2VarG2 != null) {
                    i8 i8VarCh = sn0.g0.ch(t2VarG2.h(), t2VarG2.f9977n);
                    int type = i8VarCh.getType();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "ashutest::setBroken, msg type %d", Integer.valueOf(type));
                    if (43 == type || 62 == type) {
                        i8VarCh.g1(r2.a(t2VarG2.e(), t2VarG2.f9976m, false));
                        i8VarCh.C1(2);
                        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(t2VarG2.f9977n, i8VarCh, true);
                        t2VarG2.p(196);
                        t2VarG2.f9974k = x8.i1();
                        t2VarG2.U = 1280;
                        R(t2VarG2);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static boolean b(String str) {
        t2 t2VarG;
        int i16;
        if (str == null || (t2VarG = g(str)) == null || (i16 = t2VarG.f9978o) >= 2500) {
            return false;
        }
        t2VarG.f9978o = i16 + 1;
        t2VarG.U = 16384;
        return R(t2VarG);
    }

    public static String c(long j16, int i16) {
        return j16 + "_" + i16;
    }

    public static void d(String str) {
        if (x8.K0(str)) {
            return;
        }
        t2 t2VarG = g(str);
        i8 i8VarCh = null;
        if (t2VarG != null) {
            long j16 = t2VarG.f9977n;
            if (j16 > 0) {
                i8VarCh = sn0.g0.ch(t2VarG.h(), j16);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VideoLogic", "deleteRecord, msg local id error id = " + j16 + " user = " + t2VarG.e(), null);
            }
        }
        e(str, i8VarCh);
    }

    public static void e(String str, i8 i8Var) {
        String str2;
        String str3;
        if (x8.K0(str)) {
            return;
        }
        t2 t2VarG = g(str);
        if (t2VarG != null) {
            str2 = t2VarG.S;
            str3 = t2VarG.O;
        } else {
            str2 = null;
            str3 = null;
        }
        if (m2.ya().c(str, str3)) {
            try {
                z7 z7VarA = z7.a(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(i8Var, str, false));
                String str4 = z7VarA.f199965f;
                if (str4 != null) {
                    String strK = e8.k(str4, false, false);
                    if (!str4.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                if (z2VarO.a()) {
                    z2VarO.f199952a.e(z2VarO.f199953b);
                }
                z7 z7VarA2 = z7.a(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8Var, v55.w.f378991s, str, false));
                String str5 = z7VarA2.f199965f;
                if (str5 != null) {
                    String strK2 = e8.k(str5, false, false);
                    if (!str5.equals(strK2)) {
                        z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                    }
                }
                com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA2, null);
                if (z2VarO2.a()) {
                    z2VarO2.f199952a.e(z2VarO2.f199953b);
                }
                w6.h(t2VarG.C);
                if (str.endsWith(oa.b.ORIGIN)) {
                    if (i8Var != null) {
                        v40.w wVar = (v40.w) bv4.n0.c(v40.w.class);
                        v40.a[] aVarArr = v40.a.f378199d;
                        ((u40.u) wVar).aa(i8Var, 2);
                        z7 z7VarA3 = z7.a(((gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class))).da(i8Var, false));
                        String str6 = z7VarA3.f199965f;
                        if (str6 != null) {
                            String strK3 = e8.k(str6, false, false);
                            if (!str6.equals(strK3)) {
                                z7VarA3 = new z7(z7VarA3.f199963d, z7VarA3.f199964e, strK3, z7VarA3.f199966g, z7VarA3.f199967h);
                            }
                        }
                        com.tencent.mm.vfs.z2 z2VarO3 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA3, null);
                        if (z2VarO3.a()) {
                            z2VarO3.f199952a.e(z2VarO3.f199953b);
                        }
                    }
                } else if (i8Var != null) {
                    v40.w wVar2 = (v40.w) bv4.n0.c(v40.w.class);
                    v40.a[] aVarArr2 = v40.a.f378199d;
                    ((u40.u) wVar2).aa(i8Var, 5);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "ERR: Delete file Failed" + eo.k.c() + " file:" + str + " msg:" + e16.getMessage(), null);
            }
            if (!x8.K0(str2)) {
                e(str2, i8Var);
            }
            try {
                String strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8Var, v55.w.f378991s, str, false);
                String strS = w6.s(strCb);
                if (!strS.endsWith("/")) {
                    strS = strS.concat("/");
                }
                String str7 = strS + w6.r(strCb) + "_hd.mp4";
                boolean zK = w6.k(str7);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "local capture video, hdFilePath: %s, exist: %s", str7, Boolean.valueOf(zK));
                if (zK) {
                    w6.h(str7);
                }
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "try to get hd filePath error: %s", e17.getMessage());
            }
        }
    }

    public static int f(t2 t2Var) {
        int i16 = t2Var.f9969f;
        if (i16 == 0) {
            return 0;
        }
        return (int) ((t2Var.f9968e * 100) / i16);
    }

    public static t2 g(String str) {
        if (x8.K0(str)) {
            return null;
        }
        return m2.ya().g(str);
    }

    public static t2 h(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            return i(str, str2);
        }
        if (x8.K0(str)) {
            return null;
        }
        t2 t2VarG = g(str);
        if (t2VarG != null) {
            return t2VarG;
        }
        ArrayList arrayListN = n(str2);
        if (arrayListN == null) {
            return null;
        }
        Iterator it = arrayListN.iterator();
        while (it.hasNext()) {
            t2 t2Var = (t2) it.next();
            String str4 = t2Var.B;
            if (str4 != null && str4.toLowerCase().contains(str3.toLowerCase())) {
                return t2Var;
            }
        }
        return null;
    }

    public static t2 i(String str, String str2) {
        t2 t2Var;
        if (x8.K0(str)) {
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            return g(str);
        }
        u2 u2VarYa = m2.ya();
        u2VarYa.getClass();
        try {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(u2.n(z2.a(str)));
            sb6.append(" where (");
            sb6.append(z2.a(str));
            sb6.append(".filename = '");
            String str3 = "" + str;
            x8.n(str3);
            sb6.append(str3);
            sb6.append("' OR ");
            sb6.append(z2.a(str));
            sb6.append(".media_id = '");
            x8.n(str2);
            sb6.append(str2);
            sb6.append("')");
            Cursor cursorA = u2VarYa.f10016a.a(sb6.toString(), null, 2);
            if (cursorA == null) {
                return null;
            }
            if (cursorA.moveToFirst()) {
                t2Var = new t2();
                t2Var.a(cursorA);
            } else {
                t2Var = null;
            }
            cursorA.close();
            return t2Var;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VideoInfoStorage", e16, "getByFileName error[%s]", e16.toString());
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0074 A[EXC_TOP_SPLITTER, PHI: r4
  0x0074: PHI (r4v3 fo.d) = (r4v2 fo.d), (r4v4 fo.d) binds: [B:67:0x0072, B:56:0x003c] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x007e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean j(java.lang.String r8, com.tencent.mm.pointers.PInt r9, com.tencent.mm.pointers.PInt r10) {
        /*
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            r1 = 0
            java.lang.String r2 = "MicroMsg.VideoLogic"
            r3 = 0
            if (r0 == 0) goto L10
            java.lang.String r8 = "get media info but path is null"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r8, r1)
            return r3
        L10:
            r0 = 1
            java.lang.String r4 = com.tencent.mm.plugin.sight.base.SightVideoJNI.getSimpleMp4InfoVFS(r8)     // Catch: org.json.JSONException -> L37
            if (r4 != 0) goto L18
            return r3
        L18:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: org.json.JSONException -> L37
            r5.<init>(r4)     // Catch: org.json.JSONException -> L37
            java.lang.String r4 = "videoDuration"
            int r4 = r5.getInt(r4)     // Catch: org.json.JSONException -> L37
            long r6 = (long) r4     // Catch: org.json.JSONException -> L37
            int r4 = com.tencent.mm.sdk.platformtools.x8.W1(r6)     // Catch: org.json.JSONException -> L37
            r9.value = r4     // Catch: org.json.JSONException -> L37
            java.lang.String r4 = "videoBitrate"
            int r4 = r5.getInt(r4)     // Catch: org.json.JSONException -> L37
            int r4 = r4 / 1000
            r10.value = r4     // Catch: org.json.JSONException -> L37
            return r0
        L37:
            fo.d r4 = new fo.d     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            r4.<init>()     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L66
            r4.setDataSource(r8)     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L62
            r1 = 9
            java.lang.String r1 = r4.extractMetadata(r1)     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L62
            int r1 = com.tencent.mm.sdk.platformtools.x8.O(r1, r3)     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L62
            long r5 = (long) r1     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L62
            int r1 = com.tencent.mm.sdk.platformtools.x8.W1(r5)     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L62
            r9.value = r1     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L62
            r1 = 20
            java.lang.String r1 = r4.extractMetadata(r1)     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L62
            int r1 = com.tencent.mm.sdk.platformtools.x8.O(r1, r3)     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L62
            int r1 = r1 / 1000
            r10.value = r1     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L62
            goto L74
        L5f:
            r8 = move-exception
            r1 = r4
            goto L7c
        L62:
            r1 = move-exception
            goto L69
        L64:
            r8 = move-exception
            goto L7c
        L66:
            r3 = move-exception
            r4 = r1
            r1 = r3
        L69:
            java.lang.String r3 = "get video bitrate error. path %s"
            java.lang.Object[] r8 = new java.lang.Object[]{r8}     // Catch: java.lang.Throwable -> L5f
            com.tencent.mm.sdk.platformtools.m2.n(r2, r1, r3, r8)     // Catch: java.lang.Throwable -> L5f
            if (r4 == 0) goto L77
        L74:
            r4.release()     // Catch: java.io.IOException -> L77
        L77:
            int r8 = r10.value
            int r8 = r9.value
            return r0
        L7c:
            if (r1 == 0) goto L81
            r1.release()     // Catch: java.io.IOException -> L81
        L81:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: aw0.b3.j(java.lang.String, com.tencent.mm.pointers.PInt, com.tencent.mm.pointers.PInt):boolean");
    }

    public static int k(t2 t2Var) {
        long j16;
        long j17;
        t2 t2VarG;
        i8 i8VarCh = sn0.g0.ch(t2Var.h(), t2Var.f9977n);
        if (t2Var.f9969f == 0 || !v(i8VarCh)) {
            return 0;
        }
        if (x8.K0(t2Var.S) || (t2VarG = g(t2Var.S)) == null) {
            j16 = 0;
            j17 = 0;
        } else {
            j16 = t2VarG.f9968e;
            j17 = t2VarG.f9969f;
        }
        if (j17 == 0) {
            return 0;
        }
        return (int) ((j16 * 100) / j17);
    }

    public static int l(String str) {
        t2 t2VarG;
        if (x8.K0(str) || (t2VarG = g(str)) == null) {
            return 0;
        }
        return k(t2VarG);
    }

    public static int m(t2 t2Var) {
        long j16;
        long j17;
        t2 t2VarG;
        if (t2Var.f9969f == 0) {
            return 0;
        }
        if (!s() || x8.K0(t2Var.S) || (t2VarG = g(t2Var.S)) == null) {
            j16 = 0;
            j17 = 0;
        } else {
            j16 = t2VarG.f9967d;
            j17 = t2VarG.f9969f;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "cdntra getUploadProgress :" + t2Var.f9967d + " " + t2Var.f9969f + " origin offset = " + j16 + " origin total len = " + j17, null);
        return (int) (((t2Var.f9967d * 100) + (j16 * 100)) / (t2Var.f9969f + j17));
    }

    public static ArrayList n(String str) {
        ArrayList arrayList;
        Cursor cursorA;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        u2 u2VarYa = m2.ya();
        u2VarYa.getClass();
        rj.l lVar = u2.f10015c;
        ArrayList arrayList2 = (ArrayList) lVar.get(str);
        if (arrayList2 != null) {
            arrayList = new ArrayList(arrayList2);
        } else {
            try {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(u2.n("videoinfo2"));
                sb6.append(" where (videoinfo2.media_id = '");
                x8.n(str);
                sb6.append(str);
                sb6.append("')");
                cursorA = u2VarYa.f10016a.a(sb6.toString(), null, 2);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VideoInfoStorage", e16, "getByFileName error[%s]", e16.toString());
            }
            if (cursorA == null) {
                arrayList = null;
            } else {
                ArrayList arrayList3 = new ArrayList();
                while (cursorA.moveToNext()) {
                    t2 t2Var = new t2();
                    t2Var.a(cursorA);
                    arrayList3.add(t2Var);
                }
                lVar.put(str, arrayList3);
                cursorA.close();
                arrayList = new ArrayList(arrayList3);
            }
        }
        if (arrayList == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "getVideoInfoByMediaId return null", null);
            return null;
        }
        Collections.sort(arrayList, new b3$$a());
        return arrayList;
    }

    public static boolean o(String str, String str2, int i16, String str3, String str4, int i17, String str5, int i18, u26 u26Var, String str6, g73.a aVar, String str7, String str8) {
        return q(str, str2, i16, str3, str4, i17, str5, i18, u26Var, str6, aVar, str7, str8, false, -1L, null, "");
    }

    public static boolean p(String str, String str2, int i16, String str3, String str4, int i17, String str5, int i18, u26 u26Var, String str6, g73.a aVar, String str7, String str8, boolean z16) {
        return q(str, str2, i16, str3, str4, i17, str5, i18, u26Var, str6, aVar, str7, str8, z16, -1L, null, "");
    }

    public static boolean q(String str, String str2, int i16, String str3, String str4, int i17, String str5, int i18, u26 u26Var, String str6, g73.a aVar, String str7, String str8, boolean z16, long j16, mm6 mm6Var, String str9) {
        t2 t2Var = new t2();
        t2Var.f9961a = str;
        t2Var.f9976m = i16;
        t2Var.f9980q = str3;
        t2Var.f9982s = (String) rg0.j1.u().d().l(2, "");
        t2Var.f9973j = x8.i1();
        t2Var.f9974k = x8.i1();
        t2Var.f9986w = str5;
        t2Var.f9985v = str4;
        t2Var.E = u26Var;
        t2Var.F = str6;
        t2Var.l(aVar);
        t2Var.M = str7;
        t2Var.W = true;
        t2Var.N = str8 != null ? str8 : "";
        t2Var.X = true;
        if (!x8.K0(str2)) {
            t2Var.o(str2);
        }
        if (!x8.K0(str4)) {
            t2Var.f9983t = 1;
        }
        if (i17 > 0) {
            t2Var.f9983t = 1;
        }
        if (62 == i18) {
            t2Var.f9987x = 3;
        } else if (i17 > 0) {
            t2Var.f9987x = 2;
        } else {
            t2Var.f9987x = 1;
        }
        p53.t0 t0Var = (p53.t0) bv4.n0.c(p53.t0.class);
        v55.w wVar = v55.w.f378991s;
        String strCb = ((y40.b) t0Var).cb(null, wVar, str, false);
        i8 i8VarCh = sn0.g0.ch(str3, j16);
        if (z16 && i8VarCh != null && i8VarCh.V0() != null) {
            strCb = ((gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class))).da(i8VarCh, true);
            if (x8.K0(strCb)) {
                strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8VarCh, wVar, str, false);
            }
        }
        int iQ = u2.q(strCb);
        if (iQ <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "get Video size failed :" + str, null);
            return false;
        }
        t2Var.f9969f = iQ;
        String strLb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(i8VarCh, str, false);
        int iQ2 = u2.q(strLb);
        if (iQ2 <= 0 && !z16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "get Thumb size failed :" + strLb + " size:" + iQ2, null);
            return false;
        }
        t2Var.f9971h = iQ2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "init record file:" + str + " thumbsize:" + t2Var.f9971h + " videosize:" + t2Var.f9969f + " msgType:" + i18 + " forwardMsgId: " + aVar, null);
        t2Var.p(102);
        if (!z16 && j16 == -1) {
            i8 i8Var = new i8();
            i8Var.G1(t2Var.h());
            i8Var.setType(i18);
            i8Var.p1(1);
            if (!((gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class))).Fa()) {
                i8Var.m1(str);
            }
            i8Var.C1(1);
            i8Var.h1(g9.o(t2Var.h()));
            t2Var.f9977n = g9.x(i8Var);
            t2Var.n(i8Var.V0());
        }
        if (j16 != -1) {
            t2Var.f9977n = j16;
            t2Var.n(str3);
            t2Var.f9987x = 4;
        }
        t2Var.Q = mm6Var;
        if (!x8.K0(str9)) {
            t2Var.R = str9;
            t2Var.f9962a0 = true;
        }
        return m2.ya().v(t2Var, true);
    }

    public static boolean r(String str, int i16, String str2, String str3, int i17, g73.a aVar, mm6 mm6Var, String str4, int i18) {
        t2 t2Var = new t2();
        t2Var.f9961a = str;
        t2Var.f9976m = i16;
        t2Var.f9980q = str2;
        t2Var.f9982s = (String) rg0.j1.u().d().l(2, "");
        t2Var.f9973j = x8.i1();
        t2Var.f9974k = x8.i1();
        t2Var.f9986w = str3;
        t2Var.l(aVar);
        t2Var.R = str4;
        t2Var.f9962a0 = true;
        t2Var.Q = mm6Var;
        if (62 == i17) {
            t2Var.f9987x = 3;
        } else {
            t2Var.f9987x = 1;
        }
        if (((gb0.c1) ((dp4.o) bv4.n0.c(dp4.o.class))).aa()) {
            t2Var.f9969f = i18;
        } else {
            t2Var.f9969f = u2.q(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, str, false));
        }
        t2Var.f9971h = u2.q(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(null, str, false));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoLogic", "init record file:" + str + " thumbsize:" + t2Var.f9971h + " videosize:" + t2Var.f9969f + " msgType:" + i17 + " forwardMsgId: " + aVar, null);
        t2Var.p(102);
        i8 i8Var = new i8();
        i8Var.G1(t2Var.h());
        i8Var.setType(i17);
        i8Var.p1(1);
        if (!((gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class))).Fa()) {
            i8Var.m1(str);
        }
        i8Var.C1(1);
        i8Var.h1(g9.o(t2Var.h()));
        t2Var.f9977n = g9.x(i8Var);
        t2Var.n(i8Var.V0());
        return m2.ya().v(t2Var, true);
    }

    public static boolean s() {
        return qy1.d.g().c(new RepairerConfigMsgOriginVideoSend()) == 1;
    }

    public static boolean t() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_send_video_placeholder_enable, v55.y.RepairerConfig_Mv_SendOVideoPlaceHolder_Int, 0) == 1;
    }

    public static boolean u(i8 i8Var) {
        long j16;
        if (!v(i8Var)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VideoLogic", "not found origin file for msg " + i8Var.I0(), null);
            return false;
        }
        t2 t2VarG = g(i8Var.I0());
        if (t2VarG == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VideoLogic", "not found thumb video info for msg " + i8Var.I0(), null);
            return false;
        }
        if (x8.K0(t2VarG.S)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VideoLogic", "not found origin video info for msg " + i8Var.I0(), null);
            return false;
        }
        long jL = w6.l(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8Var, v55.w.f378990r, t2VarG.d(), false));
        t2 t2VarG2 = g(t2VarG.S);
        if (t2VarG2 != null) {
            j16 = t2VarG2.f9969f;
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VideoLogic", "not found origin video info for msg " + i8Var.I0(), null);
            j16 = 0L;
        }
        if (j16 != 0) {
            return jL >= j16;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VideoLogic", "not found origin video info for msg " + i8Var.I0() + " originFileSize: " + jL + " originTotalLen: " + j16, null);
        return false;
    }

    public static boolean v(i8 i8Var) {
        if (i8Var == null) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i8Var.I0());
        sb6.append(oa.b.ORIGIN);
        ((dp4.m) bv4.n0.c(dp4.m.class)).getClass();
        return w6.k(((gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class))).da(i8Var, true));
    }

    public static boolean w(i8 i8Var) {
        t2 t2VarG;
        if (i8Var == null || (t2VarG = g(i8Var.I0())) == null) {
            return false;
        }
        String strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, i8Var.I0(), false);
        return w6.k(strCb) && w6.l(strCb) >= ((long) t2VarG.f9969f);
    }

    public static boolean x(t2 t2Var) {
        if (t2Var == null || !t() || !s()) {
            return false;
        }
        int i16 = t2Var.f9972i;
        return i16 == 104 || i16 == 105;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0072 A[PHI: r8
  0x0072: PHI (r8v3 android.database.Cursor) = (r8v2 android.database.Cursor), (r8v6 android.database.Cursor) binds: [B:78:0x0070, B:71:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void y(java.lang.String r16, int r17, boolean r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aw0.b3.y(java.lang.String, int, boolean):void");
    }

    public static int z(long j16, String str, int i16) {
        if (x8.K0(str)) {
            return i16;
        }
        try {
            String[] strArrSplit = str.split("_");
            if (strArrSplit != null && strArrSplit.length == 2 && x8.U(strArrSplit[0], 0L) == j16) {
                return x8.O(strArrSplit[1], 0);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoLogic", "parseEnterVideoOpTips error: " + e16.toString(), null);
        }
        return i16;
    }
}
