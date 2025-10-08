package x35;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.gw;
import wq4.hw;
import yy0.j1;

/* loaded from: classes7.dex */
public final class q extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f419942d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f419943e;

    public q(int i16, String str, long j16, int i17, String msgUserName, String msgSummary, byte[] bArr, int i18, String str2) {
        kotlin.jvm.internal.o.g(msgUserName, "msgUserName");
        kotlin.jvm.internal.o.g(msgSummary, "msgSummary");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 11965;
        lVar.f66576c = "/cgi-bin/micromsg-bin/chatroomtopmsg";
        lVar.f66574a = new gw();
        lVar.f66575b = new hw();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f419943e = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.ChatRoomTopMsgRequest");
        gw gwVar = (gw) fVar;
        gwVar.f400334d = str;
        gwVar.f400335e = i16;
        gwVar.f400336f = j16;
        gwVar.f400337g = i17;
        gwVar.f400339i = msgUserName;
        gwVar.f400338h = msgSummary;
        gwVar.f400341n = i18;
        gwVar.f400342o = str2;
        if (bArr != null) {
            gwVar.f400340m = j1.a(bArr);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f419942d = u0Var;
        return dispatch(sVar, this.f419943e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 11965;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("TopMsg.NetSceneChatRoomTopMsg", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.f fVar = this.f419943e.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.ChatRoomTopMsgResponse");
        }
        u0 u0Var = this.f419942d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public q(int r20, com.tencent.mm.storage.i8 r21) {
        /*
            Method dump skipped, instructions count: 664
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x35.q.<init>(int, com.tencent.mm.storage.i8):void");
    }
}
