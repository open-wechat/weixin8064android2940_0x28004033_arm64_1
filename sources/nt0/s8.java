package nt0;

import tq4.og;
import tq4.pg;
import tq4.qh;
import tq4.rh;

/* loaded from: classes11.dex */
public class s8 extends com.tencent.mm.modelbase.l1 {

    /* renamed from: a, reason: collision with root package name */
    public final qh f314451a = new qh();

    /* renamed from: b, reason: collision with root package name */
    public final rh f314452b = new rh();

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f314451a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f314452b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return 126;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return "/cgi-bin/micromsg-bin/newreg";
    }
}
