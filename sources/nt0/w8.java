package nt0;

import tq4.ng;
import tq4.pg;
import tq4.qg;
import wq4.sh3;

/* loaded from: classes4.dex */
public class w8 extends pg implements ng {

    /* renamed from: a, reason: collision with root package name */
    public sh3 f314518a = new sh3();

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        sh3 sh3Var = (sh3) new sh3().parseFrom(bArr);
        this.f314518a = sh3Var;
        qg.b(this, sh3Var.getBaseResponse());
        return this.f314518a.getBaseResponse().f403044d;
    }

    @Override // tq4.pg
    public int getCmdId() {
        return 0;
    }
}
