package com.tencent.mm.modelsimple;

import tq4.ai;
import tq4.og;
import tq4.pg;
import tq4.zh;

/* loaded from: classes8.dex */
public final class j1 extends com.tencent.mm.modelbase.l1 {

    /* renamed from: a, reason: collision with root package name */
    public final zh f67215a = new zh();

    /* renamed from: b, reason: collision with root package name */
    public final ai f67216b = new ai();

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f67215a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f67216b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return 100017;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return null;
    }
}
