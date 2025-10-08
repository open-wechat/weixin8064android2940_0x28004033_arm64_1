package jz1;

import tq4.ng;
import tq4.pg;
import tq4.qg;
import wq4.kb5;

/* loaded from: classes4.dex */
public class j extends pg implements ng {

    /* renamed from: a, reason: collision with root package name */
    public kb5 f284841a = new kb5();

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        kb5 kb5Var = (kb5) new kb5().parseFrom(bArr);
        this.f284841a = kb5Var;
        qg.b(this, kb5Var.getBaseResponse());
        return this.f284841a.getBaseResponse().f403044d;
    }

    @Override // tq4.pg
    public int getCmdId() {
        return 0;
    }
}
