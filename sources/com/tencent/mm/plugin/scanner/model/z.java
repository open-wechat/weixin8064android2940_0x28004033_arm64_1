package com.tencent.mm.plugin.scanner.model;

import com.tencent.mm.protocal.protobuf.GoodsObject;
import nt0.g9;
import wq4.lh;
import wq4.mh;
import wq4.nh;
import wq4.oh;
import wq4.ph;

/* loaded from: classes8.dex */
public final class z extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f149786d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f149787e;

    /* renamed from: f */
    public final int f149788f;

    /* renamed from: g */
    public final long f149789g;

    public z(byte[] imageData, int i16, int i17, int i18, long j16, int i19, boolean z16, boolean z17, int i26, int i27, GoodsObject goodsObject, lh lhVar, mh mhVar, nh nhVar) {
        kotlin.jvm.internal.o.g(imageData, "imageData");
        this.f149788f = i16;
        this.f149789g = j16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new oh();
        lVar.f66575b = new ph();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/usrmsg/aiscan_image";
        lVar.f66577d = 2580;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f149787e = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.BizAiScanImageRequest");
        oh ohVar = (oh) fVar;
        ohVar.f406549f = i17;
        ohVar.f406548e = i18;
        ohVar.f406547d = com.tencent.mm.protobuf.g.b(imageData);
        ohVar.f406552i = j16;
        ohVar.f406551h = i19;
        ohVar.f406554n = z16;
        ohVar.f406553m = z17;
        ohVar.f406556p = i26;
        ohVar.f406557q = i27;
        if (goodsObject != null) {
            ohVar.f406555o = goodsObject;
        }
        ohVar.f406559s = lhVar;
        ohVar.f406560t = mhVar;
        ohVar.f406558r = nhVar;
        ohVar.f406561u = g9.p();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneAiScanImage", "NetSceneAiScanImage imageSize: %d, sessionId: %d, scanId: %s, requestType: %d, mode: %d, source: %d, usingAI: %b, isAiCrop: %b, originWidth: %d, originHeight: %d, mode: %d, send_srv_time: %d", Integer.valueOf(imageData.length), Long.valueOf(j16), Integer.valueOf(ohVar.f406551h), Integer.valueOf(i18), Integer.valueOf(i17), Integer.valueOf(i16), Boolean.valueOf(z16), Boolean.valueOf(z17), Integer.valueOf(i26), Integer.valueOf(i27), Integer.valueOf(ohVar.f406549f), Long.valueOf(ohVar.f406561u));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, com.tencent.mm.modelbase.u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f149786d = callback;
        return dispatch(dispatcher, this.f149787e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2580;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneAiScanImage", "onGYNetEnd errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        com.tencent.mm.modelbase.u0 u0Var = this.f149786d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
