package tq4;

import wq4.nh5;
import wq4.q33;

/* loaded from: classes4.dex */
public class ih extends og implements mg {

    /* renamed from: a, reason: collision with root package name */
    public final q33 f366606a = new q33();

    @Override // tq4.og
    public int getCmdId() {
        return 179;
    }

    @Override // tq4.mg
    public int getFuncId() {
        return 381;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() {
        setRsaInfo(bi.a());
        nh5 nh5Var = new nh5();
        nh5Var.d(com.tencent.mm.sdk.platformtools.x8.r0());
        q33 q33Var = this.f366606a;
        q33Var.f407975d = nh5Var;
        q33Var.f407976e = bi.d().f366586c;
        q33Var.setBaseRequest(qg.a(this));
        return q33Var.toByteArray();
    }
}
