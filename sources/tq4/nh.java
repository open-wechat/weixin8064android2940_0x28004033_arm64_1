package tq4;

import wq4.qk4;

/* loaded from: classes11.dex */
public class nh extends pg implements ng {

    /* renamed from: a, reason: collision with root package name */
    public qk4 f366640a = new qk4();

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        qk4 qk4Var = (qk4) new qk4().parseFrom(bArr);
        this.f366640a = qk4Var;
        return qk4Var.f408358d;
    }

    @Override // tq4.pg
    public int getCmdId() {
        return 1000000121;
    }
}
