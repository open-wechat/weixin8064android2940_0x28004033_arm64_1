package rz0;

import tq4.ng;
import tq4.pg;
import tq4.qg;
import wq4.bf3;

/* loaded from: classes4.dex */
public class y0 extends pg implements ng {

    /* renamed from: a, reason: collision with root package name */
    public bf3 f351055a = new bf3();

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        bf3 bf3Var = (bf3) new bf3().parseFrom(bArr);
        this.f351055a = bf3Var;
        qg.b(this, bf3Var.getBaseResponse());
        return this.f351055a.getBaseResponse().f403044d;
    }
}
