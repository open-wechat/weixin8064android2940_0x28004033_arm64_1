package t54;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import e64.b1;
import e64.c1;
import e64.m2;

/* loaded from: classes8.dex */
public final class d extends n1 implements l0 {

    /* renamed from: d */
    public u0 f361613d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f361614e;

    /* renamed from: f */
    public c1 f361615f;

    public d(String str, String str2, m2 m2Var) {
        String string;
        String str3;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6889;
        lVar.f66576c = "/cgi-bin/micromsg-bin/textstatusgetbrandinfo";
        lVar.f66574a = new b1();
        lVar.f66575b = new c1();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f361614e = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.TextStatusGetBrandInfoReq");
        b1 b1Var = (b1) fVar;
        b1Var.f219035d = str;
        b1Var.f219036e = str2;
        b1Var.f219037f = m2Var;
        StringBuilder sb6 = new StringBuilder("url:");
        sb6.append(str);
        sb6.append(" signature:");
        sb6.append(str2);
        sb6.append(", extInfo:");
        if (m2Var != null) {
            StringBuilder sb7 = new StringBuilder("pay_sign:[");
            e64.q qVar = m2Var.f219233d;
            if (qVar != null) {
                str3 = "transaction_id:" + qVar.f219305d + " pay_signature:" + qVar.f219306e;
            } else {
                str3 = null;
            }
            sb7.append(str3);
            sb7.append("] source_id:");
            sb7.append(m2Var.f219234e);
            sb7.append(" mp_signature:");
            sb7.append(m2Var.f219235f);
            string = sb7.toString();
        } else {
            string = null;
        }
        sb6.append(string);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.NetSceneTextStatusGetBrandInfo", sb6.toString(), null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f361613d = callback;
        return dispatch(dispatcher, this.f361614e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6889;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 rr5, byte[] bArr) {
        kotlin.jvm.internal.o.g(rr5, "rr");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.NetSceneTextStatusGetBrandInfo", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.f fVar = this.f361614e.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.TextStatusGetBrandInfoResp");
            this.f361615f = (c1) fVar;
        }
        u0 u0Var = this.f361613d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
