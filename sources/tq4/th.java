package tq4;

import wq4.gm5;

/* loaded from: classes4.dex */
public class th extends pg implements ng {

    /* renamed from: a, reason: collision with root package name */
    public gm5 f366670a = new gm5();

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        gm5 gm5Var = (gm5) new gm5().parseFrom(bArr);
        this.f366670a = gm5Var;
        qg.b(this, gm5Var.getBaseResponse());
        return this.f366670a.getBaseResponse().f403044d;
    }
}
