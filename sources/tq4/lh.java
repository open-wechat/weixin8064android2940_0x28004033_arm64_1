package tq4;

import wq4.wi4;

/* loaded from: classes4.dex */
public class lh extends pg implements ng {

    /* renamed from: a, reason: collision with root package name */
    public wi4 f366632a = new wi4();

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        wi4 wi4Var = (wi4) new wi4().parseFrom(bArr);
        this.f366632a = wi4Var;
        qg.b(this, wi4Var.getBaseResponse());
        return this.f366632a.getBaseResponse().f403044d;
    }

    @Override // tq4.pg
    public int getCmdId() {
        return 1000000027;
    }
}
