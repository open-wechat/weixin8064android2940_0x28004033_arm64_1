package nt0;

import tq4.ng;
import tq4.pg;
import tq4.qg;
import wq4.ll6;

/* loaded from: classes8.dex */
public class y8 extends pg implements ng {

    /* renamed from: a, reason: collision with root package name */
    public ll6 f314551a = new ll6();

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        ll6 ll6Var = (ll6) new ll6().parseFrom(bArr);
        this.f314551a = ll6Var;
        qg.b(this, ll6Var.getBaseResponse());
        return this.f314551a.getBaseResponse().f403044d;
    }

    @Override // tq4.pg
    public int getCmdId() {
        return 0;
    }
}
