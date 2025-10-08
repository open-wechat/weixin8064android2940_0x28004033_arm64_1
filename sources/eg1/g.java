package eg1;

import aw0.a3;
import aw0.b3;
import aw0.r2;
import aw0.t2;
import aw0.u2;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import dg1.i;
import dp4.m;
import gb0.i1;
import hb0.v0;
import java.util.Map;
import p53.t0;
import v55.w;
import wq4.gc;
import zf1.l;

/* loaded from: classes7.dex */
public class g implements i {
    @Override // dg1.i
    public boolean a(gc gcVar, i8 i8Var) {
        boolean z16;
        if (i8Var.C2()) {
            m2.j("MicroMsg.FastBackupItemVideo", "complementMediaFile, msg.isClean", null);
            return false;
        }
        String strI0 = i8Var.I0();
        String strCb = ((y40.b) ((t0) n0.c(t0.class))).cb(i8Var, w.f378991s, strI0, false);
        String strLb = ((y40.b) ((t0) n0.c(t0.class))).lb(i8Var, strI0, false);
        if (w6.l(strLb) == 0) {
            l.F(gcVar, 11, strLb);
            ((at1.a) ((mx.e) n0.c(mx.e.class))).Ia(strLb, i8Var.getType(), w6.q(strLb), null);
            z16 = true;
        } else {
            z16 = false;
        }
        String strX = l.x(gcVar, 10, null);
        String strX2 = l.x(gcVar, 17, "_hd");
        m2.j("MicroMsg.FastBackupItemVideo", "complementMediaFile, mediaID = " + strX + ", originMediaId = " + strX2, null);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(strI0);
        sb6.append(oa.b.ORIGIN);
        String string = sb6.toString();
        String strCb2 = ((y40.b) ((t0) n0.c(t0.class))).cb(i8Var, w.f378990r, string, false);
        ((i1) ((v0) n0.c(v0.class))).getClass();
        t2 t2VarG = b3.g(strI0);
        ((i1) ((v0) n0.c(v0.class))).getClass();
        t2 t2VarG2 = b3.g(string);
        if (w6.l(strCb2) != 0 || w6.l(strCb) != 0) {
            return z16;
        }
        if (t2VarG != null && strX != null) {
            w6.x(l.o(strX) + strX, strCb);
            ((at1.a) ((mx.e) n0.c(mx.e.class))).Ia(strCb, i8Var.getType(), w6.q(strCb), null);
        }
        if (t2VarG2 == null || strX2 == null) {
            return true;
        }
        w6.x(l.o(strX2) + strX2, strCb2);
        ((at1.a) ((mx.e) n0.c(mx.e.class))).Ia(strCb2, i8Var.getType(), w6.q(strCb2), null);
        return true;
    }

    @Override // dg1.i
    public int b(String str, gc gcVar, i8 i8Var, dg1.a aVar) {
        String strX;
        String strX2;
        StringBuilder sb6 = new StringBuilder();
        t2 t2Var = new t2();
        aVar.f211088f = t2Var;
        String str2 = gcVar.f399769f.f406577d;
        String str3 = gcVar.f399770g.f406577d;
        if (i8Var.J0() == 1) {
            str2 = str3;
        }
        t2Var.f9980q = str2;
        t2Var.f9973j = i8Var.getCreateTime();
        t2Var.f9965c = gcVar.f399782v;
        String str4 = gcVar.f399771h.f406577d;
        Map mapC = da.c(str4, "msg", null);
        if (mapC != null) {
            try {
                t2Var.f9969f = x8.O((String) mapC.get(".msg.videomsg.$length"), 0);
                t2Var.f9976m = x8.O((String) mapC.get(".msg.videomsg.$playlength"), 0);
                t2Var.f9982s = (String) mapC.get(".msg.videomsg.$fromusername");
                t2Var.f9983t = x8.O((String) mapC.get(".msg.videomsg.$type"), 0) == 44 ? 1 : 0;
                t2Var.f9986w = str4;
            } catch (Exception e16) {
                m2.e("MicroMsg.FastBackupItemVideo", "parsing voice msg xml failed", null);
                m2.n("MicroMsg.FastBackupItemVideo", e16, "", new Object[0]);
            }
        } else {
            m2.e("MicroMsg.FastBackupItemVideo", "videomsg paseXml failed:%s", gcVar.f399771h.f406577d);
            i8Var.g1(gcVar.f399771h.f406577d);
        }
        if (l.k(gcVar, 10) || l.k(gcVar, 12)) {
            t2Var.p(199);
        } else {
            t2Var.p(111);
        }
        String strH = t2Var.h();
        rj.l lVar = u2.f10015c;
        String strA = a3.a(strH);
        if (!((gb0.c) ((m) n0.c(m.class))).Fa()) {
            i8Var.m1(strA);
        }
        t2Var.f9961a = strA;
        if (i8Var.getType() != 62) {
            i8Var.setType(43);
        }
        i8Var.g1(r2.a(t2Var.e(), t2Var.f9975l, false));
        t2Var.f9974k = x8.i1();
        t2Var.f9978o = 0;
        String strLb = ((y40.b) ((t0) n0.c(t0.class))).lb(i8Var, strA, true);
        if (i8Var.getType() == 62) {
            l.F(gcVar, 13, strLb);
            strX = l.x(gcVar, 12, null);
            sb6.append(strLb);
            sb6.append(";");
            dg1.c.a(i8Var.P0(), sb6.toString());
            strX2 = null;
        } else {
            l.F(gcVar, 11, strLb);
            strX = l.x(gcVar, 10, null);
            strX2 = l.x(gcVar, 17, "_hd");
            sb6.append(strLb);
            sb6.append(";");
            dg1.c.a(i8Var.P0(), sb6.toString());
        }
        ((at1.a) ((mx.e) n0.c(mx.e.class))).Ia(strLb, i8Var.getType(), w6.q(strLb), null);
        m2.j("MicroMsg.FastBackupItemVideo", "recover, mediaID = " + strX + ", originMediaId = " + strX2, null);
        if (strX != null) {
            String str5 = l.o(strX) + strX;
            String strCb = ((y40.b) ((t0) n0.c(t0.class))).cb(i8Var, w.f378991s, strA, true);
            w6.x(str5, strCb);
            sb6.append(strCb);
            sb6.append(";");
            dg1.c.a(i8Var.P0(), sb6.toString());
            ((at1.a) ((mx.e) n0.c(mx.e.class))).Ia(strCb, i8Var.getType(), w6.q(strCb), null);
        }
        if (strX2 == null) {
            return 1;
        }
        String str6 = l.o(strX2) + strX2;
        String str7 = strA + oa.b.ORIGIN;
        t2 t2Var2 = new t2();
        aVar.f211089g = t2Var2;
        t2Var2.f9961a = str7;
        t2Var2.f9973j = i8Var.getCreateTime();
        t2Var2.f9974k = x8.i1();
        t2Var2.f9978o = 0;
        if (l.k(gcVar, 17)) {
            t2Var2.p(199);
        } else {
            t2Var2.p(111);
        }
        t2Var2.f9976m = t2Var.f9976m;
        t2Var2.f9969f = t2Var.f9969f;
        t2Var.o(str7);
        aVar.f211089g = t2Var2;
        String strCb2 = ((y40.b) ((t0) n0.c(t0.class))).cb(i8Var, w.f378990r, str7, true);
        w6.x(str6, strCb2);
        sb6.append(strCb2);
        sb6.append(";");
        dg1.c.a(i8Var.P0(), sb6.toString());
        ((at1.a) ((mx.e) n0.c(mx.e.class))).Ia(strCb2, i8Var.getType(), w6.q(strCb2), null);
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x017d  */
    @Override // dg1.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int c(wq4.gc r21, boolean r22, com.tencent.mm.storage.i8 r23, java.lang.String r24, java.util.LinkedList r25, boolean r26) throws org.xmlpull.v1.XmlPullParserException, java.lang.IllegalStateException, java.io.IOException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 931
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: eg1.g.c(wq4.gc, boolean, com.tencent.mm.storage.i8, java.lang.String, java.util.LinkedList, boolean):int");
    }
}
