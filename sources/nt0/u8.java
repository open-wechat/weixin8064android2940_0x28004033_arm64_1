package nt0;

import tq4.ng;
import tq4.pg;
import tq4.qg;
import wq4.mh3;

/* loaded from: classes4.dex */
public class u8 extends pg implements ng {

    /* renamed from: a, reason: collision with root package name */
    public mh3 f314493a = new mh3();

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        mh3 mh3Var = (mh3) new mh3().parseFrom(bArr);
        this.f314493a = mh3Var;
        qg.b(this, mh3Var.getBaseResponse());
        return this.f314493a.getBaseResponse().f403044d;
    }

    @Override // tq4.pg
    public int getCmdId() {
        return 0;
    }
}
