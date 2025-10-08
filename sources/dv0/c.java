package dv0;

import bu0.x2;
import com.tencent.mm.autogen.events.QMessageOperationEvent;
import com.tencent.mm.autogen.events.RollbackTencentNewsEvent;
import com.tencent.mm.autogen.events.SilenceNotifyEvent;
import com.tencent.mm.autogen.events.TMessageOperationEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e9;
import com.tencent.mm.storage.g9;
import com.tencent.mm.storage.h9;
import com.tencent.mm.storage.o3;
import nt0.n8;
import r53.g4;
import r53.i3;
import r53.j4;
import wq4.b20;
import wq4.cj6;
import wq4.de4;
import wq4.h66;
import wq4.i70;
import wq4.id4;
import wq4.kq3;
import wq4.lc4;
import wq4.ml4;
import wq4.oc4;
import wq4.pi4;
import wq4.pw2;
import wq4.s35;
import wq4.sm5;

/* loaded from: classes7.dex */
public class c implements g4 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // r53.g4
    public void a(Object obj, b20 b20Var, int i16, byte[] bArr, boolean z16, ml4 ml4Var, j4 j4Var) throws InterruptedException {
        String str;
        byte b16;
        int i17 = b20Var.f395256d;
        if (i17 == 13) {
            id4 id4Var = (id4) new id4().parseFrom(bArr);
            if (1 != id4Var.f401492e) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BigBallOfMudSyncExtension", "unknown micro blog type:" + id4Var.f401492e, null);
            }
            s53.j0 j0VarZ = n8.b().z();
            String strG = yy0.j1.g(id4Var.f401491d);
            boolean z17 = id4Var.f401494g == 1 ? 1 : 0;
            byte b17 = id4Var.f401493f == 1;
            h9 h9Var = (h9) j0VarZ;
            h9Var.getClass();
            if (x8.K0(strG)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RoleStorage", "insert role info failed: empty user", null);
                return;
            }
            g9 g9VarQ0 = h9Var.q0(strG);
            if (g9VarQ0 == null) {
                h9Var.t0(new g9(strG, z17, true, 2));
                return;
            }
            if (z17 != 0) {
                g9VarQ0.f183414d |= z17;
            } else {
                g9VarQ0.f183414d &= -2;
            }
            if (b17 == true) {
                g9VarQ0.f183414d |= b17 == true ? 2 : 0;
            } else {
                g9VarQ0.f183414d &= -3;
            }
            g9VarQ0.f183411a = 4;
            h9Var.G0(g9VarQ0);
            return;
        }
        if (i17 == 15) {
            oc4 oc4Var = (oc4) new oc4().parseFrom(bArr);
            if (oc4Var == null) {
                return;
            }
            String strG2 = yy0.j1.g(oc4Var.f406449d);
            d3 d3VarN = ((o3) n8.b().r()).n(strG2, true);
            d3VarN.c2(strG2);
            d3VarN.U1(yy0.j1.g(oc4Var.f406450e));
            d3VarN.W1(yy0.j1.g(oc4Var.f406451f));
            d3VarN.X1(yy0.j1.g(oc4Var.f406452g));
            d3VarN.g3(oc4Var.f406453h);
            d3VarN.y1(yy0.j1.g(oc4Var.f406456n));
            d3VarN.A1(yy0.j1.g(oc4Var.f406458p));
            d3VarN.C1(yy0.j1.g(oc4Var.f406457o));
            d3VarN.P2(oc4Var.f406459q);
            com.tencent.mm.modelavatar.q0 q0Var = new com.tencent.mm.modelavatar.q0();
            q0Var.f66418i = -1;
            q0Var.f66410a = d3VarN.h1();
            q0Var.f66413d = oc4Var.I;
            q0Var.f66414e = oc4Var.H;
            q0Var.f66415f = 1;
            int i18 = oc4Var.f406455m;
            if (i18 == 3 || i18 == 4) {
                d3VarN.W2(i18);
                q0Var.f66411b = oc4Var.f406455m;
                ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                com.tencent.mm.modelavatar.b1.ma().x0(q0Var);
            } else if (i18 == 2) {
                d3VarN.W2(3);
                q0Var.f66411b = 3;
                d3VarN.W2(3);
                if (nt0.w1.s().equals(d3VarN.h1())) {
                    ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                    com.tencent.mm.modelavatar.b1.ma().x0(q0Var);
                } else {
                    ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                    com.tencent.mm.modelavatar.b1.aa().k(d3VarN.h1(), q0Var);
                }
            }
            ((o3) n8.b().r()).l0(d3VarN);
            vj.o oVarG1 = x2.Ka().g1(d3VarN.h1());
            oVarG1.field_username = d3VarN.h1();
            oVarG1.field_brandList = oc4Var.f406448J;
            i70 i70Var = oc4Var.K;
            if (i70Var != null) {
                oVarG1.field_brandFlag = i70Var.f401386d;
                oVarG1.field_brandInfo = i70Var.f401388f;
                oVarG1.field_brandIconURL = i70Var.f401389g;
                String str2 = i70Var.f401387e;
                oVarG1.field_extInfo = str2;
                oVarG1.field_attrSyncVersion = null;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BigBallOfMudSyncExtension", "update extInfo=%s", str2);
            }
            if (x2.Ka().replace(oVarG1)) {
                return;
            }
            x2.Ka().insert(oVarG1);
            return;
        }
        if (i17 == 33) {
            lc4 lc4Var = (lc4) new lc4().parseFrom(bArr);
            nh5.a.g(null, lc4Var != null);
            String str3 = lc4Var.f403952d;
            boolean z18 = x8.f182599a;
            nh5.a.g(null, (str3 != null ? str3 : "").length() > 0);
            d3 d3Var = new d3();
            d3Var.c2(lc4Var.f403952d);
            d3Var.setType(lc4Var.f403953e);
            d3Var.g3(lc4Var.f403954f);
            d3Var.d3(e9.q(lc4Var.f403960o, lc4Var.f403956h, lc4Var.f403955g));
            d3Var.h3(lc4Var.f403957i);
            com.tencent.mm.modelavatar.q0 q0Var2 = new com.tencent.mm.modelavatar.q0();
            q0Var2.f66418i = -1;
            q0Var2.f66410a = lc4Var.f403952d;
            q0Var2.f66413d = lc4Var.f403962q;
            q0Var2.f66414e = lc4Var.f403961p;
            int i19 = lc4Var.f403958m;
            q0Var2.f66415f = lc4Var.f403959n != 0 ? 1 : 0;
            if (i19 == 3 || i19 == 4) {
                d3Var.W2(i19);
                q0Var2.f66411b = lc4Var.f403958m;
                ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                com.tencent.mm.modelavatar.b1.ma().x0(q0Var2);
            } else if (i19 == 2) {
                d3Var.W2(3);
                q0Var2.f66411b = 3;
                ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                com.tencent.mm.modelavatar.b1.aa().k(lc4Var.f403952d, q0Var2);
            } else {
                d3Var.W2(3);
                q0Var2.f66411b = 3;
                ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                com.tencent.mm.modelavatar.b1.ma().x0(q0Var2);
            }
            ((o3) n8.b().r()).m0(d3Var);
            return;
        }
        if (i17 == 35) {
            de4 de4Var = (de4) new de4().parseFrom(bArr);
            nh5.a.g(null, de4Var != null);
            String strS = nt0.w1.s();
            int i26 = de4Var.f397305d;
            if (i26 == 2) {
                strS = d3.K4(strS);
                str = (String) n8.b().q().l(12553, null);
            } else {
                str = (String) n8.b().q().l(12297, null);
            }
            if (str == null || !str.equals(de4Var.f397308g)) {
                ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                com.tencent.mm.modelavatar.b1.da().m(strS, true);
                n8.b().q().w(i26 != 2 ? 12297 : 12553, de4Var.f397308g);
                b16 = true;
            } else {
                b16 = false;
            }
            String str4 = de4Var.f397309h;
            String str5 = de4Var.f397310i;
            com.tencent.mm.modelavatar.q0 q0Var3 = new com.tencent.mm.modelavatar.q0();
            q0Var3.f66410a = strS;
            q0Var3.f66414e = str4;
            q0Var3.f66413d = str5;
            if (!x8.K0(q0Var3.d())) {
                if (i26 == 1) {
                    n8.b().q().w(59, Boolean.TRUE);
                } else {
                    n8.b().q().w(60, Boolean.TRUE);
                }
            }
            q0Var3.f66415f = 0;
            q0Var3.f66418i = 56;
            if (!x8.K0(de4Var.f397308g)) {
                q0Var3.f66415f = 1;
            }
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.b1.ma().x0(q0Var3);
            if (b16 == true) {
                rg0.j1.e().j(new b(this, strS));
                return;
            }
            return;
        }
        if (i17 == 44) {
            b((cj6) new cj6().parseFrom(bArr));
            return;
        }
        if (i17 == 53) {
            pi4 pi4Var = (pi4) new pi4().parseFrom(bArr);
            int i27 = pi4Var.f407388g;
            if (d3.n4(pi4Var.f407385d)) {
                RollbackTencentNewsEvent rollbackTencentNewsEvent = new RollbackTencentNewsEvent();
                rollbackTencentNewsEvent.f52062g.f212861a = pi4Var.f407389h;
                rollbackTencentNewsEvent.e();
                return;
            }
            return;
        }
        if (i17 == 204) {
            SilenceNotifyEvent silenceNotifyEvent = new SilenceNotifyEvent();
            silenceNotifyEvent.f52127g.f214185a = bArr;
            silenceNotifyEvent.e();
            return;
        }
        if (i17 == 219) {
            sm5 sm5Var = (sm5) new sm5().parseFrom(bArr);
            if (sm5Var != null) {
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().q0(sm5Var.f410025d, sm5Var.f410026e);
                return;
            }
            return;
        }
        if (i17 == 999999) {
            try {
                int iA = rj.u.a(bArr, 0);
                if (iA > 0) {
                    Thread.sleep(iA);
                    return;
                }
                return;
            } catch (InterruptedException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.BigBallOfMudSyncExtension", e16, "", new Object[0]);
                return;
            }
        }
        switch (i17) {
            case 22:
                kq3 kq3Var = (kq3) new kq3().parseFrom(bArr);
                rz0.u0 u0Var = new rz0.u0();
                u0Var.f351020a = kq3Var.f403353d;
                u0Var.f351021b = kq3Var.f403354e;
                u0Var.f351022c = (int) x8.i1();
                nz0.k.ma().q0(u0Var);
                break;
            case 23:
                pw2 pw2Var = (pw2) new pw2().parseFrom(bArr);
                int i28 = pw2Var.f407714d;
                if (i28 == 1) {
                    n8.b().q().w(17, Integer.valueOf(pw2Var.f407715e));
                    break;
                } else if (i28 != 4) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BigBallOfMudSyncExtension", "unknown function switch id:" + pw2Var.f407714d, null);
                    break;
                }
                break;
            case 24:
                s35 s35Var = (s35) new s35().parseFrom(bArr);
                nh5.a.g(null, s35Var != null);
                String str6 = s35Var.f409570d;
                boolean z19 = x8.f182599a;
                if (str6 == null) {
                    str6 = "";
                }
                nh5.a.g(null, str6.length() > 0);
                if (!d3.j4(s35Var.f409570d)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BigBallOfMudSyncExtension", "processModQContact: qcontact should ends with @t.qq.com", null);
                    break;
                } else {
                    d3 d3VarN2 = ((o3) n8.b().r()).n(s35Var.f409570d, true);
                    if (d3VarN2 == null || ((int) d3VarN2.f61774x2) == 0) {
                        d3 d3Var2 = new d3(s35Var.f409570d);
                        d3Var2.setType(d3Var2.getType() | 2);
                        d3Var2.U1(s35Var.f409571e);
                        d3Var2.y1(s35Var.f409571e);
                        d3Var2.P2(4);
                        if (((o3) n8.b().r()).i0(d3Var2) == -1) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BigBallOfMudSyncExtension", "processModQContact: insert contact failed", null);
                            break;
                        } else {
                            rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
                            String strH1 = d3Var2.h1();
                            ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
                            com.tencent.mm.modelavatar.g.g(strH1);
                        }
                    } else {
                        String str7 = s35Var.f409571e;
                        if (str7 == null) {
                            str7 = "";
                        }
                        String strH12 = d3VarN2.h1();
                        if (!str7.equals(strH12 != null ? strH12 : "")) {
                            d3VarN2.U1(s35Var.f409571e);
                            d3VarN2.y1(s35Var.f409571e);
                            if (((o3) n8.b().r()).o0(d3VarN2.h1(), d3VarN2) == -1) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BigBallOfMudSyncExtension", "processModQContact: update contact failed", null);
                            }
                        }
                    }
                    QMessageOperationEvent qMessageOperationEvent = new QMessageOperationEvent();
                    qMessageOperationEvent.f51980g.getClass();
                    qMessageOperationEvent.e();
                    break;
                }
                break;
            case 25:
                h66 h66Var = (h66) new h66().parseFrom(bArr);
                nh5.a.g(null, h66Var != null);
                String str8 = h66Var.f400584d;
                boolean z26 = x8.f182599a;
                if (str8 == null) {
                    str8 = "";
                }
                nh5.a.g(null, str8.length() > 0);
                if (!d3.w4(h66Var.f400584d)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BigBallOfMudSyncExtension", "processModTContact: tcontact should ends with @t.qq.com", null);
                    break;
                } else {
                    d3 d3VarN3 = ((o3) n8.b().r()).n(h66Var.f400584d, true);
                    if (d3VarN3 == null || ((int) d3VarN3.f61774x2) == 0) {
                        d3 d3Var3 = new d3(h66Var.f400584d);
                        d3Var3.y1(h66Var.f400585e);
                        d3Var3.P2(1);
                        d3Var3.setType(d3Var3.getType() | 2);
                        if (((o3) n8.b().r()).i0(d3Var3) == -1) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BigBallOfMudSyncExtension", "processModTContact: insert contact failed", null);
                            break;
                        } else {
                            String strH13 = d3Var3.h1();
                            if (strH13 != null && strH13.endsWith("@t.qq.com")) {
                                com.tencent.mm.modelavatar.q0 q0Var4 = new com.tencent.mm.modelavatar.q0();
                                q0Var4.f66410a = strH13;
                                q0Var4.f66411b = 3;
                                q0Var4.f66418i = 3;
                                com.tencent.mm.modelavatar.b1.ma().x0(q0Var4);
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AvatarLogic", "setMBTAvatarImgFlag failed : invalid username", null);
                            }
                        }
                    } else {
                        String str9 = h66Var.f400585e;
                        if (str9 == null) {
                            str9 = "";
                        }
                        String strH14 = d3VarN3.h1();
                        if (!str9.equals(strH14 != null ? strH14 : "")) {
                            d3VarN3.y1(h66Var.f400585e);
                            if (((o3) n8.b().r()).o0(d3VarN3.h1(), d3VarN3) == -1) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BigBallOfMudSyncExtension", "processModTContact: update contact failed", null);
                            }
                        }
                    }
                    TMessageOperationEvent tMessageOperationEvent = new TMessageOperationEvent();
                    tMessageOperationEvent.f52216g.getClass();
                    tMessageOperationEvent.e();
                    break;
                }
                break;
            default:
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BigBallOfMudSyncExtension", "doCmd: no processing method, cmd id=" + b20Var.f395256d, null);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:384:0x06fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(wq4.cj6 r22) {
        /*
            Method dump skipped, instructions count: 2560
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dv0.c.b(wq4.cj6):void");
    }
}
