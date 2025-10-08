package bf3;

import bv4.n0;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.modelimage.f0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.model.app.h0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.component.w3;
import com.tencent.mm.vfs.w6;
import d30.c0;
import iw1.d0;
import iw1.e0;
import jp1.s;
import nt0.j7;
import nt0.kc;
import p53.t0;
import r53.i3;
import rg0.j1;
import v55.t;
import v55.w;
import we3.n;
import wq4.lw;
import wq4.tb;
import wq4.ub;

/* loaded from: classes7.dex */
public abstract class i {
    public static int a(int i16) {
        switch (i16) {
            case 1:
            case 4:
            case 5:
            case 6:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 7:
                return 4;
            default:
                return 0;
        }
    }

    public static long b(double d16) {
        if (d16 >= 0.7d) {
            return 50L;
        }
        return d16 < 0.3d ? 30L : 40L;
    }

    public static final void c(int i16, long j16, int i17, ub ubVar) {
        long jRound;
        int i18;
        if (((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_mmc2c_img_auto_download_report_flag, false)) {
            String strC = w4.c(a3.f181960a);
            int i19 = d3.E4(ubVar.f411452e) ? 1 : 2;
            int i26 = ze3.a.c(ubVar.f411452e) ? 1 : 2;
            int iAa = i19 == 1 ? ((hw.a) ((iw.i) n0.c(iw.i.class))).aa(ubVar.f411452e) : 1;
            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(ubVar.f411452e, true);
            int i27 = i19 == 1 ? d3VarN.u2() ? 3 : 4 : d3VarN.w2() ? 1 : 2;
            int i28 = ((u1) ((i3) j1.s(i3.class))).ga().M(ubVar.f411452e) ? 1 : 2;
            long jRound2 = Math.round(ubVar.f411462r * 100.0d);
            n nVar = (n) n0.c(n.class);
            nVar.requireAccountInitialized();
            lw lwVarB = nVar.f391483t.b(ubVar.f411452e);
            if (lwVarB != null) {
                jRound = Math.round(lwVarB.f404473i * 100.0d);
                i18 = lwVarB.f404474m;
            } else {
                jRound = 0;
                i18 = -1;
            }
            String str = String.format("%d,%d,%d,%s,%d,%d,%d,%d,%d,%d,%d,%d,%s,%d,%d,%d,%d,%s,%d,%s,%s", Long.valueOf(ubVar.f411451d), Integer.valueOf(i16), Long.valueOf(j16), strC, Integer.valueOf(ubVar.f411456i), Integer.valueOf(i17), Long.valueOf(kc.c() - ubVar.f411455h), 0, Integer.valueOf(ubVar.f411460p), Long.valueOf(ubVar.f411459o), Integer.valueOf(i19), Integer.valueOf(i26), ubVar.f411452e, Integer.valueOf(iAa), Integer.valueOf(i27), Integer.valueOf(i28), Long.valueOf(jRound2), ubVar.f411453f, Integer.valueOf(ubVar.f411463s), Long.valueOf(jRound), Integer.valueOf(i18));
            m2.j("MicroMsg.Priority.PriorityReportLogic", "report16308Img %s", str);
            ql3.f.INSTANCE.kvStat(16308, str);
        }
    }

    public static final void d(int i16, long j16, int i17, tb tbVar) {
        long jRound;
        int i18;
        if (((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_mmc2c_file_auto_download_report_flag, false)) {
            String strC = w4.c(a3.f181960a);
            int i19 = d3.E4(tbVar.f410630e) ? 1 : 2;
            int i26 = ze3.a.c(tbVar.f410630e) ? 1 : 2;
            int iAa = i19 == 1 ? ((hw.a) ((iw.i) n0.c(iw.i.class))).aa(tbVar.f410630e) : 1;
            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(tbVar.f410630e, true);
            int i27 = i19 == 1 ? d3VarN.u2() ? 3 : 4 : d3VarN.w2() ? 1 : 2;
            int i28 = ((u1) ((i3) j1.s(i3.class))).ga().M(tbVar.f410630e) ? 1 : 2;
            long jRound2 = Math.round(tbVar.f410641s * 100.0d);
            n nVar = (n) n0.c(n.class);
            nVar.requireAccountInitialized();
            lw lwVarB = nVar.f391483t.b(tbVar.f410630e);
            if (lwVarB != null) {
                jRound = Math.round(lwVarB.f404473i * 100.0d);
                i18 = lwVarB.f404474m;
            } else {
                jRound = 0;
                i18 = -1;
            }
            String str = String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", Long.valueOf(tbVar.f410637o), Integer.valueOf(i16), strC, Integer.valueOf(tbVar.f410634i), Integer.valueOf(i17), Long.valueOf(kc.c() - tbVar.f410633h), Long.valueOf(tbVar.f410638p), tbVar.f410639q, Integer.valueOf(i19), Integer.valueOf(i26), tbVar.f410630e, Integer.valueOf(iAa), Integer.valueOf(i27), Integer.valueOf(i28), Long.valueOf(jRound2), Integer.valueOf(tbVar.f410642t), tbVar.f410631f, Long.valueOf(j16), Integer.valueOf(tbVar.f410632g), tbVar.f410629d, Long.valueOf(jRound), Integer.valueOf(i18), tbVar.f410643u);
            m2.j("MicroMsg.Priority.PriorityReportLogic", "report18569File %s", str);
            ql3.f.INSTANCE.kvStat(18569, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e(com.tencent.mm.storage.i8 r13) {
        /*
            long r0 = r13.P0()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r1 = 4
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r2}
            java.lang.String r2 = "%s_%s"
            java.lang.String r0 = java.lang.String.format(r2, r0)
            java.lang.Class<we3.n> r2 = we3.n.class
            bv4.m r2 = bv4.n0.c(r2)
            we3.n r2 = (we3.n) r2
            r2.requireAccountInitialized()
            jf3.b r2 = r2.A
            jf3.a r0 = r2.M3(r0)
            java.lang.String r2 = r13.V0()
            boolean r2 = com.tencent.mm.storage.d3.E4(r2)
            if (r2 == 0) goto L41
            int r2 = r13.J0()
            if (r2 != 0) goto L41
            java.lang.String r2 = r13.j()
            java.lang.String r2 = nt0.g9.u(r2)
            goto L45
        L41:
            java.lang.String r2 = r13.j()
        L45:
            rn0.q r2 = rn0.q.u(r2)
            r3 = 1
            if (r2 == 0) goto L7d
            java.lang.Class<ds.q0> r4 = ds.q0.class
            bv4.m r4 = bv4.n0.c(r4)
            ds.q0 r4 = (ds.q0) r4
            cs.q0 r4 = (cs.q0) r4
            ds.g0 r4 = r4.aa()
            java.lang.String r2 = r2.f347459o
            com.tencent.mm.pluginsdk.model.app.e r4 = (com.tencent.mm.pluginsdk.model.app.e) r4
            com.tencent.mm.pluginsdk.model.app.d r2 = r4.O0(r2)
            if (r2 == 0) goto L7d
            com.tencent.mm.vfs.r6 r4 = new com.tencent.mm.vfs.r6
            java.lang.String r5 = r2.field_fileFullPath
            r4.<init>(r5)
            boolean r5 = r4.m()
            if (r5 == 0) goto L7d
            long r4 = r4.z()
            long r6 = r2.field_totalLen
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 != 0) goto L7d
            r2 = 3
            goto L7e
        L7d:
            r2 = r3
        L7e:
            if (r0 == 0) goto L8f
            int r0 = r0.P0()
            int r0 = a(r0)
            if (r2 != r3) goto L8e
            r3 = 2
            if (r0 == r3) goto L8e
            r2 = r3
        L8e:
            r3 = r0
        L8f:
            java.lang.Class<hs.y> r0 = hs.y.class
            bv4.m r0 = bv4.n0.c(r0)
            hs.y r0 = (hs.y) r0
            r4 = 0
            gs.e r0 = (gs.e) r0
            int r0 = r0.Fa(r13, r4)
            if (r0 != r1) goto La2
            r2 = r1
            goto La3
        La2:
            r1 = r3
        La3:
            java.lang.Class<jp1.s> r0 = jp1.s.class
            bv4.m r0 = bv4.n0.c(r0)
            jp1.s r0 = (jp1.s) r0
            long r4 = r13.P0()
            java.lang.String r6 = r13.G0()
            long r7 = (long) r1
            long r9 = (long) r2
            long r11 = r13.getCreateTime()
            r3 = r0
            bf3.e r3 = (bf3.e) r3
            r3.aa(r4, r6, r7, r9, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: bf3.i.e(com.tencent.mm.storage.i8):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void f(com.tencent.mm.storage.i8 r17, boolean r18) {
        /*
            java.lang.Class<we3.n> r0 = we3.n.class
            bv4.m r0 = bv4.n0.c(r0)
            we3.n r0 = (we3.n) r0
            r0.requireAccountInitialized()
            com.tencent.mm.plugin.priority.model.c2c.img.e r0 = r0.f391478o
            long r1 = r17.getMsgId()
            wq4.ub r0 = r0.c(r1)
            if (r0 == 0) goto Lc7
            ff3.i r1 = ff3.k.f228714a
            java.lang.String r2 = r17.V0()
            r3 = 1
            int r2 = r1.c(r3, r2)
            if (r2 == 0) goto L26
            goto Lc7
        L26:
            java.lang.Class<d30.c0> r2 = d30.c0.class
            bv4.m r2 = bv4.n0.c(r2)
            d30.c0 r2 = (d30.c0) r2
            c30.i r2 = (c30.i) r2
            r2.getClass()
            com.tencent.mm.modelimage.o0 r2 = com.tencent.mm.modelimage.c2.ya()
            java.lang.String r4 = r0.f411452e
            long r5 = r0.f411459o
            com.tencent.mm.modelimage.e0 r2 = r2.N2(r4, r5)
            int r4 = r0.f411457m
            int r4 = a(r4)
            boolean r5 = r2.k()
            r6 = 0
            if (r5 == 0) goto La7
            boolean r5 = r2.j()
            if (r5 == 0) goto La1
            java.lang.Class<d30.d0> r5 = d30.d0.class
            bv4.m r5 = bv4.n0.c(r5)
            d30.d0 r5 = (d30.d0) r5
            c30.i r5 = (c30.i) r5
            r5.getClass()
            com.tencent.mm.modelimage.e0 r2 = com.tencent.mm.modelimage.f0.d(r2)
            java.lang.Class<p53.t0> r5 = p53.t0.class
            bv4.m r5 = bv4.n0.c(r5)
            p53.t0 r5 = (p53.t0) r5
            v55.w r9 = v55.w.f378982g
            java.lang.String r10 = r2.f66880e
            java.lang.String r11 = ""
            java.lang.String r12 = ""
            r7 = r5
            y40.b r7 = (y40.b) r7
            r8 = r17
            java.lang.String r5 = r7.Ba(r8, r9, r10, r11, r12)
            long r7 = r2.f66876a
            r9 = 0
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 <= 0) goto La1
            boolean r2 = r2.k()
            if (r2 == 0) goto La1
            boolean r2 = com.tencent.mm.vfs.w6.k(r5)
            if (r2 == 0) goto La1
            java.lang.String r2 = r17.V0()
            r4 = 2
            int r1 = r1.c(r4, r2)
            if (r1 == 0) goto L9f
            g(r17, r18)
            goto Lca
        L9f:
            r6 = r3
            goto La2
        La1:
            r3 = r4
        La2:
            r1 = 3
            r4 = r3
            r13 = r6
            r3 = r1
            goto La8
        La7:
            r13 = r6
        La8:
            int r1 = r0.f411457m
            r2 = 4
            if (r1 != r2) goto Lae
            r3 = r2
        Lae:
            java.lang.Class<jp1.s> r1 = jp1.s.class
            bv4.m r1 = bv4.n0.c(r1)
            jp1.s r1 = (jp1.s) r1
            long r6 = r0.f411459o
            java.lang.String r8 = r0.f411452e
            long r9 = (long) r4
            long r11 = (long) r3
            long r14 = r0.f411455h
            r5 = r1
            bf3.e r5 = (bf3.e) r5
            r16 = r18
            r5.fa(r6, r8, r9, r11, r13, r14, r16)
            goto Lca
        Lc7:
            g(r17, r18)
        Lca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: bf3.i.f(com.tencent.mm.storage.i8, boolean):void");
    }

    public static void g(i8 i8Var, boolean z16) {
        int i16;
        boolean z17;
        ((c30.i) ((c0) n0.c(c0.class))).getClass();
        com.tencent.mm.modelimage.e0 e0VarN2 = c2.ya().N2(i8Var.G0(), i8Var.P0());
        int i17 = 1;
        String str = String.format("%s_%s", Long.valueOf(i8Var.P0()), 1);
        n nVar = (n) n0.c(n.class);
        nVar.requireAccountInitialized();
        nVar.A.N3(str);
        boolean z18 = false;
        if (e0VarN2.k()) {
            if (e0VarN2.j()) {
                ((c30.i) ((d30.d0) n0.c(d30.d0.class))).getClass();
                com.tencent.mm.modelimage.e0 e0VarD = f0.d(e0VarN2);
                String strBa = ((y40.b) ((t0) n0.c(t0.class))).Ba(i8Var, w.f378982g, e0VarD.f66880e, "", "");
                if (e0VarD.f66876a > 0 && e0VarD.k() && w6.k(strBa)) {
                    str = String.format("%s_%s", Long.valueOf(i8Var.P0()), 2);
                    z18 = true;
                }
            }
            i16 = 1;
            z17 = z18;
            i17 = 3;
        } else {
            String strBa2 = ((y40.b) ((t0) n0.c(t0.class))).Ba(i8Var, t.f378974a.d(e0VarN2.l()), e0VarN2.f66880e, "", "");
            ((h0) ((j7) n0.c(j7.class))).getClass();
            if (((w3.c(i8Var) > (kc.a() - i8Var.getCreateTime()) ? 1 : (w3.c(i8Var) == (kc.a() - i8Var.getCreateTime()) ? 0 : -1)) < 0) && (x8.K0(strBa2) || !w6.k(strBa2))) {
                z17 = false;
                i16 = 4;
                i17 = 4;
            } else {
                i16 = 1;
                z17 = false;
            }
        }
        n nVar2 = (n) n0.c(n.class);
        nVar2.requireAccountInitialized();
        jf3.a aVarM3 = nVar2.A.M3(str);
        if (aVarM3 != null) {
            n nVar3 = (n) n0.c(n.class);
            nVar3.requireAccountInitialized();
            nVar3.A.N3(str);
            int iA = aVarM3.Q0() == aVarM3.Q0() ? a(aVarM3.P0()) : 2;
            int i18 = iA != 4 ? i17 : 4;
            if (i18 == 3 && iA != 3) {
                n nVar4 = (n) n0.c(n.class);
                nVar4.requireAccountInitialized();
                nVar4.A.P3(str, 5);
            }
            i16 = iA;
            i17 = i18;
        }
        ((e) ((s) n0.c(s.class))).fa(i8Var.P0(), i8Var.G0(), i16, i17, z17, i8Var.getCreateTime(), z16);
    }

    public static void h(ub ubVar, i8 i8Var) {
        ((e) ((s) n0.c(s.class))).ma(1L, ubVar.f411459o, ubVar.f411452e, b(ubVar.f411462r), ff3.k.f228714a.f(i8Var.G).f228709b, r1.f228710c, i8Var.getCreateTime());
    }
}
