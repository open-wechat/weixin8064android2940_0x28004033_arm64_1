package t54;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import e64.l1;
import e64.m1;
import rg0.j1;

/* loaded from: classes2.dex */
public final class i extends n1 implements l0 {

    /* renamed from: d */
    public u0 f361639d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f361640e;

    public i() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6868;
        lVar.f66576c = "/cgi-bin/micromsg-bin/textstatusgetuserpermission";
        lVar.f66574a = new l1();
        lVar.f66575b = new m1();
        this.f361640e = lVar.a();
        ql3.f.INSTANCE.idkeyStat(1629L, 6L, 1L, false);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f361639d = callback;
        return dispatch(dispatcher, this.f361640e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6868;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 rr5, byte[] bArr) {
        kotlin.jvm.internal.o.g(rr5, "rr");
        m2.j("MicroMsg.TextStatus.NetSceneTextStatusGetUserPermission", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.f fVar = this.f361640e.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.TextStatusGetUserPermissionResp");
            m1 m1Var = (m1) fVar;
            m2.j("MicroMsg.TextStatus.NetSceneTextStatusGetUserPermission", "value: " + m1Var.f219232d, null);
            j1.u().d().x(y2.USERINFO_TEXT_STATUS_LAST_INPUT_LEVEL_LONG_SYNC, Long.valueOf(m1Var.f219232d));
            if (m1Var.f219232d == 1) {
                ql3.f.INSTANCE.idkeyStat(1629L, 3L, 1L, false);
            } else {
                ql3.f.INSTANCE.idkeyStat(1629L, 4L, 1L, false);
            }
        } else {
            ql3.f.INSTANCE.idkeyStat(1629L, 5L, 1L, false);
        }
        u0 u0Var = this.f361639d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
