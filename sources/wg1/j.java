package wg1;

import aw0.h3;
import aw0.t2;
import aw0.u2;
import bv4.m;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.wechat.aff.affroam.u1;
import gf5.c0;
import gf5.d0;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import p53.t0;
import v55.w;
import yg1.n;

/* loaded from: classes7.dex */
public final class j implements b {
    @Override // wg1.b
    public vg1.h a(long j16, i8 msg, a backupExtraInfo) {
        String str;
        boolean z16;
        boolean z17;
        String xml;
        o.g(msg, "msg");
        o.g(backupExtraInfo, "backupExtraInfo");
        d0 d0Var = new d0();
        d0Var.f239124d = msg.getType();
        d0Var.f239125e = msg.G0();
        d0Var.f239126f = msg.Y0();
        String strJ = msg.j();
        if (strJ == null) {
            strJ = "";
        }
        d0Var.f239127g = strJ;
        d0Var.f239128h = msg.getCreateTime();
        String str2 = msg.G;
        if (str2 == null) {
            str2 = "";
        }
        d0Var.f239129i = str2;
        d0Var.f239130m = msg.P0();
        d0Var.f239131n = msg.L0();
        c0 c0Var = new c0();
        c0Var.f238737d = msg.P0();
        m mVarC = n0.c(t0.class);
        o.f(mVarC, "getService(...)");
        String strG5 = t0.G5((t0) mVarC, msg, w.f378991s, msg.I0(), false, 8, null);
        t2 t2VarC = ig1.e.c(msg.I0());
        if (t2VarC == null) {
            m2.s("MicroMsg.RoamBackupItemVideo", "Get (%s, %s, %s) video info return null.", msg.V0(), Long.valueOf(msg.P0()), msg.I0());
        }
        String strH = h(msg, t2VarC);
        if (x8.K0(strH)) {
            str = "";
        } else {
            m mVarC2 = n0.c(t0.class);
            o.f(mVarC2, "getService(...)");
            String strG52 = t0.G5((t0) mVarC2, msg, w.f378990r, msg.I0(), false, 8, null);
            t2 t2VarC2 = ig1.e.c(strH);
            if (t2VarC2 != null) {
                int i16 = t2VarC2.f9972i;
            }
            str = strG52;
        }
        m mVarC3 = n0.c(t0.class);
        o.f(mVarC3, "getService(...)");
        String strE9 = t0.E9((t0) mVarC3, msg, msg.I0(), false, 4, null);
        r6 r6Var = new r6(strE9);
        int iZ = r6Var.m() ? (int) r6Var.z() : 0;
        boolean z18 = msg.getType() == 62;
        oh5.o oVar = z18 ? new oh5.o(13, 12, -1) : new oh5.o(11, 10, 17);
        vg1.d dVar = vg1.d.f381511a;
        u1 u1Var = vg1.d.f381512b;
        String strG = u1Var.g(msg.P0());
        Object obj = oVar.f319915d;
        if (iZ != 0) {
            o.d(strG);
            vg1.i.a(c0Var, strG, ((Number) obj).intValue(), strE9, d0Var);
        } else {
            o.d(strG);
            vg1.i.a(c0Var, strG, ((Number) obj).intValue(), "", d0Var);
        }
        String strF = u1Var.f(msg.P0());
        boolean z19 = backupExtraInfo.f391893b;
        Object obj2 = oVar.f319916e;
        if (z19 || w6.l(strG5) <= 0) {
            o.d(strF);
            vg1.i.a(c0Var, strF, ((Number) obj2).intValue(), "", d0Var);
            z16 = false;
        } else {
            o.d(strF);
            vg1.i.a(c0Var, strF, ((Number) obj2).intValue(), strG5, d0Var);
            z16 = true;
        }
        t2 t2VarC3 = ig1.e.c(msg.I0());
        if (t2VarC3 == null || x8.K0(msg.j())) {
            xml = null;
        } else {
            String strE = ig1.e.h(msg.V0()) ? t2VarC3.e() : msg.G0();
            try {
                ao4.b bVar = new ao4.b();
                if (!x8.K0(t2VarC3.g())) {
                    String strG2 = t2VarC3.g();
                    o.f(strG2, "getRecvXml(...)");
                    bVar.fromXml(strG2);
                }
                ao4.a aVarK = bVar.k();
                aVarK.set(aVarK.f8312d + 10, Integer.valueOf(t2VarC3.f9976m));
                ao4.a aVarK2 = bVar.k();
                aVarK2.set(aVarK2.f8312d + 8, Integer.valueOf(t2VarC3.f9969f));
                bVar.k().k(msg.getType());
                if (!x8.K0(strE)) {
                    ao4.a aVarK3 = bVar.k();
                    aVarK3.set(aVarK3.f8312d + 17, strE);
                }
                ao4.a aVarK4 = bVar.k();
                aVarK4.set(aVarK4.f8312d + 18, t2VarC3.A);
                xml = bVar.toXml();
            } catch (Exception e16) {
                z17 = false;
                m2.n("MicroMsg.RoamBackupItemVideo", e16, "packet video xml error", new Object[0]);
                xml = null;
            }
        }
        z17 = false;
        if (xml == null) {
            n nVar = n.f436613a;
            String strV0 = msg.V0();
            o.f(strV0, "getTalker(...)");
            nVar.g("Backup", j16, strV0, yg1.e.f436590e, nVar.d(msg));
            return null;
        }
        d0Var.f239127g = xml;
        h3 h3VarD = h3.f9767h.d(xml);
        if (h3VarD != null && !x8.K0(h3VarD.f9773d)) {
            z17 = true;
        }
        if (z17 && !z18) {
            vg1.d dVar2 = vg1.d.f381511a;
            String strE2 = vg1.d.f381512b.e(msg.P0());
            Object obj3 = oVar.f319917f;
            if (z19 || !z16 || w6.l(str) <= 0) {
                o.d(strE2);
                vg1.i.a(c0Var, strE2, ((Number) obj3).intValue(), "", d0Var);
            } else {
                o.d(strE2);
                vg1.i.a(c0Var, strE2, ((Number) obj3).intValue(), str, d0Var);
            }
        }
        return new vg1.h(d0Var, c0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x014e A[PHI: r17
  0x014e: PHI (r17v3 java.lang.String) = (r17v1 java.lang.String), (r17v4 java.lang.String) binds: [B:37:0x014c, B:42:0x0159] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01ad  */
    @Override // wg1.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(com.tencent.mm.storage.i8 r26, gf5.d0 r27, gf5.c0 r28, vg1.c r29) {
        /*
            Method dump skipped, instructions count: 815
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wg1.j.b(com.tencent.mm.storage.i8, gf5.d0, gf5.c0, vg1.c):boolean");
    }

    @Override // wg1.b
    public boolean c(i8 msg, long j16) {
        o.g(msg, "msg");
        m mVarC = n0.c(t0.class);
        o.f(mVarC, "getService(...)");
        String strG5 = t0.G5((t0) mVarC, msg, w.f378991s, msg.I0(), false, 8, null);
        if (w6.m(strG5) >= j16) {
            vg1.i.b("MicroMsg.RoamBackupItemVideo", msg, "video", strG5);
            return true;
        }
        t2 t2VarC = ig1.e.c(msg.I0());
        boolean z16 = msg.getType() == 62;
        String strH = h(msg, t2VarC);
        if (!x8.K0(strH)) {
            m mVarC2 = n0.c(t0.class);
            o.f(mVarC2, "getService(...)");
            String strG52 = t0.G5((t0) mVarC2, msg, w.f378990r, strH, false, 8, null);
            if (!z16 && w6.m(strG52) >= j16) {
                vg1.i.b("MicroMsg.RoamBackupItemVideo", msg, "originVideo", strG52);
                return true;
            }
        }
        return false;
    }

    @Override // wg1.b
    public boolean d(d0 msgItem, c0 c0Var, i8 msgInfo) {
        c0 mediaInfo = c0Var;
        o.g(msgItem, "msgItem");
        o.g(mediaInfo, "mediaInfo");
        o.g(msgInfo, "msgInfo");
        String strI0 = msgInfo.I0();
        LinkedList linkedList = mediaInfo.f238739f;
        o.f(linkedList, "getMediaType(...)");
        boolean z16 = false;
        int i16 = 0;
        for (Object obj : linkedList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            Integer num = (Integer) obj;
            boolean z17 = (num != null && num.intValue() == 13) || (num != null && num.intValue() == 11);
            LinkedList linkedList2 = mediaInfo.f238740g;
            if (z17) {
                String strLb = ((y40.b) ((t0) n0.c(t0.class))).lb(msgInfo, strI0, false);
                if (w6.l(strLb) == 0) {
                    Object obj2 = linkedList2.get(i16);
                    o.f(obj2, "get(...)");
                    e((String) obj2, strLb, "MicroMsg.RoamBackupItemVideo", Integer.valueOf(msgInfo.getType()));
                    z16 = true;
                }
            } else if ((num != null && num.intValue() == 12) || (num != null && num.intValue() == 10)) {
                t2 t2VarC = ig1.e.c(msgInfo.I0());
                if (t2VarC != null) {
                    String strCb = ((y40.b) ((t0) n0.c(t0.class))).cb(msgInfo, w.f378991s, strI0, false);
                    if (w6.l(strCb) == 0) {
                        Object obj3 = linkedList2.get(i16);
                        o.f(obj3, "get(...)");
                        if (e((String) obj3, strCb, "MicroMsg.RoamBackupItemVideo", Integer.valueOf(msgInfo.getType()))) {
                            if (w6.l(strCb) >= t2VarC.f9969f) {
                                t2VarC.p(199);
                            } else {
                                t2VarC.p(111);
                            }
                            u2 u2VarH = ig1.f.f().e().h();
                            o.f(u2VarH, "getVideoInfoStg(...)");
                            u2VarH.A(t2VarC);
                        }
                        z16 = true;
                    }
                }
            } else if (num != null && num.intValue() == 17) {
                String str = strI0 + oa.b.ORIGIN;
                t2 t2VarC2 = ig1.e.c(str);
                if (t2VarC2 != null) {
                    String strCb2 = ((y40.b) ((t0) n0.c(t0.class))).cb(msgInfo, w.f378990r, str, false);
                    if (w6.l(strCb2) == 0) {
                        Object obj4 = linkedList2.get(i16);
                        o.f(obj4, "get(...)");
                        if (e((String) obj4, strCb2, "MicroMsg.RoamBackupItemVideo", Integer.valueOf(msgInfo.getType()))) {
                            if (w6.l(strCb2) >= t2VarC2.f9969f) {
                                t2VarC2.p(199);
                            } else {
                                t2VarC2.p(113);
                            }
                            u2 u2VarH2 = ig1.f.f().e().h();
                            o.f(u2VarH2, "getVideoInfoStg(...)");
                            u2VarH2.A(t2VarC2);
                        }
                        z16 = true;
                    }
                }
            }
            mediaInfo = c0Var;
            i16 = i17;
        }
        return z16;
    }

    @Override // wg1.b
    public long g(i8 msg, String mediaId, int i16) {
        o.g(msg, "msg");
        o.g(mediaId, "mediaId");
        if (i16 == 17) {
            if (msg.getType() == 62) {
                return 0L;
            }
            m mVarC = n0.c(t0.class);
            o.f(mVarC, "getService(...)");
            return w6.l(t0.G5((t0) mVarC, msg, w.f378991s, msg.I0(), false, 8, null));
        }
        switch (i16) {
            case 10:
            case 12:
                m mVarC2 = n0.c(t0.class);
                o.f(mVarC2, "getService(...)");
                return w6.l(t0.G5((t0) mVarC2, msg, w.f378991s, msg.I0(), false, 8, null));
            case 11:
            case 13:
                m mVarC3 = n0.c(t0.class);
                o.f(mVarC3, "getService(...)");
                return w6.l(t0.E9((t0) mVarC3, msg, msg.I0(), false, 4, null));
            default:
                return 0L;
        }
    }

    public final String h(i8 i8Var, t2 t2Var) {
        if (t2Var != null) {
            String str = t2Var.S;
            return str == null ? "" : str;
        }
        return i8Var.I0() + oa.b.ORIGIN;
    }
}
