package com.tencent.mm.storage;

import com.tencent.mm.pointers.PInt;
import com.tencent.mm.pointers.PString;

/* loaded from: classes7.dex */
public class w {

    /* renamed from: a */
    public final o7 f183848a;

    public w(o7 o7Var) {
        bu0.x2.hb();
        this.f183848a = o7Var;
    }

    public void a(p3 p3Var, o7 o7Var) {
        boolean z16;
        if (p3Var == null || o7Var == null || !nt0.b2.E(p3Var.l1()) || com.tencent.mm.sdk.platformtools.x8.K0(p3Var.Z0()) || d3.b4(p3Var.Z0()) || d3.r4(p3Var.Z0()) || d3.Q3(p3Var.Z0())) {
            return;
        }
        q3 q3Var = (q3) o7Var;
        p3 p3VarP = q3Var.p(p3Var.Z0());
        boolean z17 = false;
        boolean z18 = (p3Var.Z0().equals("officialaccounts") || p3Var.Z0().equals("service_officialaccounts")) ? false : true;
        if (p3VarP == null) {
            p3VarP = new p3(p3Var.Z0());
            if (z18) {
                p3VarP.f2(2097152);
            }
            z16 = true;
        } else {
            z16 = false;
        }
        if (z18 && p3VarP.D0() == 0) {
            p3VarP.f2(2097152);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizConversationStorage", "enterprise cvs count is %d", Integer.valueOf(p3VarP.g1()));
        String strY = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().y(p3Var.Z0());
        i8 i8VarB6 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().b6(strY);
        if (i8VarB6 == null || i8VarB6.getMsgId() <= 0) {
            p3VarP.i2();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizConversationStorage", "lastOfMsg is null or MsgId <= 0, lastConvBiz is %s", strY);
        } else {
            p3VarP.n2(i8VarB6);
            p3VarP.t1(i8VarB6.V0() + ":" + i8VarB6.j());
            p3VarP.V1(Integer.toString(i8VarB6.getType()));
            if (q3Var.w() != null) {
                PString pString = new PString();
                PString pString2 = new PString();
                PInt pInt = new PInt();
                i8VarB6.G1(p3Var.Z0());
                i8VarB6.g1(p3VarP.j());
                ql.a0.d(i8VarB6, pString, pString2, pInt, true);
                p3VarP.v1(pString.value);
                p3VarP.y1(pString2.value);
                p3VarP.L1(pInt.value);
            }
        }
        if (z18 && q3Var.u(p3VarP.l1()) <= 0) {
            z17 = true;
        }
        if (z17) {
            q3Var.k(p3VarP.l1());
        } else if (z16) {
            q3Var.I(p3VarP);
        } else {
            q3Var.Y(p3VarP, p3VarP.l1());
        }
    }

    public void b(String str) {
        if (str != null && nt0.b2.E(str) && bu0.z.i(str)) {
            o7 o7Var = this.f183848a;
            p3 p3VarP = ((q3) o7Var).p(str);
            if (p3VarP == null) {
                return;
            }
            i8 i8VarB6 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().b6(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().y(str));
            if (i8VarB6 == null || i8VarB6.getMsgId() <= 0) {
                return;
            }
            p3VarP.n2(i8VarB6);
            p3VarP.t1(i8VarB6.V0() + ":" + i8VarB6.j());
            p3VarP.V1(Integer.toString(i8VarB6.getType()));
            if (((q3) o7Var).w() != null) {
                PString pString = new PString();
                PString pString2 = new PString();
                PInt pInt = new PInt();
                i8VarB6.G1(str);
                i8VarB6.g1(p3VarP.j());
                ql.a0.d(i8VarB6, pString, pString2, pInt, true);
                p3VarP.v1(pString.value);
                p3VarP.y1(pString2.value);
                p3VarP.L1(pInt.value);
            } else {
                p3VarP.i2();
            }
            ((q3) o7Var).Y(p3VarP, p3VarP.l1());
        }
    }
}
