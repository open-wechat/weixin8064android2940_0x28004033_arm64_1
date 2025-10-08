package cw;

import tq4.ng;
import tq4.pg;
import tq4.qg;
import wq4.sn5;

/* loaded from: classes7.dex */
public class c extends pg implements ng {

    /* renamed from: a, reason: collision with root package name */
    public sn5 f206455a = new sn5();

    public c(a aVar) {
    }

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        sn5 sn5Var = (sn5) new sn5().parseFrom(bArr);
        this.f206455a = sn5Var;
        qg.b(this, sn5Var.getBaseResponse());
        return this.f206455a.getBaseResponse().f403044d;
    }
}
