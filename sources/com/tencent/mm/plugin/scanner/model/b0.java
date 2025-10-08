package com.tencent.mm.plugin.scanner.model;

import com.tencent.mm.plugin.scanner.api.ScanImagePHashInfo;
import wq4.sh;
import wq4.th;

/* loaded from: classes4.dex */
public final class b0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f149487d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f149488e;

    /* renamed from: f */
    public final long f149489f;

    public b0(long j16, int i16, ScanImagePHashInfo scanImagePHashInfo, int i17, kotlin.jvm.internal.i iVar) {
        String str;
        String str2;
        i16 = (i17 & 2) != 0 ? 0 : i16;
        this.f149489f = j16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new sh();
        lVar.f66575b = new th();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/imgretrieval/aiscan_image_scene_preview";
        lVar.f66577d = 5079;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f149488e = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.BizAiScanImageScenePreviewRequest");
        sh shVar = (sh) fVar;
        shVar.f409869g = j16;
        shVar.f409870h = i16;
        String str3 = "";
        shVar.f409867e = (scanImagePHashInfo == null || (str2 = scanImagePHashInfo.pHash) == null) ? "" : str2;
        if (scanImagePHashInfo != null && (str = scanImagePHashInfo.pHashVersion) != null) {
            str3 = str;
        }
        shVar.f409868f = str3;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneAiScanImageScenePreview", "NetSceneAiScanImageScenePreview sessionId: %d, seqNum: %s", Long.valueOf(j16), Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, com.tencent.mm.modelbase.u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f149487d = callback;
        return dispatch(dispatcher, this.f149488e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5079;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneAiScanImageScenePreview", "onGYNetEnd errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        com.tencent.mm.modelbase.u0 u0Var = this.f149487d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
