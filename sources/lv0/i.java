package lv0;

import tq4.ng;
import tq4.pg;
import wq4.nq4;

/* loaded from: classes7.dex */
public class i extends pg implements ng {

    /* renamed from: a, reason: collision with root package name */
    public nq4 f300836a = new nq4();

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        nq4 nq4Var = (nq4) new nq4().parseFrom(bArr);
        this.f300836a = nq4Var;
        return nq4Var.f405926d;
    }
}
