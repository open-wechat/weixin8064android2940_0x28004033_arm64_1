package com.tencent.mm.storage;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.wcdb.core.Database;
import java.util.LinkedList;
import wq4.st4;

/* loaded from: classes7.dex */
public class p3 extends no.a implements yu4.a {
    public i8 L1;
    public int M1;

    @Override // gl.f2
    public void A1(String editingMsg) {
        sn0.m mVar = (sn0.m) bv4.n0.c(sn0.m.class);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Conversation", "save mmkv editmsg,will clear conv edit msg field", null);
        String msgTalker = l1();
        ((ww.m) mVar).getClass();
        kotlin.jvm.internal.o.g(msgTalker, "msgTalker");
        kotlin.jvm.internal.o.g(editingMsg, "editingMsg");
        l73.c cVar = l73.c.f296390a;
        ln4.a aVarA = cVar.a(msgTalker);
        if (aVarA == null) {
            aVarA = new ln4.a();
        }
        aVarA.r(editingMsg);
        cVar.d(aVarA, msgTalker, "");
        super.A1("");
    }

    @Override // yu4.a
    public void E(int i16, byte[] bArr) {
    }

    @Override // gl.f2
    public void H1(long j16) {
        super.H1(j16);
    }

    @Override // yu4.a
    public void J(int i16, long j16) {
        if (i16 == 0) {
            b2((int) j16);
        }
        if (i16 == 1) {
            Z1((int) j16);
            return;
        }
        if (i16 == 2) {
            P1((int) j16);
            return;
        }
        if (i16 == 3) {
            u1(j16);
            return;
        }
        if (i16 == 7) {
            super.H1(j16);
            return;
        }
        if (i16 == 10) {
            p1((int) j16);
            return;
        }
        if (i16 == 16) {
            M1((int) j16);
            return;
        }
        if (i16 == 17) {
            X1((int) j16);
            return;
        }
        switch (i16) {
            case 12:
                m1((int) j16);
                break;
            case 13:
                d2((int) j16);
                break;
            case 14:
                c2((int) j16);
                break;
        }
    }

    @Override // gl.f2
    public String J0() {
        sn0.m mVar = (sn0.m) bv4.n0.c(sn0.m.class);
        String msgTalker = l1();
        ww.m mVar2 = (ww.m) mVar;
        mVar2.getClass();
        kotlin.jvm.internal.o.g(msgTalker, "msgTalker");
        ln4.a aVarAa = mVar2.aa(msgTalker);
        String strK = aVarAa != null ? aVarAa.k() : null;
        String strJ0 = super.J0();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Conversation", "[%s}]get mmkv editmsg is [%s],get conv editmsg is [%s]", l1(), com.tencent.mm.sdk.platformtools.x8.G1(strK), com.tencent.mm.sdk.platformtools.x8.G1(strJ0));
        return com.tencent.mm.sdk.platformtools.x8.R(strK) > 0 ? strK : strJ0;
    }

    @Override // gl.f2
    public long K0() {
        ln4.c cVarM;
        sn0.m mVar = (sn0.m) bv4.n0.c(sn0.m.class);
        String msgTalker = l1();
        ww.m mVar2 = (ww.m) mVar;
        mVar2.getClass();
        kotlin.jvm.internal.o.g(msgTalker, "msgTalker");
        ln4.a aVarAa = mVar2.aa(msgTalker);
        Long lValueOf = (aVarAa == null || (cVarM = aVarAa.m()) == null) ? null : Long.valueOf(cVarM.k());
        return com.tencent.mm.sdk.platformtools.x8.k1(lValueOf, 0L) > 0 ? lValueOf.longValue() : super.K0();
    }

    @Override // yu4.a
    public void N(int i16, String str) {
        if (i16 == 4) {
            e2(str);
            return;
        }
        if (i16 == 5) {
            t1(str);
            return;
        }
        if (i16 == 6) {
            V1(str);
            return;
        }
        if (i16 == 8) {
            v1(str);
            return;
        }
        if (i16 == 9) {
            y1(str);
        } else if (i16 == 11) {
            super.A1(str);
        } else {
            if (i16 != 18) {
                return;
            }
            W1(str);
        }
    }

    public void a(long j16, wn4.e eVar) {
        sn0.m mVar = (sn0.m) bv4.n0.c(sn0.m.class);
        String msgTalker = l1();
        Long lValueOf = Long.valueOf(j16);
        ((ww.m) mVar).getClass();
        kotlin.jvm.internal.o.g(msgTalker, "msgTalker");
        l73.c.f296390a.e(msgTalker, lValueOf, eVar);
        C1(0L);
    }

    @Override // gl.f2, ht4.f0
    public void convertFrom(Cursor cursor) {
        super.convertFrom(cursor);
    }

    @Override // gl.f2, ht4.f0
    public ContentValues convertTo() {
        return super.convertTo();
    }

    @Override // yu4.a
    public Object getKey() {
        return l1();
    }

    public void i2() {
        sn0.m mVar = (sn0.m) bv4.n0.c(sn0.m.class);
        String strL1 = l1();
        ((ww.m) mVar).getClass();
        if (strL1 != null) {
            l73.c.f296390a.c(strL1, "");
        }
        Z1(0);
        P1(0);
        t1("");
        V1("0");
        b2(0);
        c2(0);
        T1(0L);
        a2(0);
        a2(0);
        v1("");
        y1("");
    }

    public void j2() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Conversation", "clear old draft info", null);
        super.A1("");
        C1(0L);
    }

    public Boolean k2() {
        sn0.m mVar = (sn0.m) bv4.n0.c(sn0.m.class);
        String msgTalker = l1();
        ww.m mVar2 = (ww.m) mVar;
        mVar2.getClass();
        kotlin.jvm.internal.o.g(msgTalker, "msgTalker");
        ln4.a aVarAa = mVar2.aa(msgTalker);
        return Boolean.valueOf(aVarAa != null ? aVarAa.p() : false);
    }

    public wn4.e l2() {
        ln4.c cVarM;
        sn0.m mVar = (sn0.m) bv4.n0.c(sn0.m.class);
        String msgTalker = l1();
        Long lValueOf = Long.valueOf(K0());
        ww.m mVar2 = (ww.m) mVar;
        mVar2.getClass();
        kotlin.jvm.internal.o.g(msgTalker, "msgTalker");
        ln4.a aVarAa = mVar2.aa(msgTalker);
        if (aVarAa == null) {
            return null;
        }
        ln4.c cVarM2 = aVarAa.m();
        if (com.tencent.mm.sdk.platformtools.x8.m(cVarM2 != null ? Long.valueOf(cVarM2.k()) : null, lValueOf) && (cVarM = aVarAa.m()) != null) {
            return cVarM.o();
        }
        return null;
    }

    public void n2(i8 i8Var) {
        Z1(i8Var.S0());
        P1(i8Var.J0());
        if (i8Var.X2()) {
            u1(i8Var.getCreateTime());
        } else if (i8Var.S2()) {
            LinkedList linkedList = v55.s0.e(j()).f409277e;
            if (linkedList.isEmpty()) {
                u1(i8Var.getCreateTime());
            } else {
                u1(((st4) linkedList.getLast()).f410156g);
            }
        } else {
            u1(i8Var.S0() == 1 ? Database.DictDefaultMatchValue : i8Var.getCreateTime());
        }
        if (i8Var.R2()) {
            t1(i8Var.h2());
        } else {
            t1(i8Var.j());
        }
        if (!"hidden_conv_parent".equalsIgnoreCase(Z0())) {
            if ("message_fold".equalsIgnoreCase(l1())) {
                u1(0L);
                super.H1(s53.a.b(this, 2, 0L));
                return;
            }
            return;
        }
        if (d3.z3(l1()) && !d3.q4(l1())) {
            W1("appbrandcustomerservicemsg");
            return;
        }
        W1(null);
        ql3.f fVar = ql3.f.INSTANCE;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i8Var.J0() != 1 ? 6 : 3);
        objArr[1] = l1();
        objArr[2] = Integer.valueOf(nt0.e2.b(l1()));
        fVar.c(21170, objArr);
    }

    @Override // yu4.a
    public void r(int i16, double d16) {
    }

    @Override // yu4.a
    public void s(int i16) {
    }

    @Override // yu4.a
    public void u() {
    }
}
