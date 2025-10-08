package cz;

import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes8.dex */
public final class e0 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ f0 f206925a;

    /* renamed from: b */
    public final /* synthetic */ int f206926b;

    public e0(f0 f0Var, int i16) {
        this.f206925a = f0Var;
        this.f206926b = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        m2.j("EcsWeShopMgr", "EcsGetUserShopLabelResp errType:" + i16 + " errCode:" + i17 + ", errorMsg: " + str, null);
        e eVar = this.f206925a.f206928d;
        if (eVar == null) {
            m2.e("EcsWeShopMgr", "EcsGetUserShopLabelResp db is null", null);
            return;
        }
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        if (fVar == null) {
            m2.e("EcsWeShopMgr", "EcsGetUserShopLabelResp responseProtoBuf is null", null);
            return;
        }
        if (i17 == 0 && i16 == 0) {
            ((t0) t0.f344539d).h(new c0(fVar, this.f206925a, eVar, this.f206926b), "EcsWeShopMgr");
        } else {
            ((t0) t0.f344539d).B(new d0(this.f206925a, this.f206926b));
        }
    }
}
