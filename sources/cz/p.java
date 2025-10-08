package cz;

import com.tencent.mm.sdk.platformtools.m2;
import gf5.j5;
import java.util.List;
import rd5.t0;

/* loaded from: classes8.dex */
public final class p implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ s f206968a;

    /* renamed from: b */
    public final /* synthetic */ List f206969b;

    public p(s sVar, List list) {
        this.f206968a = sVar;
        this.f206969b = list;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        m2.j("EcsWeShopInfoUpdater", "EcsGetUserShopInfoResp errType:" + i16 + " errCode:" + i17 + ", errorMsg: " + str, null);
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.wechat.aff.proto.EcsGetUserShopInfoResp");
        j5 j5Var = (j5) fVar;
        if (i17 == 0 && i16 == 0) {
            ((t0) t0.f344539d).h(new n(j5Var, this.f206968a, this.f206969b), "EcsWeShopInfoUpdater");
        } else {
            ((t0) t0.f344539d).h(new o(this.f206968a, this.f206969b), "EcsWeShopInfoUpdater");
        }
    }
}
