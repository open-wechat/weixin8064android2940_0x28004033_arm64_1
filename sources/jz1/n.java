package jz1;

import tq4.ng;
import tq4.pg;
import tq4.qg;
import wq4.hk6;

/* loaded from: classes4.dex */
public class n extends pg implements ng {

    /* renamed from: a, reason: collision with root package name */
    public hk6 f284845a = new hk6();

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        hk6 hk6Var = (hk6) new hk6().parseFrom(bArr);
        this.f284845a = hk6Var;
        qg.b(this, hk6Var.getBaseResponse());
        return this.f284845a.getBaseResponse().f403044d;
    }

    @Override // tq4.pg
    public int getCmdId() {
        return 0;
    }
}
