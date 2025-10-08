package tq4;

import java.io.IOException;
import wq4.dk0;

/* loaded from: classes4.dex */
public class gh extends og implements mg {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f366601a;

    /* renamed from: b, reason: collision with root package name */
    public final dk0 f366602b = new dk0();

    public gh(boolean z16) {
        this.f366601a = true;
        this.f366601a = z16;
    }

    @Override // tq4.og
    public int getCmdId() {
        return 0;
    }

    @Override // tq4.mg
    public int getFuncId() {
        return this.f366601a ? 3789 : 3644;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() throws IOException {
        wq4.jd jdVarA = qg.a(this);
        dk0 dk0Var = this.f366602b;
        dk0Var.setBaseRequest(jdVarA);
        if (this.f366601a) {
            byte[] bArrR0 = com.tencent.mm.sdk.platformtools.x8.r0();
            setRsaInfo(bi.d());
            dk0Var.f397396d = com.tencent.mm.protobuf.g.b(bArrR0);
            if (!pf.f366649a) {
                setPassKey(bArrR0);
            }
        }
        return dk0Var.toByteArray();
    }
}
