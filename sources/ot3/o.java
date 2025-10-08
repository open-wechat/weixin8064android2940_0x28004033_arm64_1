package ot3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.j0;
import wq4.k0;

/* loaded from: classes4.dex */
public class o extends n1 implements l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f322349d;

    /* renamed from: e */
    public u0 f322350e;

    public o(String str, long j16, int i16) {
        this(str, j16, i16, "");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdAppointment");
        this.f322350e = u0Var;
        int iDispatch = dispatch(sVar, this.f322349d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdAppointment");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdAppointment");
        int i16 = this.f322349d.f66623d;
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdAppointment");
        return i16;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdAppointment");
        m2.j("NetSceneAdAppointment", "errType=" + i17 + ", errCode=" + i18 + ", errMsg=" + str, null);
        u0 u0Var = this.f322350e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdAppointment");
    }

    public o(String str, long j16, int i16, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new j0();
        lVar.f66575b = new k0();
        lVar.f66576c = "/cgi-bin/mmoc-bin/adplayinfo/ad_appointment";
        lVar.f66577d = 5159;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322349d = oVarA;
        j0 j0Var = (j0) oVarA.f66620a.f66594a;
        j0Var.f402000d = str;
        j0Var.f402001e = j16;
        j0Var.f402002f = i16;
        j0Var.f402003g = str2;
        m2.j("NetSceneAdAppointment", "appointmentId=" + j16 + ", opType=" + i16 + ", uxInfo=" + str + ", phoneNumber=" + str2, null);
    }
}
