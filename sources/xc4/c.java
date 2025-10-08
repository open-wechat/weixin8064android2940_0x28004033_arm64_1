package xc4;

import com.tencent.mm.modelbase.l1;
import com.tencent.mm.plugin.appbrand.jsapi.y9;
import nt0.v8;
import nt0.w8;
import tq4.og;
import tq4.pg;

/* loaded from: classes4.dex */
public final class c extends l1 {

    /* renamed from: a, reason: collision with root package name */
    public final v8 f422384a = new v8();

    /* renamed from: b, reason: collision with root package name */
    public final w8 f422385b = new w8();

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public int getOptions() {
        return 1;
    }

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f422384a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f422385b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return y9.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return "/cgi-bin/micromsg-bin/getvoiceprintticketrsa";
    }
}
