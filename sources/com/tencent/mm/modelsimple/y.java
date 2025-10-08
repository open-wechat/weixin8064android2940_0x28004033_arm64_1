package com.tencent.mm.modelsimple;

import tq4.og;
import tq4.pg;
import tq4.sh;
import tq4.th;

/* loaded from: classes4.dex */
public class y extends com.tencent.mm.modelbase.l1 {

    /* renamed from: a, reason: collision with root package name */
    public final sh f67303a = new sh();

    /* renamed from: b, reason: collision with root package name */
    public final th f67304b = new th();

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f67303a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f67304b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return 26;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return "/cgi-bin/micromsg-bin/sendcard";
    }
}
