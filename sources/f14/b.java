package f14;

import com.tencent.mm.modelbase.l1;
import com.tencent.mm.plugin.appbrand.jsapi.y4;
import tq4.og;
import tq4.pg;

/* loaded from: classes4.dex */
public final class b extends l1 {

    /* renamed from: a, reason: collision with root package name */
    public final c f225669a = new c();

    /* renamed from: b, reason: collision with root package name */
    public final d f225670b = new d();

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public int getOptions() {
        return 1;
    }

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f225669a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f225670b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return y4.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return "/cgi-bin/micromsg-bin/updatesoteraskrsa";
    }
}
