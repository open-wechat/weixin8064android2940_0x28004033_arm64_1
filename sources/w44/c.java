package w44;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import e64.i2;
import e64.j2;
import nt0.kc;
import nt0.w1;
import y44.e;

/* loaded from: classes9.dex */
public final class c extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f388908d;

    /* renamed from: e, reason: collision with root package name */
    public final o f388909e;

    public c(e item) {
        kotlin.jvm.internal.o.g(item, "item");
        l lVar = new l();
        lVar.f66577d = 4290;
        lVar.f66576c = "/cgi-bin/micromsg-bin/textstatusprivatechatsend";
        lVar.f66574a = new i2();
        lVar.f66575b = new j2();
        o oVarA = lVar.a();
        this.f388909e = oVarA;
        f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.TextStatusPrivateChatSendReq");
        i2 i2Var = (i2) fVar;
        i2Var.f219166d = item.field_tag;
        i2Var.f219167e = item.field_source_id;
        i2Var.f219168f = item.field_card_key;
        i2Var.f219169g = item.field_status_id;
        i2Var.f219170h = item.field_modify_count;
        i2Var.f219171i = item.field_encUsername;
        i2Var.f219172m = item.field_hash_username;
        i2Var.f219174o = item.field_session_id;
        i2Var.f219173n = z2.a(w1.s()) + i2Var.f219174o + item.field_newMsgId + '_' + kc.a() + "_greetingReply";
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f388908d = callback;
        return dispatch(dispatcher, this.f388909e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4290;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 rr5, byte[] bArr) {
        kotlin.jvm.internal.o.g(rr5, "rr");
        m2.j("MicroMsg.TextStatus.NetSceneTextStatusPrivateChatSend", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            f fVar = this.f388909e.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.TextStatusPrivateChatSendResp");
        }
        u0 u0Var = this.f388908d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
