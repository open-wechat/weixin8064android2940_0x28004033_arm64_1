package qb2;

import wq4.mc1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class y6 extends g4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6(xa1 msg) {
        super(msg);
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // qb2.fd
    public Object B() {
        if (getType() != 20031) {
            return null;
        }
        mc1 mc1Var = new mc1();
        com.tencent.mm.protobuf.g byteString = this.f334384a.getByteString(4);
        mc1Var.parseFrom(byteString != null ? byteString.g() : null);
        md2.k4.f304092a.M2("FinderLiveGlobalLevelUpgradeMsg", "userlevelTest," + mc1Var);
        if (mc1Var.getInteger(0) == 1 || mc1Var.getInteger(0) == 2) {
            return mc1Var;
        }
        return null;
    }

    public String toString() {
        Object objB = B();
        if (!(objB instanceof mc1)) {
            return super.toString();
        }
        StringBuilder sb6 = new StringBuilder("nickNake:");
        sb6.append(i());
        sb6.append('-');
        sb6.append(w());
        sb6.append(",type:");
        mc1 mc1Var = (mc1) objB;
        sb6.append(mc1Var.getInteger(0));
        sb6.append(",level:");
        sb6.append(mc1Var.getInteger(1));
        sb6.append('-');
        sb6.append(mc1Var.getInteger(2));
        return sb6.toString();
    }
}
