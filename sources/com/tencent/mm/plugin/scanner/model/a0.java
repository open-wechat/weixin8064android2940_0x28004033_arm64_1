package com.tencent.mm.plugin.scanner.model;

import com.tencent.mm.plugin.scanner.api.ScanImagePHashInfo;
import java.util.ArrayList;
import wq4.nh;
import wq4.uh;
import wq4.vh;
import wq4.wh;

/* loaded from: classes8.dex */
public final class a0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f149476d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f149477e;

    /* renamed from: f */
    public final long f149478f;

    public a0(byte[] bArr, long j16, int i16, int i17, int i18, wh whVar, nh nhVar, ScanImagePHashInfo scanImagePHashInfo, nn3.b bVar, nn3.a aVar, ArrayList arrayList, String chatUUID) {
        String str;
        String str2;
        kotlin.jvm.internal.o.g(chatUUID, "chatUUID");
        this.f149478f = j16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new uh();
        lVar.f66575b = new vh();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/usrmsg/aiscan_image_scene";
        lVar.f66577d = 1100;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f149477e = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.BizAiScanImageSceneRequest");
        uh uhVar = (uh) fVar;
        uhVar.f411612e = i16;
        uhVar.f411613f = i17;
        uhVar.f411616i = i18;
        if (bArr != null) {
            uhVar.f411611d = com.tencent.mm.protobuf.g.b(bArr);
        }
        uhVar.f411614g = j16;
        uhVar.f411617m = whVar;
        uhVar.f411618n = nhVar;
        String str3 = "";
        uhVar.f411620p = (scanImagePHashInfo == null || (str2 = scanImagePHashInfo.pHash) == null) ? "" : str2;
        if (scanImagePHashInfo != null && (str = scanImagePHashInfo.pHashVersion) != null) {
            str3 = str;
        }
        uhVar.f411621q = str3;
        if (bVar != null) {
            uhVar.f411625u = bVar.f312845a;
            uhVar.f411626v = bVar.f312846b;
        }
        uhVar.f411628x = chatUUID;
        if (arrayList != null) {
            uhVar.f411627w.addAll(arrayList);
        }
        StringBuilder sb6 = new StringBuilder("NetSceneAiScanImageScene imageSize: ");
        sb6.append(bArr != null ? Integer.valueOf(bArr.length) : null);
        sb6.append(", type: ");
        sb6.append(i16);
        sb6.append(", mode: ");
        sb6.append(i17);
        sb6.append(", sessionId: ");
        sb6.append(j16);
        sb6.append(", seqNum: ");
        sb6.append(i18);
        sb6.append(", cdnUploadResult: ");
        sb6.append(aVar);
        sb6.append(", cdnInfoList: ");
        sb6.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
        sb6.append(", chat_uuid=");
        sb6.append(chatUUID);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneAiScanImageScene", sb6.toString(), null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, com.tencent.mm.modelbase.u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f149476d = callback;
        return dispatch(dispatcher, this.f149477e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1100;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneAiScanImageScene", "onGYNetEnd errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        com.tencent.mm.modelbase.u0 u0Var = this.f149476d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
