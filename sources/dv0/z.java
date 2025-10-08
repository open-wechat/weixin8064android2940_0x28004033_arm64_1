package dv0;

import tq4.ng;
import tq4.pg;
import tq4.qg;
import wq4.xb;

/* loaded from: classes4.dex */
public class z extends pg implements ng {

    /* renamed from: a, reason: collision with root package name */
    public xb f216465a = new xb();

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        xb xbVar = (xb) new xb().parseFrom(bArr);
        this.f216465a = xbVar;
        qg.b(this, xbVar.getBaseResponse());
        return this.f216465a.getBaseResponse().f403044d;
    }
}
