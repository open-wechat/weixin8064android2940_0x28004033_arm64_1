package xc4;

import com.tencent.mm.modelbase.l1;
import nt0.x8;
import nt0.y8;
import tq4.og;
import tq4.pg;

/* loaded from: classes8.dex */
public final class d extends l1 {

    /* renamed from: a, reason: collision with root package name */
    public final x8 f422388a = new x8();

    /* renamed from: b, reason: collision with root package name */
    public final y8 f422389b = new y8();

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public int getOptions() {
        return 1;
    }

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f422388a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f422389b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return 617;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return "/cgi-bin/micromsg-bin/verifyvoiceprintrsa";
    }
}
