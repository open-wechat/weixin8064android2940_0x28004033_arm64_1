package jz1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import wq4.f74;
import wq4.g74;

/* loaded from: classes11.dex */
public class c0 extends n1 implements l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f284827d;

    /* renamed from: e */
    public u0 f284828e;

    /* renamed from: f */
    public final String f284829f;

    public c0(String str, long j16, String str2, String str3, String str4, String str5, String str6) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new f74();
        lVar.f66575b = new g74();
        lVar.f66576c = "/cgi-bin/micromsg-bin/spam_face_video_upload";
        lVar.f66577d = 21081;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f284827d = oVarA;
        this.f284829f = str;
        f74 f74Var = (f74) oVarA.f66620a.f66594a;
        f74Var.f398854i = str2;
        f74Var.f398851f = String.valueOf(j16);
        f74Var.f398853h = str4;
        f74Var.f398852g = str3;
        f74Var.f398849d = str5;
        f74Var.f398850e = str6;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f284828e = u0Var;
        return dispatch(sVar, this.f284827d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 21081;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f284828e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
