package com.tencent.mm.modelsimple;

import tq4.dg;
import tq4.eg;
import tq4.og;
import tq4.pg;

/* loaded from: classes11.dex */
public class x extends com.tencent.mm.modelbase.l1 {

    /* renamed from: a, reason: collision with root package name */
    public final og f67300a = new dg();

    /* renamed from: b, reason: collision with root package name */
    public final pg f67301b = new eg();

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f67300a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f67301b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return 3941;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return "/cgi-bin/micromsg-bin/disasterauth";
    }
}
