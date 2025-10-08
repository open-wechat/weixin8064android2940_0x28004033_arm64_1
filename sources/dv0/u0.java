package dv0;

import tq4.og;
import tq4.pg;
import tq4.uh;
import tq4.vh;

/* loaded from: classes11.dex */
public class u0 extends com.tencent.mm.modelbase.l1 {

    /* renamed from: a, reason: collision with root package name */
    public final uh f216444a = new uh();

    /* renamed from: b, reason: collision with root package name */
    public final vh f216445b = new vh();

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public int getOptions() {
        return 1;
    }

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f216444a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f216445b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return 39;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return null;
    }
}
