package ux;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.storage.i8;
import gf5.y40;

/* loaded from: classes4.dex */
public final class y implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f376675d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f376676e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i8 f376677f;

    public y(String str, o0 o0Var, i8 i8Var) {
        this.f376675d = str;
        this.f376676e = o0Var;
        this.f376677f = i8Var;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "updateGiftMsgByCgi, cgi response, giftMsgId: " + this.f376675d + ", errType: " + i16 + ", errCode: " + i17 + ", errMsg: " + str, null);
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.wechat.aff.proto.MmecGetPresentOrderResp");
            ((rd5.t0) rd5.t0.f344539d).h(new x(this.f376676e, this.f376677f, (y40) fVar), "MicroMsg.EcsGiftMsgService");
        }
        return 0;
    }
}
