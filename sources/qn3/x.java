package qn3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.xj;
import wq4.yj;

/* loaded from: classes8.dex */
public final class x extends n1 implements l0 {

    /* renamed from: d */
    public u0 f338293d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f338294e;

    /* renamed from: f */
    public final long f338295f;

    public x(byte[] bArr, long j16, int i16, int i17, nn3.b bVar, nn3.a aVar, ArrayList arrayList, int i18, kotlin.jvm.internal.i iVar) {
        bArr = (i18 & 1) != 0 ? null : bArr;
        bVar = (i18 & 16) != 0 ? null : bVar;
        arrayList = (i18 & 64) != 0 ? null : arrayList;
        this.f338295f = j16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new xj();
        lVar.f66575b = new yj();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/imgretrieval/ocr_chat_image";
        lVar.f66577d = 5131;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f338294e = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.BizOcrChatImageRequest");
        xj xjVar = (xj) fVar;
        xjVar.f414378p = j16;
        xjVar.f414370e = i16;
        xjVar.f414379q = i17;
        if (bArr != null) {
            xjVar.f414369d = com.tencent.mm.protobuf.g.b(bArr);
        }
        if (bVar != null) {
            m2.j("MicroMsg.NetSceneBizImageOCR", "NetSceneBizImageOCR decodeResult: %s, %s", Integer.valueOf(bVar.f312845a), Integer.valueOf(bVar.f312846b));
            xjVar.f414375m = bVar.f312845a;
            xjVar.f414376n = bVar.f312846b;
        }
        LinkedList linkedList = xjVar.f414377o;
        if (arrayList != null) {
            linkedList.addAll(arrayList);
        }
        StringBuilder sb6 = new StringBuilder("NetSceneBizImageOCR imageSize: ");
        sb6.append(bArr != null ? Integer.valueOf(bArr.length) : null);
        sb6.append(", sessionId: ");
        sb6.append(j16);
        sb6.append(", source: ");
        sb6.append(i16);
        sb6.append(", seqNum: ");
        sb6.append(i17);
        sb6.append(", cdn_image_list: ");
        sb6.append(linkedList);
        m2.j("MicroMsg.NetSceneBizImageOCR", sb6.toString(), null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f338293d = callback;
        return dispatch(dispatcher, this.f338294e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5131;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneBizImageOCR", "onGYNetEnd errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        u0 u0Var = this.f338293d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
