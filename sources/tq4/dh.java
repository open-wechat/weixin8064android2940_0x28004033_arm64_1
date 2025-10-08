package tq4;

import java.io.IOException;
import wq4.bk0;

/* loaded from: classes4.dex */
public class dh extends og implements mg {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f366593a;

    /* renamed from: b, reason: collision with root package name */
    public final bk0 f366594b = new bk0();

    public dh(boolean z16) {
        this.f366593a = true;
        this.f366593a = z16;
    }

    @Override // tq4.og
    public int getCmdId() {
        return 0;
    }

    @Override // tq4.mg
    public int getFuncId() {
        return this.f366593a ? 3944 : 836;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() throws IOException {
        wq4.jd jdVarA = qg.a(this);
        bk0 bk0Var = this.f366594b;
        bk0Var.setBaseRequest(jdVarA);
        if (this.f366593a) {
            byte[] bArrR0 = com.tencent.mm.sdk.platformtools.x8.r0();
            setRsaInfo(bi.d());
            bk0Var.f395622d = com.tencent.mm.protobuf.g.b(bArrR0);
            if (!pf.f366649a) {
                setPassKey(bArrR0);
            }
        }
        return bk0Var.toByteArray();
    }
}
