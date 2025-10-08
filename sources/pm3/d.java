package pm3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.y73;
import wq4.z73;

/* loaded from: classes5.dex */
public final class d extends n1 implements l0 {

    /* renamed from: d */
    public final String f328898d = "MicroMsg.Rtos.NetSceneGetIlinkDeviceOauthTicket";

    /* renamed from: e */
    public u0 f328899e;

    /* renamed from: f */
    public final o f328900f;

    public d() {
        l lVar = new l();
        lVar.f66574a = new y73();
        lVar.f66575b = new z73();
        lVar.f66576c = "/cgi-bin/micromsg-bin/get_ilink_device_oauth_ticket";
        lVar.f66577d = 9076;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f328900f = lVar.a();
    }

    public final z73 K() {
        o oVar = this.f328900f;
        if (oVar != null) {
            kotlin.jvm.internal.o.d(oVar);
            if (oVar.f66621b.f66604a != null) {
                kotlin.jvm.internal.o.d(oVar);
                com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.GetILinkDeviceOAuthTicketResp");
                return (z73) fVar;
            }
        }
        return null;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f328899e = u0Var;
        return dispatch(sVar, this.f328900f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 9076;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j(this.f328898d, "onGYNetEnd netId = " + i16 + " errType = " + i17 + " errCode = " + i18 + ' ' + str, null);
        u0 u0Var = this.f328899e;
        kotlin.jvm.internal.o.d(u0Var);
        u0Var.onSceneEnd(i17, i18, str, this);
    }
}
