package qb2;

import wq4.cu2;
import wq4.kd1;
import wq4.wv1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class a7 extends g4 {

    /* renamed from: b */
    public int f334156b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7(xa1 msg) {
        super(msg);
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // qb2.fd
    public Object B() {
        if (getType() != 20111) {
            return null;
        }
        kd1 kd1Var = new kd1();
        com.tencent.mm.protobuf.g byteString = this.f334384a.getByteString(4);
        kd1Var.parseFrom(byteString != null ? byteString.g() : null);
        return kd1Var;
    }

    @Override // qb2.fd
    public boolean isValid() {
        Object objB = B();
        kd1 kd1Var = objB instanceof kd1 ? (kd1) objB : null;
        if (kd1Var == null) {
            return false;
        }
        if (kd1Var.getInteger(5) == 1) {
            zk2.z zVar = zk2.z.f445886a;
            cu2 cu2Var = (cu2) kd1Var.getCustom(0);
            boolean zC = zVar.c(cu2Var != null ? cu2Var.getLong(0) : 0L, (wv1) kd1Var.getCustom(4), "notification");
            zd2.c6 c6Var = (zd2.c6) nc.f334681a.i(zd2.c6.class);
            sf2.j5 j5Var = c6Var != null ? c6Var.f443668w : null;
            qd2.m0 m0Var = j5Var instanceof qd2.m0 ? (qd2.m0) j5Var : null;
            cu2 cu2Var2 = (cu2) kd1Var.getCustom(0);
            boolean z16 = !kotlin.jvm.internal.o.b(cu2Var2 != null ? Long.valueOf(cu2Var2.getLong(0)) : null, m0Var != null ? Long.valueOf(m0Var.f335607w) : null);
            if (!zC || !z16) {
                return false;
            }
        }
        return true;
    }
}
