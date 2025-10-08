package com.tencent.mm.plugin.scanner.model;

import com.tencent.mm.protocal.protobuf.GoodsObject;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.ih;
import wq4.jh;
import wq4.lh;
import wq4.mh;
import wq4.nh;
import wq4.pi5;
import wq4.qi5;
import wq4.ri5;

/* loaded from: classes8.dex */
public final class c0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f149501d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f149502e;

    /* renamed from: f */
    public final ArrayList f149503f;

    public c0(byte[] imageData, int i16, int i17, int i18, int i19, long j16, ScanProductInfo scanProductInfo, lh lhVar, mh mhVar, nh nhVar) {
        kotlin.jvm.internal.o.g(imageData, "imageData");
        kotlin.jvm.internal.o.g(scanProductInfo, "scanProductInfo");
        ArrayList arrayList = new ArrayList();
        this.f149503f = arrayList;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qi5();
        lVar.f66575b = new ri5();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/mmbizscan_v2_upload";
        lVar.f66577d = 5105;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        r4 r4Var = h1.f149567i;
        lVar.f66582i = r4Var != null ? r4Var.getInt("scan_config_upload_timeout", 5000) : 5000;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f149502e = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.ScanV2UploadRequest");
        qi5 qi5Var = (qi5) fVar;
        qi5Var.f408304e = i18;
        qi5Var.f408303d = j16;
        qi5Var.f408305f = System.currentTimeMillis() / 1000;
        qi5Var.f408306g = i19;
        qi5Var.f408307h = false;
        LinkedList linkedList = qi5Var.f408308i;
        pi5 pi5Var = new pi5();
        pi5Var.f407392f = com.tencent.mm.protobuf.g.b(imageData);
        LinkedList linkedList2 = pi5Var.f407391e;
        ih ihVar = new ih();
        arrayList.add(Integer.valueOf(scanProductInfo.getId()));
        ihVar.f401577d = scanProductInfo.getId();
        GoodsObject goodsObject = new GoodsObject();
        goodsObject.relative_minx = 0.0f;
        goodsObject.relative_miny = 0.0f;
        goodsObject.relative_maxx = i16;
        goodsObject.relative_maxy = i17;
        ihVar.f401578e = goodsObject;
        ihVar.f401579f = scanProductInfo.getProb();
        linkedList2.add(ihVar);
        linkedList.add(pi5Var);
        qi5Var.f408310n = lhVar;
        qi5Var.f408311o = mhVar;
        qi5Var.f408309m = nhVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneAiScanImageV2", "NetSceneAiScanImageV2 imageSize: " + imageData.length + ", mode; " + i18 + ", prob: " + scanProductInfo.getProb() + ", trackId: " + scanProductInfo.getId() + ", isPreload: " + qi5Var.f408307h + ", sessionId: " + j16 + ", mode: " + qi5Var.f408304e + ", imageWidth: " + i16 + ", imageHeight: " + i17 + ", send_srv_time: " + qi5Var.f408305f, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, com.tencent.mm.modelbase.u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f149501d = callback;
        return dispatch(dispatcher, this.f149502e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5105;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        LinkedList linkedList;
        ih ihVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneAiScanImageV2", "onGYNetEnd errType: " + i17 + ", errCode: " + i18 + ", errMsg: " + str + ", type: 5105", null);
        com.tencent.mm.modelbase.u0 u0Var = this.f149501d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        com.tencent.mm.protobuf.f fVar = this.f149502e.f66621b.f66604a;
        ri5 ri5Var = fVar != null ? (ri5) fVar : null;
        if (ri5Var != null) {
            StringBuilder sb6 = new StringBuilder("onGYNetEnd reqKey: ");
            LinkedList mark_results = ri5Var.f409080d;
            kotlin.jvm.internal.o.f(mark_results, "mark_results");
            jh jhVar = (jh) ph5.n0.X(mark_results);
            sb6.append((jhVar == null || (linkedList = jhVar.f402368h) == null || (ihVar = (ih) ph5.n0.X(linkedList)) == null) ? null : ihVar.f401580g);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneAiScanImageV2", sb6.toString(), null);
        }
    }
}
