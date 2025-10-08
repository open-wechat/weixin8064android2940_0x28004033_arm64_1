package com.tencent.mm.modelbase;

import tq4.ih;
import tq4.jh;
import tq4.og;
import tq4.pg;

/* loaded from: classes4.dex */
public class m1 extends l1 {

    /* renamed from: a, reason: collision with root package name */
    public final ih f66599a = new ih();

    /* renamed from: b, reason: collision with root package name */
    public final jh f66600b = new jh();

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public int getOptions() {
        return 1;
    }

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f66599a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f66600b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return 381;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return "/cgi-bin/micromsg-bin/getcert";
    }
}
