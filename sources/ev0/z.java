package ev0;

import com.tencent.mm.modelbase.l1;
import tq4.kh;
import tq4.lh;
import tq4.og;
import tq4.pg;

/* loaded from: classes4.dex */
public class z extends l1 {

    /* renamed from: a, reason: collision with root package name */
    public final kh f224153a = new kh();

    /* renamed from: b, reason: collision with root package name */
    public final lh f224154b = new lh();

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f224153a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f224154b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return 139;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return "/cgi-bin/micromsg-bin/newinit";
    }
}
