package ub4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.wp;
import wq4.xp;

/* loaded from: classes7.dex */
public final class h1 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final int f371928d;

    /* renamed from: e */
    public final int f371929e;

    /* renamed from: f */
    public final com.tencent.mm.protobuf.g f371930f;

    /* renamed from: g */
    public final com.tencent.mm.modelbase.o f371931g;

    /* renamed from: i */
    public final boolean f371933i;

    /* renamed from: n */
    public com.tencent.mm.modelbase.u0 f371935n;

    /* renamed from: h */
    public final ArrayList f371932h = new ArrayList();

    /* renamed from: m */
    public String f371934m = "";

    public h1(int i16, com.tencent.mm.protobuf.g gVar, int i17, int i18, int i19, com.tencent.mm.protobuf.g gVar2) {
        this.f371928d = i16;
        this.f371929e = i17;
        this.f371930f = gVar2;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wp();
        lVar.f66575b = new xp();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmccvoicetrans";
        lVar.f66577d = 3835;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f371931g = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.CCVoiceTransRequest");
        wp wpVar = (wp) fVar;
        if (gVar2 == null) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(System.currentTimeMillis());
            sb6.append(hashCode());
            byte[] bytes = sb6.toString().getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            this.f371930f = new com.tencent.mm.protobuf.g(bytes, 0, bytes.length);
        }
        wpVar.f413595d = this.f371930f;
        wpVar.f413596e = i17;
        wpVar.f413597f = gVar;
        wpVar.f413598g = i18;
        wpVar.f413599h = i19;
        wpVar.f413600i = 10;
        if (gVar == null) {
            this.f371933i = true;
        } else if (gVar.f181696a.length + i18 >= i19) {
            this.f371933i = true;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        m2.j("MicroMsg.NetSceneGetVideoCaption", "doScene", null);
        this.f371935n = u0Var;
        return dispatch(sVar, this.f371931g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3835;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetVideoCaption", "onGYNetEnd, errType: %s, errCode: %s", Integer.valueOf(i17), Integer.valueOf(i18));
        if (i17 != 0 || i18 != 0) {
            m2.e("MicroMsg.NetSceneGetVideoCaption", "onGYNetEnd error", null);
        }
        ArrayList arrayList = this.f371932h;
        arrayList.clear();
        com.tencent.mm.protobuf.f fVar = this.f371931g.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.CCVoiceTransResponse");
        arrayList.addAll(((xp) fVar).f414534d);
        com.tencent.mm.modelbase.u0 u0Var = this.f371935n;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
