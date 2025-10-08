package s72;

import android.content.Context;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.g21;
import wq4.qx1;
import wq4.v42;
import wq4.v61;
import wq4.w42;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class l2 extends u42.c implements u42.h {

    /* renamed from: e */
    public final String f353094e;

    /* renamed from: f */
    public kotlinx.coroutines.flow.i2 f353095f;

    /* renamed from: g */
    public com.tencent.mm.protobuf.g f353096g;

    /* renamed from: h */
    public com.tencent.mm.protobuf.g f353097h;

    /* renamed from: i */
    public kotlinx.coroutines.q2 f353098i;

    /* renamed from: m */
    public kotlinx.coroutines.q2 f353099m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f353094e = "Finder.LiveConvertPromoteDataController";
    }

    @Override // u42.c
    public void D3() {
        this.f353095f = kotlinx.coroutines.flow.h3.a(null);
    }

    @Override // u42.c
    public void I3() {
        kotlinx.coroutines.q2 q2Var = this.f353098i;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        O3();
        this.f353095f = null;
        this.f353096g = null;
        this.f353097h = null;
        kotlinx.coroutines.q2 q2Var2 = this.f353099m;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        this.f353099m = null;
    }

    public final v42 M3(qx1 qx1Var) {
        com.tencent.mm.protobuf.g byteString;
        String string;
        v42 v42Var = new v42();
        v42Var.set(0, Long.valueOf(qx1Var != null ? qx1Var.getLong(4) : 0L));
        if (qx1Var == null || (byteString = qx1Var.getByteString(6)) == null) {
            byteString = this.f353097h;
        }
        v42Var.set(1, byteString);
        v42Var.set(2, qx1Var != null ? qx1Var.getByteString(2) : null);
        v42Var.set(3, Boolean.FALSE);
        if (qx1Var == null || (string = qx1Var.getString(13)) == null) {
            string = "";
        }
        v42Var.set(4, string);
        v42Var.set(5, this.f353096g);
        return v42Var;
    }

    public final void N3(qx1 qx1Var) {
        qd2.t tVar;
        if (qx1Var == null) {
            kotlinx.coroutines.flow.i2 i2Var = this.f353095f;
            qx1Var = (i2Var == null || (tVar = (qd2.t) ((kotlinx.coroutines.flow.g3) i2Var).getValue()) == null) ? null : md2.k4.f304092a.J2(tVar);
        }
        kotlinx.coroutines.q2 q2Var = this.f353098i;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        O3();
        v42 v42VarM3 = M3(qx1Var);
        com.tencent.mm.sdk.platformtools.m2.j(this.f353094e, "[startPollingPromoteInfo] req:" + ah0.b0.g(v42VarM3), null);
        e2 e2Var = (e2) A3(e2.class);
        if (e2Var != null) {
            e2Var.M3(10, v42VarM3, new i2(this, w42.class));
        }
        c75.s0 s0Var = this.f369882d.f369890i;
        Context context = s0Var != null ? s0Var.f20431e : null;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        this.f353098i = mMActivity != null ? kotlinx.coroutines.l.d(us4.m.b(mMActivity), null, null, new k2(this, null), 3, null) : null;
    }

    public final void O3() {
        e2 e2Var = (e2) A3(e2.class);
        if (e2Var != null) {
            e2Var.N3(10);
        }
    }

    @Override // u42.h
    public void c2(g21 resp) {
        ArrayList arrayList;
        e2 e2Var;
        kotlinx.coroutines.x0 x0Var;
        qd2.t tVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        LinkedList list = resp.getList(14);
        boolean z16 = false;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (((xa1) obj).getInteger(1) == 20051) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        xa1 xa1Var = arrayList != null ? (xa1) ph5.n0.i0(arrayList) : null;
        qx1 qx1Var = new qx1();
        if (xa1Var != null) {
            if (!(xa1Var.getByteString(4) != null)) {
                xa1Var = null;
            }
            if (xa1Var != null) {
                com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
                qx1Var.parseFrom(byteString != null ? byteString.g() : null);
            }
        }
        if ((qx1Var.getInteger(3) == 1 || ((qx1Var.getByteString(2) != null || qx1Var.getBoolean(12)) && qx1Var.getInteger(3) == 0) ? qx1Var : null) != null) {
            md2.k4 k4Var = md2.k4.f304092a;
            byte[] byteArray = qx1Var.toByteArray();
            kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
            qd2.t tVarI2 = k4Var.I2(byteArray);
            if (qx1Var.getInteger(3) == 1) {
                kotlinx.coroutines.flow.i2 i2Var = this.f353095f;
                if ((i2Var != null ? (qd2.t) ((kotlinx.coroutines.flow.g3) i2Var).getValue() : null) != null && tVarI2 != null) {
                    kotlinx.coroutines.flow.i2 i2Var2 = this.f353095f;
                    if (i2Var2 != null && (tVar = (qd2.t) ((kotlinx.coroutines.flow.g3) i2Var2).getValue()) != null && tVar.f335623d == tVarI2.f335623d) {
                        z16 = true;
                    }
                    if (!z16) {
                        return;
                    }
                }
                kotlinx.coroutines.flow.i2 i2Var3 = this.f353095f;
                if (i2Var3 != null) {
                    ((kotlinx.coroutines.flow.g3) i2Var3).i(null);
                }
            } else if (qx1Var.getBoolean(12)) {
                long jI = qx1Var.getBoolean(11) ? ji5.p.i(new ji5.k(1, qx1Var.getInteger(9)), hi5.e.f262034d) : 0L;
                com.tencent.mm.sdk.platformtools.m2.j(this.f353094e, "[notifyBubble] delay = " + jI, null);
                c75.s0 s0Var = this.f369882d.f369890i;
                if (s0Var != null && (x0Var = s0Var.f20430d) != null) {
                    kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.p1.f293216c, null, new h2(jI, this, qx1Var, null), 2, null);
                }
            } else {
                kotlinx.coroutines.flow.i2 i2Var4 = this.f353095f;
                if (i2Var4 != null) {
                    ((kotlinx.coroutines.flow.g3) i2Var4).i(tVarI2);
                }
            }
        }
        if (qx1Var.getInteger(8) <= 0 || (e2Var = (e2) A3(e2.class)) == null) {
            return;
        }
        int integer = qx1Var.getInteger(8);
        int integer2 = qx1Var.getInteger(9);
        x6 x6Var = e2Var.f352900f;
        if (x6Var != null) {
            x6Var.d().post(new w6(integer, x6Var, integer2));
        }
    }

    @Override // u42.h
    public void onLiveEnd() {
        O3();
        kotlinx.coroutines.q2 q2Var = this.f353099m;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f353099m = null;
    }

    @Override // u42.h
    public void x3(v61 resp) {
        kotlinx.coroutines.x0 x0Var;
        byte[] byteArray;
        kotlin.jvm.internal.o.g(resp, "resp");
        b2 b2Var = (b2) A3(b2.class);
        boolean z16 = false;
        if (b2Var != null && (b2Var.f352807g || b2Var.f352808h || b2Var.f352810m || b2Var.f352814q)) {
            z16 = true;
        }
        if (z16) {
            kotlinx.coroutines.flow.i2 i2Var = this.f353095f;
            kotlinx.coroutines.q2 q2VarD = null;
            if (i2Var != null) {
                qx1 qx1Var = (qx1) resp.getCustom(40);
                ((kotlinx.coroutines.flow.g3) i2Var).i((qx1Var == null || (byteArray = qx1Var.toByteArray()) == null) ? null : md2.k4.f304092a.I2(byteArray));
            }
            N3(null);
            c75.s0 s0Var = this.f369882d.f369890i;
            if (s0Var != null && (x0Var = s0Var.f20430d) != null) {
                q2VarD = kotlinx.coroutines.l.d(x0Var, null, null, new g2(this, null), 3, null);
            }
            this.f353099m = q2VarD;
        }
    }
}
