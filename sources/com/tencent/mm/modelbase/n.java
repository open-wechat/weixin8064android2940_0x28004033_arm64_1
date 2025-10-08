package com.tencent.mm.modelbase;

import tq4.ng;
import tq4.pg;
import tq4.qg;
import wq4.mo3;
import wq4.vt5;

/* loaded from: classes9.dex */
public final class n extends pg implements ng {

    /* renamed from: a */
    public com.tencent.mm.protobuf.f f66604a;

    /* renamed from: b */
    public final int f66605b;

    public n(com.tencent.mm.protobuf.f fVar, int i16, boolean z16) {
        this.f66604a = fVar;
        this.f66605b = i16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        com.tencent.mm.protobuf.f from = this.f66604a.parseFrom(bArr);
        this.f66604a = from;
        if (from instanceof vt5) {
            return ((vt5) from).getRet();
        }
        if (from instanceof mo3) {
            qg.b(this, ((mo3) from).getBaseResponse());
            return ((mo3) this.f66604a).getBaseResponse().f403044d;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommReqResp", "[fromProtoBuf] return 0; cmdId=%d", Integer.valueOf(this.f66605b));
        return 0;
    }

    @Override // tq4.pg
    public int getCmdId() {
        return this.f66605b;
    }
}
