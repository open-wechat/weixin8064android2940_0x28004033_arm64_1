package com.tencent.mm.modelsimple;

import tq4.og;
import tq4.pg;
import tq4.xg;
import tq4.yg;

/* loaded from: classes11.dex */
public class e0 extends com.tencent.mm.modelbase.l1 {

    /* renamed from: a, reason: collision with root package name */
    public final xg f67173a = new xg();

    /* renamed from: b, reason: collision with root package name */
    public final yg f67174b = new yg();

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f67173a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f67174b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return 10;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return null;
    }
}
