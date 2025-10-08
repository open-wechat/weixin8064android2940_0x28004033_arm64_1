package du1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.we3;
import wq4.xe3;

/* loaded from: classes5.dex */
public final class v extends n1 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f216150d;

    /* renamed from: e */
    public u0 f216151e;

    /* renamed from: f */
    public final String f216152f = "MicroMsg.NetSceneGetEmotionStoreRecList";

    /* renamed from: g */
    public final int f216153g = 1;

    /* renamed from: h */
    public final l0 f216154h;

    public v() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new we3();
        lVar.f66575b = new xe3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getstorereclist";
        lVar.f66577d = 6910;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f216150d = lVar.a();
        this.f216154h = new u(this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f216151e = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f216150d;
        com.tencent.mm.protobuf.f fVar = oVar != null ? oVar.f66620a.f66594a : null;
        if ((fVar instanceof we3 ? (we3) fVar : null) == null) {
            m2.j(this.f216152f, "doScene failed, GetStoreRecListRequest null", null);
        }
        return dispatch(sVar, oVar, this.f216154h);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6910;
    }
}
