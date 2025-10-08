package com.tencent.mm.modelsimple;

import tq4.og;
import tq4.pg;
import tq4.rg;
import tq4.sg;

/* loaded from: classes4.dex */
public class z extends com.tencent.mm.modelbase.l1 {

    /* renamed from: a, reason: collision with root package name */
    public final rg f67307a = new rg();

    /* renamed from: b, reason: collision with root package name */
    public final sg f67308b = new sg();

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f67307a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f67308b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return 0;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return null;
    }
}
