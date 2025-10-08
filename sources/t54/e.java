package t54;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import e64.d1;
import e64.e1;
import e64.h0;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class e extends n1 implements l0 {

    /* renamed from: d */
    public final Integer f361616d;

    /* renamed from: e */
    public u0 f361617e;

    /* renamed from: f */
    public final com.tencent.mm.modelbase.o f361618f;

    /* renamed from: g */
    public e1 f361619g;

    public e(long j16, Long l16, Long l17, Long l18, Integer num) {
        this.f361616d = num;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 4255;
        lVar.f66576c = "/cgi-bin/micromsg-bin/textstatusgeticonconfig";
        lVar.f66574a = new d1();
        lVar.f66575b = new e1();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f361618f = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.TextStatusGetIconConfigReq");
        d1 d1Var = (d1) fVar;
        d1Var.f219062d = j16;
        d1Var.f219063e = l16 != null ? l16.longValue() : 0L;
        d1Var.f219064f = l17 != null ? l17.longValue() : 0L;
        h0 h0Var = new h0();
        h0Var.f219121d = "weapp_panel";
        h0Var.f219122e = l18 != null ? l18.longValue() : 0L;
        LinkedList linkedList = new LinkedList();
        linkedList.add(h0Var);
        d1Var.f219066h = linkedList;
        d1Var.f219065g = num != null ? num.intValue() : 0;
        m2.j("MicroMsg.TextStatus.NetSceneTextStatusGetIconConfig", "key:" + j16 + " coverAgendaKey:" + l16 + " keyValueConfigKey:" + l17 + " flag:" + num, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f361617e = callback;
        return dispatch(dispatcher, this.f361618f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4255;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 rr5, byte[] bArr) {
        kotlin.jvm.internal.o.g(rr5, "rr");
        m2.j("MicroMsg.TextStatus.NetSceneTextStatusGetIconConfig", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.f fVar = this.f361618f.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.TextStatusGetIconConfigResp");
            this.f361619g = (e1) fVar;
        }
        u0 u0Var = this.f361617e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
