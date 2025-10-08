package jz1;

import tq4.ng;
import tq4.pg;
import tq4.qg;
import wq4.g74;

/* loaded from: classes11.dex */
public class l extends pg implements ng {

    /* renamed from: a, reason: collision with root package name */
    public g74 f284843a = new g74();

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        g74 g74Var = (g74) new g74().parseFrom(bArr);
        this.f284843a = g74Var;
        qg.b(this, g74Var.getBaseResponse());
        return this.f284843a.getBaseResponse().f403044d;
    }

    @Override // tq4.pg
    public int getCmdId() {
        return 0;
    }
}
