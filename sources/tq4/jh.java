package tq4;

import wq4.r33;

/* loaded from: classes4.dex */
public class jh extends pg implements ng {

    /* renamed from: a */
    public r33 f366609a = new r33();

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        r33 r33Var = (r33) new r33().parseFrom(bArr);
        this.f366609a = r33Var;
        qg.b(this, r33Var.getBaseResponse());
        return this.f366609a.getBaseResponse().f403044d;
    }

    @Override // tq4.pg
    public int getCmdId() {
        return 1000000179;
    }
}
