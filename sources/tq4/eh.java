package tq4;

import wq4.ck0;

/* loaded from: classes4.dex */
public class eh extends pg implements ng {

    /* renamed from: a, reason: collision with root package name */
    public ck0 f366596a = new ck0();

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        ck0 ck0Var = (ck0) new ck0().parseFrom(bArr);
        this.f366596a = ck0Var;
        qg.b(this, ck0Var.getBaseResponse());
        return this.f366596a.getBaseResponse().f403044d;
    }

    @Override // tq4.pg
    public int getCmdId() {
        return 0;
    }
}
