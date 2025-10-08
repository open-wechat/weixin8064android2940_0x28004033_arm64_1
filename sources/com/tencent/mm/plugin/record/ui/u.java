package com.tencent.mm.plugin.record.ui;

import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import java.util.LinkedList;
import oh3.x2;
import wq4.al0;
import wq4.bl0;
import wq4.s95;
import wq4.zk0;

/* loaded from: classes7.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s95 f146262d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f146263e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f146264f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(s95 s95Var, boolean z16, v vVar) {
        super(0);
        this.f146262d = s95Var;
        this.f146263e = z16;
        this.f146264f = vVar;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList;
        i8 i8VarL;
        bl0 bl0Var;
        i8 i8VarL2;
        bl0 bl0Var2;
        s95 s95Var = this.f146262d;
        boolean z16 = false;
        if (s95Var != null && (linkedList = s95Var.f409735f) != null) {
            int i16 = 0;
            for (Object obj : linkedList) {
                int i17 = i16 + 1;
                String str = null;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                zk0 zk0Var = (zk0) obj;
                int i18 = zk0Var.I;
                if (i18 == 2) {
                    al0 al0Var = zk0Var.A1;
                    if (al0Var != null && (bl0Var2 = al0Var.f394860d) != null) {
                        str = bl0Var2.f395664f;
                    }
                    if (str == null) {
                        str = "";
                    }
                    long j16 = zk0Var.f416089j2;
                    if ((!wk5.n0.K(str)) && j16 != 0 && (i8VarL2 = sn0.g0.U0.l(str, j16)) != null && i8VarL2.getType() == 3) {
                        bv4.m mVarC = bv4.n0.c(p53.t0.class);
                        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                        p53.t0 t0Var = (p53.t0) mVarC;
                        String strI0 = i8VarL2.I0();
                        zk0Var.W = p53.t0.P7(t0Var, i8VarL2, strI0 == null ? "" : strI0, false, 4, null);
                        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                        com.tencent.mm.modelimage.e0 e0VarV2 = com.tencent.mm.modelimage.c2.ya().v2(i8VarL2);
                        if (e0VarV2 != null && (e0VarV2.f66891p == i8VarL2.getMsgId() || e0VarV2.f66877b == i8VarL2.P0())) {
                            ((c30.i) ((d30.d0) bv4.n0.c(d30.d0.class))).getClass();
                            String strC = com.tencent.mm.modelimage.f0.c(i8VarL2, e0VarV2);
                            zk0Var.V = strC != null ? strC : "";
                        }
                        ls.k kVar = new ls.k("Preview", x2.d(zk0Var), 1);
                        String strFa = ((gs.s) bv4.n0.c(gs.s.class)).Fa(kVar);
                        if (!w6.k(zk0Var.W)) {
                            zk0Var.W = ((gs.s) bv4.n0.c(gs.s.class)).Ia(strFa, kVar);
                        }
                        if (!w6.k(zk0Var.V)) {
                            zk0Var.V = ((gs.s) bv4.n0.c(gs.s.class)).Ia(strFa, kVar);
                        }
                        z16 = true;
                    }
                } else if (i18 == 4) {
                    al0 al0Var2 = zk0Var.A1;
                    if (al0Var2 != null && (bl0Var = al0Var2.f394860d) != null) {
                        str = bl0Var.f395664f;
                    }
                    if (str == null) {
                        str = "";
                    }
                    long j17 = zk0Var.f416089j2;
                    if ((!wk5.n0.K(str)) && j17 != 0 && (i8VarL = sn0.g0.U0.l(str, j17)) != null) {
                        if (i8VarL.getType() == 43) {
                            bv4.m mVarC2 = bv4.n0.c(p53.t0.class);
                            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                            p53.t0 t0Var2 = (p53.t0) mVarC2;
                            String strI02 = i8VarL.I0();
                            zk0Var.W = p53.t0.E9(t0Var2, i8VarL, strI02 == null ? "" : strI02, false, 4, null);
                            z16 = true;
                        }
                        ls.k kVar2 = new ls.k("Preview", x2.d(zk0Var), 1);
                        String strFa2 = ((gs.s) bv4.n0.c(gs.s.class)).Fa(kVar2);
                        if (!w6.k(zk0Var.W)) {
                            zk0Var.W = ((gs.s) bv4.n0.c(gs.s.class)).Ia(strFa2, kVar2);
                        }
                    }
                }
                i16 = i17;
            }
        }
        if (this.f146263e && z16) {
            ((rd5.t0) rd5.t0.f344539d).B(new t(this.f146264f));
        }
        return oh5.f0.f319900a;
    }
}
