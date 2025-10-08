package ql1;

import aw0.o1;
import aw0.p1;
import aw0.u0;
import bv4.n0;
import com.tencent.mm.modelimage.d0;
import com.tencent.mm.modelimage.e0;
import com.tencent.mm.modelimage.n2;
import com.tencent.mm.modelimage.q1;
import com.tencent.mm.modelimage.r1;
import com.tencent.mm.modelimage.s1;
import com.tencent.mm.sdk.platformtools.m2;
import d30.h0;
import d30.k0;
import dv0.n1;
import dv0.t0;
import dv0.t1;
import gb0.x0;
import hb0.l0;
import nt0.u6;
import wq4.kh6;

/* loaded from: classes7.dex */
public class g implements l {
    @Override // ql1.l
    public n1 b(t1 t1Var) {
        return new n1();
    }

    @Override // ql1.l
    public n1 f(t1 t1Var) {
        n1 n1Var = new n1();
        kotlin.jvm.internal.o.d(t1Var);
        int i16 = t1Var.f216438i;
        if (i16 == 5) {
            t0 t0Var = new t0(t1Var.f216431b, t1Var.f216433d, t1Var.f216434e, t1Var.f216435f, t1Var.f216437h);
            n1Var.f216388b = t0Var.f216421f;
            n1Var.f216387a = t0Var;
        } else if (i16 == 4) {
            String str = t1Var.f216431b;
            String str2 = t1Var.f216433d;
            int i17 = t1Var.f216434e;
            int i18 = t1Var.f216435f;
            u6 u6Var = t1Var.f216440k;
            t0 t0Var2 = new t0(str, str2, i17, i18, u6Var != null ? u6Var.f314487b : 0L);
            n1Var.f216388b = t0Var2.f216421f;
            n1Var.f216387a = t0Var2;
        } else if (i16 == 2) {
            t0 t0Var3 = new t0(t1Var.f216436g, t1Var.f216435f, t1Var.f216431b);
            n1Var.f216388b = t0Var3.f216421f;
            n1Var.f216387a = t0Var3;
        } else {
            t0 t0Var4 = new t0();
            n1Var.f216388b = t0Var4.f216421f;
            n1Var.f216387a = t0Var4;
        }
        return n1Var;
    }

    @Override // ql1.l
    public n1 l(t1 t1Var) {
        n1 n1Var = new n1();
        if (t1Var instanceof com.tencent.mm.modelimage.g) {
            k0 k0Var = (k0) n0.c(k0.class);
            com.tencent.mm.modelimage.g gVar = (com.tencent.mm.modelimage.g) t1Var;
            int i16 = gVar.f216439j;
            kh6 kh6Var = gVar.f66911o;
            e0 e0Var = gVar.f66914r;
            dm.g gVar2 = gVar.f66912p;
            h0 h0Var = gVar.f66917u;
            long j16 = gVar.f66916t;
            long j17 = gVar.f216436g;
            String str = gVar.f216430a;
            ((c30.k) k0Var).getClass();
            s1 s1Var = new s1(i16, kh6Var, e0Var, null, gVar2, h0Var, j16, j17, str);
            s1Var.f67078i = t1Var;
            n1Var.f216387a = s1Var;
        }
        return n1Var;
    }

    @Override // ql1.l
    public void n() {
    }

    @Override // ql1.l
    public n1 p(t1 t1Var) {
        r1 r1Var;
        n1 n1Var = new n1();
        if (t1Var != null) {
            m2.j("DefaultSendMsgInterceptors", "[createImageCgi] constructorId=%s toUser=%s", Integer.valueOf(t1Var.f216438i), t1Var.f216431b);
            int i16 = t1Var.f216438i;
            if (i16 == 2) {
                ((c30.k) ((k0) n0.c(k0.class))).getClass();
                r1Var = new r1(0L, 0);
            } else if (i16 == 3) {
                ((c30.k) ((k0) n0.c(k0.class))).getClass();
                r1Var = new r1(0L, 0, null);
            } else if (i16 == 6) {
                k0 k0Var = (k0) n0.c(k0.class);
                int i17 = t1Var.f216439j;
                String str = t1Var.f216432c;
                String str2 = t1Var.f216431b;
                ((c30.k) k0Var).getClass();
                r1Var = new r1(i17, str, str2, "", 0, null, 0, "", "");
            } else if (i16 == 9) {
                k0 k0Var2 = (k0) n0.c(k0.class);
                int i18 = t1Var.f216439j;
                String str3 = t1Var.f216432c;
                String str4 = t1Var.f216431b;
                ((c30.k) k0Var2).getClass();
                r1Var = new r1(i18, str3, str4, "", 0, null, 0, "", "");
            } else if (i16 == 10) {
                k0 k0Var3 = (k0) n0.c(k0.class);
                int i19 = t1Var.f216439j;
                String str5 = t1Var.f216432c;
                String str6 = t1Var.f216431b;
                ((c30.k) k0Var3).getClass();
                r1Var = new r1(i19, str5, str6, "", 0, null, 0, "", "", true, 0);
                r1Var.B = new q1(r1Var, null);
            } else if (i16 == 11) {
                k0 k0Var4 = (k0) n0.c(k0.class);
                int i26 = t1Var.f216439j;
                String str7 = t1Var.f216432c;
                String str8 = t1Var.f216431b;
                ((c30.k) k0Var4).getClass();
                r1Var = new r1(i26, str7, str8, "", 0, null, 0, "", "", false, 0);
            } else if (i16 == 13) {
                k0 k0Var5 = (k0) n0.c(k0.class);
                int i27 = t1Var.f216439j;
                String str9 = t1Var.f216432c;
                String str10 = t1Var.f216431b;
                u6 u6Var = t1Var.f216440k;
                ((c30.k) k0Var5).getClass();
                r1Var = new r1(i27, str9, str10, "", 0, null, 0, "", "", false, 0, true, 0, -1000.0f, -1000.0f, "", u6Var, null);
            } else if (i16 == 14) {
                k0 k0Var6 = (k0) n0.c(k0.class);
                int i28 = t1Var.f216439j;
                String str11 = t1Var.f216432c;
                String str12 = t1Var.f216431b;
                ((c30.k) k0Var6).getClass();
                r1Var = new r1(0L, i28, str11, str12, "", 0, null, 0, "", "", false, 0, false);
            } else if (i16 == 19) {
                k0 k0Var7 = (k0) n0.c(k0.class);
                int i29 = t1Var.f216439j;
                String str13 = t1Var.f216432c;
                String str14 = t1Var.f216431b;
                u6 u6Var2 = t1Var.f216440k;
                ((c30.k) k0Var7).getClass();
                r1Var = new r1(i29, str13, str14, "", 0, null, 0, "", "", false, 0, false, 0, 0.0f, 0.0f, null, u6Var2, null);
            } else {
                r1Var = null;
            }
            if (r1Var != null) {
                boolean z16 = t1Var.f216442m;
                String str15 = t1Var.f216443n;
                r1Var.W = z16;
                r1Var.X = str15;
                if (r1Var.R() != null) {
                    n1Var.f216388b = r1Var.R().getMsgId();
                }
            }
            boolean z17 = r1Var instanceof dv0.q1;
            kotlin.jvm.internal.o.e(r1Var, "null cannot be cast to non-null type com.tencent.mm.modelbase.NetSceneBase");
            n1Var.f216387a = r1Var;
        }
        return n1Var;
    }

    @Override // ql1.l
    public n1 q(t1 t1Var) {
        n1 n1Var = new n1();
        if (t1Var instanceof n2) {
            n2 n2Var = (n2) t1Var;
            int i16 = n2Var.f216438i;
            if (i16 == 1) {
                l0 l0Var = (l0) n0.c(l0.class);
                String str = n2Var.f66998o;
                ((x0) l0Var).getClass();
                n1Var.f216387a = new u0(str);
            } else if (i16 == 4) {
                l0 l0Var2 = (l0) n0.c(l0.class);
                String str2 = n2Var.f66998o;
                String str3 = n2Var.f67003t;
                int i17 = n2Var.f66999p;
                dm.g gVar = n2Var.f67000q;
                dm.g gVar2 = n2Var.f67002s;
                d0 d0Var = n2Var.f67001r;
                ((x0) l0Var2).getClass();
                n1Var.f216387a = new o1(str2, str3, i17, gVar, gVar2, d0Var);
            } else if (i16 == 20) {
                l0 l0Var3 = (l0) n0.c(l0.class);
                String str4 = n2Var.f66998o;
                int i18 = n2Var.f66999p;
                dm.g gVar3 = n2Var.f67000q;
                d0 d0Var2 = n2Var.f67001r;
                boolean z16 = n2Var.f67004u;
                ((x0) l0Var3).getClass();
                n1Var.f216387a = new p1(str4, i18, gVar3, d0Var2, z16);
            }
        }
        return n1Var;
    }
}
