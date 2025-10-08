package xc4;

import com.tencent.mm.modelbase.l1;
import nt0.t8;
import nt0.u8;
import tq4.og;
import tq4.pg;

/* loaded from: classes4.dex */
public final class b extends l1 {

    /* renamed from: a, reason: collision with root package name */
    public final t8 f422381a = new t8();

    /* renamed from: b, reason: collision with root package name */
    public final u8 f422382b = new u8();

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public int getOptions() {
        return 1;
    }

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f422381a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f422382b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return 616;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return "/cgi-bin/micromsg-bin/getvoiceprintresourcersa";
    }
}
