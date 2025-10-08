package jz1;

import tq4.ng;
import tq4.pg;
import tq4.qg;
import wq4.x13;

/* loaded from: classes11.dex */
public class h extends pg implements ng {

    /* renamed from: a, reason: collision with root package name */
    public x13 f284839a = new x13();

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        x13 x13Var = (x13) new x13().parseFrom(bArr);
        this.f284839a = x13Var;
        qg.b(this, x13Var.getBaseResponse());
        return this.f284839a.getBaseResponse().f403044d;
    }

    @Override // tq4.pg
    public int getCmdId() {
        return 0;
    }
}
