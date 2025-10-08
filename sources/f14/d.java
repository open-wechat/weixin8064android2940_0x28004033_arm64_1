package f14;

import tq4.ng;
import tq4.pg;
import tq4.qg;
import wq4.rf6;

/* loaded from: classes4.dex */
public class d extends pg implements ng {

    /* renamed from: a, reason: collision with root package name */
    public rf6 f225672a = new rf6();

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        rf6 rf6Var = (rf6) new rf6().parseFrom(bArr);
        this.f225672a = rf6Var;
        qg.b(this, rf6Var.getBaseResponse());
        return this.f225672a.getBaseResponse().f403044d;
    }

    @Override // tq4.pg
    public int getCmdId() {
        return 0;
    }
}
