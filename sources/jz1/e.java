package jz1;

import com.tencent.mm.modelbase.l1;
import tq4.og;
import tq4.pg;

/* loaded from: classes4.dex */
public final class e extends l1 {

    /* renamed from: a, reason: collision with root package name */
    public final m f284834a = new m();

    /* renamed from: b, reason: collision with root package name */
    public final n f284835b = new n();

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public int getOptions() {
        return 1;
    }

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f284834a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f284835b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return 930;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return "/cgi-bin/micromsg-bin/verifyfacersa";
    }
}
