package tq4;

import wq4.ek0;

/* loaded from: classes4.dex */
public class hh extends pg implements ng {

    /* renamed from: a, reason: collision with root package name */
    public ek0 f366605a = new ek0();

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        ek0 ek0Var = (ek0) new ek0().parseFrom(bArr);
        this.f366605a = ek0Var;
        qg.b(this, ek0Var.getBaseResponse());
        return this.f366605a.getBaseResponse().f403044d;
    }

    @Override // tq4.pg
    public int getCmdId() {
        return 0;
    }
}
