package tq4;

import wq4.fm5;

/* loaded from: classes4.dex */
public class sh extends og implements mg {

    /* renamed from: a, reason: collision with root package name */
    public final fm5 f366668a = new fm5();

    @Override // tq4.og
    public int getCmdId() {
        return 42;
    }

    @Override // tq4.mg
    public int getFuncId() {
        return 131;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() {
        wq4.jd jdVarA = qg.a(this);
        fm5 fm5Var = this.f366668a;
        fm5Var.setBaseRequest(jdVarA);
        return fm5Var.toByteArray();
    }
}
