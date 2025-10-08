package jz1;

import com.tencent.mm.modelbase.l1;
import tq4.og;
import tq4.pg;

/* loaded from: classes4.dex */
public final class d extends l1 {

    /* renamed from: a, reason: collision with root package name */
    public final i f284830a = new i();

    /* renamed from: b, reason: collision with root package name */
    public final j f284831b = new j();

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public int getOptions() {
        return 1;
    }

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f284830a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f284831b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return 931;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return "/cgi-bin/micromsg-bin/registerfacersa";
    }
}
