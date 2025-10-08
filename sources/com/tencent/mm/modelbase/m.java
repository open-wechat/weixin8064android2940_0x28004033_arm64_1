package com.tencent.mm.modelbase;

import tq4.mg;
import tq4.og;
import tq4.qg;
import wq4.lo3;

/* loaded from: classes9.dex */
public final class m extends og implements mg {

    /* renamed from: a */
    public final com.tencent.mm.protobuf.f f66594a;

    /* renamed from: b */
    public final int f66595b;

    /* renamed from: c */
    public final int f66596c;

    public m(com.tencent.mm.protobuf.f fVar, int i16, int i17, boolean z16, int i18) {
        this.f66594a = fVar;
        this.f66595b = i16;
        this.f66596c = i17;
        setRouteInfo(i18);
    }

    @Override // tq4.og
    public int getCmdId() {
        return this.f66596c;
    }

    @Override // tq4.mg
    public int getFuncId() {
        return this.f66595b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tq4.mg
    public byte[] toProtoBuf() {
        com.tencent.mm.protobuf.f fVar = this.f66594a;
        if (fVar instanceof lo3) {
            ((lo3) fVar).setBaseRequest(qg.a(this));
        }
        return fVar.toByteArray();
    }
}
