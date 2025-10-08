package lv0;

import com.tencent.mm.modelbase.l1;
import tq4.og;
import tq4.pg;

/* loaded from: classes7.dex */
public class g extends l1 {

    /* renamed from: a */
    public final h f300833a = new h();

    /* renamed from: b */
    public final i f300834b = new i();

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f300833a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f300834b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.pay.x.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return "/cgi-bin/micromsg-bin/oplog";
    }
}
