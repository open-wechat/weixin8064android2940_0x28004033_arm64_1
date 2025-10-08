package ox0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;
import wq4.pg0;
import wq4.qg0;

/* loaded from: classes4.dex */
public final class t extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f322962d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f322963e;

    /* renamed from: f, reason: collision with root package name */
    public qg0 f322964f;

    public t(List list) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 9146;
        lVar.f66576c = "/cgi-bin/micromsg-bin/encryptforwardwxworkmsg";
        lVar.f66574a = new pg0();
        lVar.f66575b = new qg0();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322963e = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.EncryptForwardWxworkMsgReq");
        pg0 pg0Var = (pg0) fVar;
        LinkedList linkedList = new LinkedList();
        if (list != null) {
            linkedList.addAll(list);
        }
        pg0Var.f407352d = linkedList;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, com.tencent.mm.modelbase.u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f322962d = callback;
        return dispatch(dispatcher, this.f322963e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 9146;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 rr5, byte[] bArr) {
        kotlin.jvm.internal.o.g(rr5, "rr");
        m2.j("MicroMsg.NetSceneGetForwardWeWorkMsg", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.f fVar = this.f322963e.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.EncryptForwardWxworkMsgResp");
            this.f322964f = (qg0) fVar;
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f322962d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
